import { useEffect, useState } from "react";
import axios from "axios";
import Chat from "./Chat";
import "./ProductScreen.css";

function ProductScreen() {

    const [products, setProducts] = useState([]);
    const [showChat, setShowChat] = useState(false);
    const [username, setUsername] = useState("");
    const [productCount, setProductCount] = useState(0);

    const [name, setName] = useState("");
    const [price, setPrice] = useState("");

    useEffect(() => {

        loadProducts();
        loadStats();

    }, []);
const createProduct = async () => {

    try {

        const token =
            localStorage.getItem("token");

        await axios.post(

            "http://localhost:8080/products",

            {
                name,
                price: Number(price)
            },

            {
                headers: {
                    Authorization:
                        `Bearer ${token}`
                }
            }
        );

        setName("");
        setPrice("");

        await loadProducts();

        await loadStats();

    } catch (e) {

        alert(
            "Error creando producto"
        );

        console.error(e);
    }
};


    const loadProducts = async () => {

        const token =
            localStorage.getItem("token");

        const response =
            await axios.get(

                "http://localhost:8080/products",

                {
                    headers: {
                        Authorization:
                            `Bearer ${token}`
                    }
                }
            );

        setProducts(
            response.data
        );
    };

    const loadStats = async () => {

        const token =
            localStorage.getItem("token");

        const response =
            await axios.get(

                "http://localhost:8080/users/me/stats",

                {
                    headers: {
                        Authorization:
                            `Bearer ${token}`
                    }
                }
            );

        setUsername(
            response.data.username
        );

        setProductCount(
            response.data.productCount
        );
    };

    const logout = () => {

        localStorage.removeItem(
            "token"
        );

        window.location.reload();
    };

    if (showChat) {

        return <Chat />;
    }

    return (

        <div className="product-container">

            <div className="header">

                <h1>
                    🌱 EcoHome Productos
                </h1>
                <h3>
                    👤 {username} ({productCount})
                </h3>

                <div>

                    <button
                        className="chat-button"
                        onClick={() =>
                            setShowChat(true)
                        }
                    >
                        💬 Chat
                    </button>

                    <button
                        className="logout-button"
                        onClick={logout}
                    >
                        🚪 Logout
                    </button>

                </div>

            </div>

            <div className="create-form">

                <input
                    placeholder="Nombre producto"
                    value={name}
                    onChange={(e) =>
                        setName(e.target.value)
                    }
                />

                <input
                    type="number"
                    placeholder="Precio"
                    value={price}
                    onChange={(e) =>
                        setPrice(e.target.value)
                    }
                />

                <button
                    onClick={createProduct}
                >
                    Crear Producto
                </button>

            </div>

            <div className="products-grid">

                {
                    products.map(

                        p => (

                            <div
                                key={p.id}
                                className="product-card"
                            >

                                <h3>
                                    {p.name}
                                </h3>

                                <p>
                                    💰 Precio:
                                    {" "}
                                    {p.price}
                                </p>

                                <p>
                                    👤 Creado por:
                                    {" "}
                                    {p.userName}
                                </p>

                            </div>
                        )
                    )
                }

            </div>

        </div>
    );
}

export default ProductScreen;