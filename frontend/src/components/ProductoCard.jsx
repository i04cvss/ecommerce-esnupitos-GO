function ProductoCard({ producto }) {

  return (

    <div
      className="card h-100 border-0 shadow-sm"
      style={{
        borderRadius: "20px",
        overflow: "hidden",
        transition: "0.3s"
      }}
    >

      <img
        src={producto.imagenUrl}
        className="card-img-top"
        alt={producto.nombre}
        style={{
          height: "300px",
          objectFit: "cover"
        }}
      />

      <div className="card-body">

        <h5
          className="card-title fw-bold"
          style={{
            color: "#4a4a4a"
          }}
        >
          {producto.nombre}
        </h5>

        <p
          className="card-text"
          style={{
            color: "#7a7a7a"
          }}
        >
          {producto.descripcion}
        </p>

        <p
          className="fw-bold"
          style={{
            fontSize: "1.2rem",
            color: "#4a4a4a"
          }}
        >
          ${producto.precio}
        </p>

        <span
          className={
            producto.tipoProducto === "GO"
              ? "badge bg-secondary"
              : "badge bg-dark"
          }
        >
          {producto.tipoProducto}
        </span>

      </div>

    </div>
  );
}

export default ProductoCard;