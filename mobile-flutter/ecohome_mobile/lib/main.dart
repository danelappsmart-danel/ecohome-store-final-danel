import 'dart:convert';

import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;
import 'package:shared_preferences/shared_preferences.dart';
import 'package:stomp_dart_client/stomp_dart_client.dart';

void main() {
  runApp(const EcoHomeApp());
}

class EcoHomeApp extends StatelessWidget {
  const EcoHomeApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'EcoHome',
      home: LoginScreen(),
    );
  }
}

class LoginScreen extends StatefulWidget {
  const LoginScreen({super.key});

  @override
  State<LoginScreen> createState() => _LoginScreenState();
}

class ProductScreen extends StatefulWidget {

  const ProductScreen({super.key});

  @override
  State<ProductScreen> createState() =>
      _ProductScreenState();
}

class _ProductScreenState extends State<ProductScreen> {

  List<dynamic> products = [];
  bool loading = true;
  String username = "";
  int productCount = 0;

  @override
  void initState() {
    super.initState();
    loadProducts();
    loadStats();
  }

  Future<void> loadStats() async {

    final prefs =
    await SharedPreferences.getInstance();

    final token =
    prefs.getString("token");

    final response = await http.get(

      Uri.parse(
        "http://127.0.0.1:8080/users/me/stats",
      ),

      headers: {

        "Authorization":
        "Bearer $token",

        "Content-Type":
        "application/json"
      },
    );

    if (response.statusCode == 200) {

      final data =
      jsonDecode(
          response.body);

      setState(() {

        username =
        data["username"];

        productCount =
        data["productCount"];
      });
    }
  }

  Future<void> loadProducts() async {

    final prefs =
    await SharedPreferences.getInstance();

    final token =
    prefs.getString("token");

    final response = await http.get(

      Uri.parse(
        "http://127.0.0.1:8080/products",
      ),

      headers: {

        "Authorization":
        "Bearer $token",

        "Content-Type":
        "application/json"
      },
    );

    if (response.statusCode == 200) {

      setState(() {

        products =
            jsonDecode(response.body);

        loading = false;

      });

    } else {

      setState(() {
        loading = false;
      });

      print(
          "Error consultando productos"
      );

      print(
          response.body
      );
    }
  }

  Future<void> logout() async {

    final prefs =
    await SharedPreferences.getInstance();

    await prefs.remove(
      "token",
    );

    Navigator.pushAndRemoveUntil(

      context,

      MaterialPageRoute(
        builder: (_) =>
        const LoginScreen(),
      ),

          (route) => false,
    );
  }

  @override
  Widget build(BuildContext context) {

    return Scaffold(

      appBar: AppBar(

        title: Column(

          crossAxisAlignment:
          CrossAxisAlignment.start,

          children: [

            const Text(
              "EcoHome Productos",
            ),

            Text(

              "$username ($productCount)",

              style:
              const TextStyle(
                fontSize: 12,
              ),
            ),
          ],
        ),

        actions: [

          IconButton(

            icon: const Icon(
              Icons.chat,
            ),

            onPressed: () {

              Navigator.push(

                context,

                MaterialPageRoute(
                  builder: (_) =>
                  const ChatScreen(),
                ),
              );
            },
          ),

          IconButton(

            icon: const Icon(
              Icons.logout,
            ),

            onPressed: logout,
          ),
        ],
      ),

      body: loading

          ? const Center(
        child:
        CircularProgressIndicator(),
      )

          : ListView.builder(

        itemCount:
        products.length,

        itemBuilder:
            (context, index) {

          final product =
          products[index];

          return Card(

            margin:
            const EdgeInsets.all(
              8,
            ),

            child: ListTile(

              leading: const Icon(
                Icons.shopping_bag,
              ),

              title: Text(
                product["name"],
              ),
              subtitle: Text(
                "\$ ${product["price"]}\nCreado por: ${product["userName"]}",
              ),
            ),
          );
        },
      ),
    );
  }
}

class ChatScreen extends StatefulWidget {

  const ChatScreen({super.key});

