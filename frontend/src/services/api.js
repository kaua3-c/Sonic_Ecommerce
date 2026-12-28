import axios from "axios";

const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL || "http://localhost:8080",
});

api.interceptors.request.use((config) => {
  const dadosSalvos = localStorage.getItem("sonic-auth");

  if (dadosSalvos) {
    try {
      const auth = JSON.parse(dadosSalvos);

      if (auth?.token) {
        config.headers.Authorization = `${auth.tipo || "Bearer"} ${auth.token}`;
      }
    } catch {
      localStorage.removeItem("sonic-auth");
    }
  }

  return config;
});

export default api;
