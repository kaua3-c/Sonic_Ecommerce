import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";

import { useAuth } from "../../contexts/AuthContext";
import { autenticarUsuario } from "../../services/AuthService";

import styles from "./Login.module.css";

function Login() {
  const navigate = useNavigate();
  const { login } = useAuth();

  const [formulario, setFormulario] = useState({
    email: "",
    senha: "",
  });

  const [mensagem, setMensagem] = useState("");
  const [carregando, setCarregando] = useState(false);

  function handleChange(event) {
    const { name, value } = event.target;

    setFormulario({
      ...formulario,
      [name]: value,
    });

    setMensagem("");
  }

  function handleChange(event) {
    const { name, value } = event.target;

    setFormulario({
      ...formulario,
      [name]: value,
    });

    setMensagem("");
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setMensagem("");

    if (!formulario.email.trim() || !formulario.senha) {
      setMensagem("Preencha o e-mail e a senha.");
      return;
    }

    try {
      setCarregando(true);

      const resposta = await autenticarUsuario({
        email: formulario.email.trim(),
        senha: formulario.senha,
      });

      login(resposta);

      navigate("/");
    } catch (error) {
      const mensagemBackend = error.response?.data?.message;

      setMensagem(
        mensagemBackend || "E-mail ou senha incorretos. Tente novamente.",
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
        <h1>Entrar</h1>

        <p className={styles.descricao}>
          Informe seus dados para acessar sua conta.
        </p>

        <form onSubmit={handleSubmit} noValidate>
          <div className={styles.inputGroup}>
            <label htmlFor="email">E-mail</label>

            <input
              type="email"
              id="email"
              name="email"
              placeholder="Digite seu e-mail"
              value={formulario.email}
              onChange={handleChange}
            />
          </div>

          <div className={styles.inputGroup}>
            <label htmlFor="senha">Senha</label>

            <input
              type="password"
              id="senha"
              name="senha"
              placeholder="Digite sua senha"
              value={formulario.senha}
              onChange={handleChange}
            />
          </div>
          <div className={styles.esqueciSenha}>
            <Link to="/recuperar-senha">Esqueci minha senha?</Link>
          </div>
          {mensagem && (
            <p className={styles.mensagem} role="alert">
              {mensagem}
            </p>
          )}

          <button type="submit" className={styles.button} disabled={carregando}>
            {carregando ? "Entrando..." : "Entrar"}
          </button>
        </form>

        <p className={styles.cadastroLink}>
          Ainda não possui uma conta? <Link to="/cadastro">Criar conta</Link>
        </p>
      </section>
    </main>
  );
}

export default Login;
