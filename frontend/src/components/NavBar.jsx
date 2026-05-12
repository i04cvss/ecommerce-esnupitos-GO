function Navbar() {
  return (

    <nav
      className="navbar navbar-expand-lg shadow-sm"
      style={{
        backgroundColor: "#f5f5f5"
      }}
    >

      <div className="container">

        <a
          className="navbar-brand fw-bold"
          href="#"
          style={{
            color: "#4a4a4a",
            fontSize: "1.5rem"
          }}
        >
          🐾 Esnupitos
        </a>

        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#navbarNav"
        >
          <span className="navbar-toggler-icon"></span>
        </button>

        <div
          className="collapse navbar-collapse"
          id="navbarNav"
        >

          <ul className="navbar-nav ms-auto">

            <li className="nav-item">
              <a className="nav-link" href="#">
                Inicio
              </a>
            </li>

            <li className="nav-item">
              <a className="nav-link" href="#">
                Entrega inmediata
              </a>
            </li>

            <li className="nav-item">
              <a className="nav-link" href="#">
                GO
              </a>
            </li>

            <li className="nav-item">
              <a className="nav-link" href="#">
                Carrito 🛒
              </a>
            </li>

          </ul>

        </div>

      </div>

    </nav>
  );
}

export default Navbar;