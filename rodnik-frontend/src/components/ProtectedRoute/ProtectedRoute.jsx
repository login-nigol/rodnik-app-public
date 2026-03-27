import { Navigate } from 'react-router-dom'

// Защищённый роут — если нет токена, редирект на логин
function ProtectedRoute({ children }) {
    const token = localStorage.getItem('token')

    // Токена нет — пользователь не залогинен
    if (!token) {
        return <Navigate to="/login" replace />
    }

    // Токен есть — показываем страницу
    return children
}

export default ProtectedRoute