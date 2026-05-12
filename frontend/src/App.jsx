import { useEffect, useState } from "react";
import axios from "axios";
import ProductoCard from "./components/ProductoCard";
import Navbar from "./components/Navbar";

function App() {
  const [productos, setProductos] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/productos")
      .then((response) => {
        setProductos(response.data);
      })
      .catch((error) => {
        console.log(error);
      });
  }, []);

  const productosInmediatos = productos.filter(
    (producto) => producto.tipoProducto === "INMEDIATA"
  );

  const productosGO = productos.filter(
    (producto) => producto.tipoProducto === "GO"
  );

  return (
    <>
      <Navbar />

      <div className="container mt-5">
        <h1
          className="text-center mb-5 fw-bold"
          style={{ color: "#4a4a4a" }}
        >
          🐾 Esnupitos
        </h1>

        <h2 className="mb-4" style={{ color: "#4a4a4a" }}>
          Entrega inmediata
        </h2>

        <div className="row g-4 mb-5">
          {productosInmediatos.map((producto) => (
            <div className="col-md-4" key={producto.id}>
              <ProductoCard producto={producto} />
            </div>
          ))}
        </div>

        <h2 className="mb-4" style={{ color: "#4a4a4a" }}>
          GO / Productos en camino
        </h2>

        <div className="row g-4">
          {productosGO.map((producto) => (
            <div className="col-md-4" key={producto.id}>
              <ProductoCard producto={producto} />
            </div>
          ))}
        </div>
      </div>
    </>
  );
}

export default App;