import { Routes, Route, Navigate } from 'react-router-dom'
import LoginPage from './pages/LoginPage/LoginPage.jsx'
import RegisterPage from './pages/RegisterPage/RegisterPage.jsx'
import HomePage from './pages/HomePage/HomePage.jsx'
import ProtectedRoute from './components/ProtectedRoute/ProtectedRoute.jsx'

// Роутинг приложения
function App() {
    return (
        <Routes>
            {/* Дефолтный маршрут — редирект на логин */}
            <Route path="/" element={<Navigate to="/login" replace />} />
            <Route path="/login" element={<LoginPage />} />
            <Route path="/register" element={<RegisterPage />} />

            {/* Защищённые роуты — только с токеном */}
            <Route path="/home" element={
                <ProtectedRoute>
                    <HomePage />
                </ProtectedRoute>
            } />
        </Routes>
    )
}

export default App