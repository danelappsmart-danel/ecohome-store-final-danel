import { useState } from "react";
import ProductScreen from "./ProductScreen";
import Login from "./Login";

function App() {

    const [authenticated, setAuthenticated] = useState(
        !!localStorage.getItem("token")
    );

    return authenticated
        ? <ProductScreen />
        : <Login onLogin={() => setAuthenticated(true)} />;
}

export default App;