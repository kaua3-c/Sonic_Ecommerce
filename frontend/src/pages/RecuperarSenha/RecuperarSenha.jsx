import { useState } from "react";
import { Link } from "react-router-dom";
import { solicitarRedefinicao } from "../../services/RecuperacaoSenhaService";
import styles from "./RecuperarSenha.module.css";

function RecuperarSenha() {
  const [email, setEmail] = useState("");
  const [mensagem, setMensagem] = useState("");
  const [erro, setErro] = useState("");
  const [carregando, setCarregando] = useState(false);

  async function handleSubmit(event) {
    event.preventDefault();

    setMensagem("");
    setErro("");

    if (!email.trim()) {
      setErro("Informe seu e-mail.");
      return;
    }

    try {
      setCarregando(true);

      await solicitarRedefinicao({
        email: email.trim(),
      });

      setMensagem(
        "Se o e-mail estiver cadastrado, você receberá as instruções para redefinir sua senha.",
      );

      setEmail("");
    } catch (error) {
      setErro("Não foi possível processar sua solicitação. Tente novamente.");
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

        <h1>Recuperar senha</h1>

        <p className={styles.descricao}>
          Informe seu e-mail para receber as instruções de recuperação de senha.
        </p>

        <form onSubmit={handleSubmit} noValidate>
          <div className={styles.inputGroup}>
            <label htmlFor="email">E-mail</label>

            <input
              type="email"
              id="email"
              name="email"
              placeholder="Digite seu e-mail"
              value={email}
              onChange={(event) => {
                setEmail(event.target.value);
                setErro("");
                setMensagem("");
              }}
            />
          </div>

          {erro && (
            <p className={styles.erro} role="alert">
              {erro}
            </p>
          )}

          {mensagem && (
            <p className={styles.mensagem} role="status">
              {mensagem}
            </p>
          )}

          <button type="submit" className={styles.button} disabled={carregando}>
            {carregando ? "Enviando..." : "Enviar instruções"}
          </button>
        </form>

        <p className={styles.loginLink}>
          <Link to="/login">Voltar para o login</Link>
        </p>
      </section>
    </main>
  );
}

export default RecuperarSenha;
