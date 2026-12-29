import { BrowserRouter, Routes, Route } from "react-router-dom";

import Cadastro from "../pages/Cadastro/cadastro.jsx";
import Login from "../pages/Login/Login.jsx";
import RecuperarSenha from "../pages/RecuperarSenha/RecuperarSenha.jsx";
import RedefinirSenha from "../pages/RedefinirSenha/RedefinirSenha.jsx";

function AppRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/cadastro" element={<Cadastro />} />
        <Route path="/login" element={<Login />} />
        <Route path="/recuperar-senha" element={<RecuperarSenha />} />
        <Route path="/redefinir-senha" element={<RedefinirSenha />} />
      </Routes>
    </BrowserRouter>
  );
}

export default AppRoutes;
