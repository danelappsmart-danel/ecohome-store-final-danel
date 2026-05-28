import { useState } from "react";
import axios from "axios";
import "./Login.css";

function Login({ onLogin }) {

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");

    const login = async () => {

        try {

            const response = await axios.post(
                "http://localhost:8080/auth/login",
                {
                    email,
                    password
                }
            );

            const token = response.data;

            localStorage.setItem("token", token);

            onLogin();

        } catch (e) {

            alert("Login incorrecto");
        }
    };

    return (

        <div className="login-container">

            <h2>🌱 EcoHome Login</h2>

            <input
                placeholder="Email"
                onChange={(e) => setEmail(e.target.value)}
            />

            <input
                type="password"
                placeholder="Contraseña"
                onChange={(e) => setPassword(e.target.value)}
            />

            <button onClick={login}>
                Ingresar
            </button>

        </div>
    );
}

export default Login;