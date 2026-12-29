import { useState } from "react";
import { Link, useSearchParams } from "react-router-dom";
import { redefinirSenha } from "../../services/RecuperacaoSenhaService";
import styles from "./RedefinirSenha.module.css";

function RedefinirSenha() {
  const [searchParams] = useSearchParams();
  const token = searchParams.get("token");

  const [formulario, setFormulario] = useState({
    novaSenha: "",
    confirmarSenha: "",
  });

  const [mensagem, setMensagem] = useState("");
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(false);
  const [sucesso, setSucesso] = useState(false);

  function handleChange(event) {
    const { name, value } = event.target;

    setFormulario({
      ...formulario,
      [name]: value,
    });

    setErro("");
    setMensagem("");
  }

  async function handleSubmit(event) {
    event.preventDefault();

    setErro("");
    setMensagem("");

    if (!token) {
      setErro("Link de recuperação inválido ou incompleto.");
      return;
    }

    if (!formulario.novaSenha || !formulario.confirmarSenha) {
      setErro("Preencha os dois campos de senha.");
      return;
    }

    if (formulario.novaSenha.length < 8 || formulario.novaSenha.length > 72) {
      setErro("A senha deve possuir entre 8 e 72 caracteres.");
      return;
    }

    if (formulario.novaSenha !== formulario.confirmarSenha) {
      setErro("As senhas não coincidem.");
      return;
    }

    try {
      setCarregando(true);

      await redefinirSenha({
        token,
        novaSenha: formulario.novaSenha,
        confirmarSenha: formulario.confirmarSenha,
      });

      setSucesso(true);
      setMensagem("Sua senha foi redefinida com sucesso!");
    } catch (error) {
      setErro(
        error.response?.data?.message ||
          "Não foi possível redefinir sua senha. O link pode ter expirado ou ser inválido.",
      );
    } finally {
      setCarregando(false);
    }
  }

  return (
    <main className={styles.container}>
      <section className={styles.card}>
        <div className={styles.logoContainer}>
          <img
            src="/LoginIcon.gif"
            alt="Sonic E-commerce"
            className={styles.logo}
          />
        </div>

        <h1>Redefinir senha</h1>

        <p className={styles.descricao}>
          Digite sua nova senha e confirme para atualizar sua conta.
        </p>

        {!sucesso ? (
          <form onSubmit={handleSubmit} noValidate>
            <div className={styles.inputGroup}>
              <label htmlFor="novaSenha">Nova senha</label>

              <input
                type="password"
                id="novaSenha"
                name="novaSenha"
                placeholder="Digite sua nova senha"
                minLength={8}
                maxLength={72}
                value={formulario.novaSenha}
                onChange={handleChange}
              />
            </div>

            <div className={styles.inputGroup}>
              <label htmlFor="confirmarSenha">Confirmar nova senha</label>

              <input
                type="password"
                id="confirmarSenha"
                name="confirmarSenha"
                placeholder="Confirme sua nova senha"
                minLength={8}
                maxLength={72}
                value={formulario.confirmarSenha}
                onChange={handleChange}
              />
            </div>

            {erro && (
              <p className={styles.erro} role="alert">
                {erro}
              </p>
            )}

            <button
              type="submit"
              className={styles.button}
              disabled={carregando}
            >
              {carregando ? "Salvando..." : "Redefinir senha"}
            </button>
          </form>
        ) : (
          <p className={styles.mensagem} role="status">
            {mensagem}
          </p>
        )}

        <p className={styles.loginLink}>
          <Link to="/login">Voltar para o login</Link>
        </p>
      </section>
    </main>
  );
}

export default RedefinirSenha;
