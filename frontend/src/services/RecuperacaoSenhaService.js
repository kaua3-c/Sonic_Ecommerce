import api from "./api";

export async function solicitarRedefinicao(dados) {
  const resposta = await api.post("/api/auth/solicitar-redefinicao", dados);

  return resposta.data;
}

export async function redefinirSenha(dados) {
  const resposta = await api.post("/api/auth/redefinir-senha", dados);

  return resposta.data;
}
