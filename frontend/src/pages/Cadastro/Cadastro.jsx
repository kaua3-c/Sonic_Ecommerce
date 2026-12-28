import { useState } from "react";
import { cadastrarUsuario } from "../../services/UsuarioService";
import styles from "./Cadastro.module.css";

function Cadastro() {
  const [mensagem, setMensagem] = useState("");
  const [carregando, setCarregando] = useState(false);
  const [formulario, setFormulario] = useState({
    nome: "",
    email: "",
    senha: "",
    confirmarSenha: "",
  });
  const [erros, setErros] = useState({});

  function handleChange(event) {
    const { name, value } = event.target;

    setFormulario({
      ...formulario,
      [name]: value,
    });
  }

  function validarFormulario() {
    const novosErros = {};

    if (!formulario.nome.trim()) {
      novosErros.nome = "O nome é obrigatório";
    }

    if (!formulario.email.trim()) {
      novosErros.email = "O e-mail é obrigatório";
    } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(formulario.email)) {
      novosErros.email = "Informe um e-mail válido";
    }

    if (!formulario.senha) {
      novosErros.senha = "A senha é obrigatória";
    } else if (formulario.senha.length < 8 || formulario.senha.length > 72) {
      novosErros.senha = "A senha deve ter entre 8 e 72 caracteres";
    }

    if (!formulario.confirmarSenha) {
      novosErros.confirmarSenha = "Confirme sua senha";
    } else if (formulario.senha !== formulario.confirmarSenha) {
      novosErros.confirmarSenha = "As senhas não coincidem";
    }

    return novosErros;
  }

  async function handleSubmit(event) {
    event.preventDefault();

    setMensagem("");

    const novosErros = validarFormulario();
    setErros(novosErros);

    if (Object.keys(novosErros).length > 0) {
      return;
    }

    try {
      setCarregando(true);

      const dadosCadastro = {
        nome: formulario.nome.trim(),
        email: formulario.email.trim(),
        senha: formulario.senha,
      };

      await cadastrarUsuario(dadosCadastro);

      setMensagem({
        tipo: "sucesso",
        texto: "Cadastro realizado com sucesso!",
      });

      setFormulario({
        nome: "",
        email: "",
        senha: "",
        confirmarSenha: "",
      });

      setErros({});
    } catch (error) {
      const status = error.response?.status;
      const mensagemBackend = error.response?.data?.message;

      if (status === 409) {
        setMensagem({
          tipo: "erro",
          texto: mensagemBackend || "Este e-mail já está cadastrado.",
        });
      } else if (mensagemBackend) {
        setMensagem({
          tipo: "erro",
          texto: mensagemBackend,
        });
      } else {
        setMensagem({
          tipo: "erro",
          texto:
            "Não foi possível realizar o cadastro. Verifique sua conexão e tente novamente.",
        });
      }
    } finally {
      setCarregando(false);
    }
  }

  return (
    <main className={styles.container}>
      <section className={styles.card}>
        <h1>Criar conta</h1>
        <p>Preencha seus dados para começar.</p>

        <form onSubmit={handleSubmit} noValidate>
          <div className={styles.inputGroup}>
            <label htmlFor="nome">Nome completo</label>
            <input
              type="text"
              id="nome"
              name="nome"
              placeholder="Digite seu nome"
              maxLength={150}
              value={formulario.nome}
              onChange={handleChange}
              required
            />
            {erros.nome && <span className={styles.error}>{erros.nome}</span>}
          </div>

          <div className={styles.inputGroup}>
            <label htmlFor="email">E-mail</label>
            <input
              type="email"
              id="email"
              name="email"
              placeholder="Digite seu e-mail"
              value={formulario.email}
              onChange={handleChange}
              required
            />
            {erros.email && <span className={styles.error}>{erros.email}</span>}
          </div>

          <div className={styles.inputGroup}>
            <label htmlFor="senha">Senha</label>
            <input
              type="password"
              id="senha"
              name="senha"
              placeholder="Crie uma senha"
              minLength={8}
              maxLength={72}
              value={formulario.senha}
              onChange={handleChange}
              required
            />
            {erros.senha && <span className={styles.error}>{erros.senha}</span>}
          </div>

          <div className={styles.inputGroup}>
            <label htmlFor="confirmarSenha">Confirmar senha</label>
            <input
              type="password"
              id="confirmarSenha"
              name="confirmarSenha"
              placeholder="Digite sua senha novamente"
              value={formulario.confirmarSenha}
              onChange={handleChange}
              required
            />
            {erros.confirmarSenha && (
              <span className={styles.error}>{erros.confirmarSenha}</span>
            )}
          </div>

          <button type="submit" className={styles.button} disabled={carregando}>
            {carregando ? "Cadastrando..." : "Criar conta"}
          </button>
        </form>
        {mensagem && (
          <p
            className={`${styles.mensagem} ${
              mensagem.tipo === "erro"
                ? styles.mensagemErro
                : styles.mensagemSucesso
            }`}
            role="alert"
          >
            {mensagem.texto}
          </p>
        )}

        <p className={styles.loginLink}>
          Já possui uma conta? <a href="/login">Entrar</a>
        </p>
      </section>
    </main>
  );
}

export default Cadastro;
