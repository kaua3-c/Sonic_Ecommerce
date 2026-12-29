import api from "./api";

export async function autenticarUsuario(dados) {
  const resposta = await api.post("/api/auth/login", dados);

  return resposta.data;
}
