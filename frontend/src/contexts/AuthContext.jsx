
import { createContext, useContext, useState } from "react";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {

  const [auth, setAuth] = useState(() => {
    const dadosSalvos = localStorage.getItem("sonic-auth");

    if (!dadosSalvos) {
      return null;
    }

    try {
      return JSON.parse(dadosSalvos);
    } catch {
      localStorage.removeItem("sonic-auth");
      return null;
    }
  });

  function login(resposta) {
    localStorage.setItem("sonic-auth", JSON.stringify(resposta));
    setAuth(resposta);
  }

  function logout() {
    localStorage.removeItem("sonic-auth");
    setAuth(null);
  }

  const autenticado = Boolean(auth?.token);

  return (
    <AuthContext.Provider
      value={{
        usuario: auth?.usuario ?? null,
        token: auth?.token ?? null,
        tipo: auth?.tipo ?? null,
        autenticado,
        login,
        logout
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}