  @override
  State<ChatScreen> createState() =>
      _ChatScreenState();
}
class _ChatScreenState
    extends State<ChatScreen> {

  final messageController =
  TextEditingController();

  final List<dynamic> messages = [];
  late StompClient stompClient;

  bool connected = false;

  @override
  Widget build(BuildContext context) {

    return Scaffold(

      appBar: AppBar(
        title: const Text(
          "EcoHome Chat",
        ),
      ),

      body: Column(

        children: [

          Expanded(

            child: ListView.builder(

              itemCount:
              messages.length,

              itemBuilder:
                  (context, index) {

                final m =
                messages[index];

                return ListTile(

                  title: Text(
                    m["sender"] ?? "",
                  ),

                  subtitle: Text(
                    m["content"] ?? "",
                  ),
                );
              },
            ),
          ),

          Padding(

            padding:
            const EdgeInsets.all(
              8,
            ),

            child: Row(

              children: [

                Expanded(

                  child: TextField(

                    controller:
                    messageController,

                    decoration:
                    const InputDecoration(
                      hintText:
                      "Mensaje...",
                    ),
                  ),
                ),

                IconButton(

                  icon:
                  const Icon(
                    Icons.send,
                  ),
// boton envio mensaje
                  onPressed: () {

                    if (!connected) {

                      print(
                        "No conectado",
                      );

                      return;
                    }

                    stompClient.send(

                      destination:
                      "/app/sendMessage",

                      body: jsonEncode({

                        "content":
                        messageController.text

                      }),
                    );

                    messageController.clear();
                  },
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }

  Future<void> connectWebSocket() async {

    final prefs =
    await SharedPreferences.getInstance();

    final token =
    prefs.getString("token");

    stompClient = StompClient(

      config: StompConfig.sockJS(

        url:
        'http://127.0.0.1:8080/chat',

        stompConnectHeaders: {

          'Authorization':
          'Bearer $token'
        },

        webSocketConnectHeaders: {

          'Authorization':
          'Bearer $token'
        },

        onConnect: (frame) {

          print(
            "Conectado WebSocket",
          );

          connected = true;

          stompClient.subscribe(

            destination:
            '/topic/messages',

            callback:
                (frame) {

              if (frame.body != null) {

                final message =
                jsonDecode(
                    frame.body!);

                setState(() {

                  messages.add(
                      message);

                });
              }
            },
          );
        },

        onWebSocketError:
            (error) {

          print(error);
        },
      ),
    );

    stompClient.activate();
  }

  @override
  void initState() {
    super.initState();

    connectWebSocket();
  }
}

class _LoginScreenState extends State<LoginScreen> {
  final emailController = TextEditingController();
  final passwordController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("EcoHome Login")),

      body: Padding(
        padding: const EdgeInsets.all(20),

        child: Column(
          children: [
            TextField(
              controller: emailController,
              decoration: const InputDecoration(labelText: "Email"),
            ),

            const SizedBox(height: 20),

            TextField(
              controller: passwordController,
              obscureText: true,
              decoration: const InputDecoration(labelText: "Password"),
            ),

            const SizedBox(height: 30),

            ElevatedButton(onPressed: login, child: const Text("Ingresar")),
          ],
        ),
      ),
    );
  }


  Future<void> login() async {

    final response = await http.post(

      Uri.parse("http://127.0.0.1:8080/auth/login"),

      headers: {
        "Content-Type": "application/json"
      },

      body: jsonEncode({
        "email": emailController.text,
        "password": passwordController.text
      }),
    );

    if (response.statusCode == 200) {

      final token = response.body;

      final prefs =
      await SharedPreferences.getInstance();

      await prefs.setString(
        "token",
        token,
      );

      print("JWT guardado:");
      print(token);

      Navigator.pushReplacement(

        context,

        MaterialPageRoute(
          builder: (_) => const ProductScreen(),
        ),
      );

    } else {

      ScaffoldMessenger.of(context).showSnackBar(
        const SnackBar(
          content: Text("Login incorrecto"),
        ),
      );
    }
  }

}


