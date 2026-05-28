
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";
import axios from "axios";
import React, { useEffect, useRef, useState } from "react";
import "./Chat.css";
import {jwtDecode} from "jwt-decode"

function Chat() {

    const [messages, setMessages] = useState([]);
    const [message, setMessage] = useState("");
    const [connected, setConnected] = useState(false);
    const messagesEndRef = useRef(null);

    const [username, setUsername] = useState("");

    const stompClient = useRef(null);

    useEffect(() => {
        const token = localStorage.getItem("token");

        if (token) {

            const decoded = jwtDecode(token);

            setUsername(decoded.sub);
        }
        // historial
        axios.get("http://localhost:8080/messages/history")
            .then(res => {
                setMessages(res.data.reverse());
            });

        connectWebSocket();

    }, []);

    useEffect(() => {

        scrollToBottom();

    }, [messages]);

    const connectWebSocket = () => {

        const socket = new SockJS("http://localhost:8080/chat");
        const token = localStorage.getItem("token");
        stompClient.current = new Client({
            webSocketFactory: () => socket,
            connectHeaders: {
                    Authorization: `Bearer ${token}`
                },
            onConnect: () => {

                console.log("Conectado");
                setConnected(true);

                stompClient.current.subscribe("/topic/messages", (msg) => {

                    const received = JSON.parse(msg.body);

                    setMessages(prev => [...prev, received]);
                });
            },

            debug: (str) => {
                console.log(str);
            }
        });

        stompClient.current.activate();
    };

    const sendMessage = () => {
        if (!connected) {
                console.log("Aún no conectado");
                return;
            }
        if (!message.trim()) return;

        stompClient.current.publish({
            destination: "/app/sendMessage",
            body: JSON.stringify({
                content: message
            })
        });

        setMessage("");
    };

    const scrollToBottom = () => {

        messagesEndRef.current?.scrollIntoView({
            behavior: "smooth"
        });
    };


   const logout = () => {

       localStorage.removeItem("token");

       window.location.reload();
   };

  return (

      <div className="chat-container">

         <div className="chat-header">

             <div>

                 <h1>🌱 EcoHome Chat</h1>

                 <span className="username-label">
                     👤 {username}
                 </span>

             </div>

             <button
                 className="logout-button"
                 onClick={logout}
             >
                 Logout
             </button>

         </div>

          <div className="chat-box">

              {
                  messages.map((m, index) => (

                      <div
                          key={index}
                          className="my-message"
                      >

                          <strong>{m.sender}</strong>

                          <p>{m.content}</p>

                      </div>
                  ))
              }

              <div ref={messagesEndRef}></div>

          </div>

          <div className="input-container">

              <input
                  value={message}
                  onChange={(e) => setMessage(e.target.value)}
                  placeholder="Escribe mensaje..."
              />

              <button onClick={sendMessage}>
                  Enviar
              </button>

          </div>

      </div>
  );

}

export default Chat;