// запросы к auth-service
import axios from 'axios'

// Базовый URL auth-service
// const API_URL = 'http://localhost:8081/api/auth'

// Базовый URL auth-service — боевой сервер
// const API_URL = 'http://45.131.109.248:8081/api/auth'

// URL берётся из .env файла
// В разработке: http://localhost:8081/api/auth
// В проде: http://45.131.109.248:8081/api/auth
const API_URL = import.meta.env.VITE_API_URL

// Регистрация нового пользователя
export const register = async (login, email, password) => {
    const response = await axios.post(`${API_URL}/register`, {
        login,
        email,
        password
    })
    return response.data // { token, login, role }
}

// Вход в систему
export const login = async (loginValue, password) => {
    const response = await axios.post(`${API_URL}/login`, {
        login: loginValue,
        password
    })
    return response.data // { token, login, role }
}