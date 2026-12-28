import api from "./api";

export async function cadastrarUsuario(dados) {
  const resposta = await api.post("/api/usuarios", dados);

  return resposta.data;
}