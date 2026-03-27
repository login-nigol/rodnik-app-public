import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { login as loginApi } from '../../api/authApi'
import styles from './LoginPage.module.css'

// Страница входа
function LoginPage() {
    const [loginValue, setLoginValue] = useState('')
    const [password, setPassword] = useState('')
    const [error, setError] = useState('')
    const [loading, setLoading] = useState(false)

    // Хук для перенаправления после входа
    const navigate = useNavigate()

    const handleSubmit = async (e) => {
        e.preventDefault()
        setError('')
        setLoading(true)

        try {
            const data = await loginApi(loginValue, password)

            // Сохраняем токен и данные пользователя в localStorage
            localStorage.setItem('token', data.token)
            localStorage.setItem('user', JSON.stringify({
                login: data.login,
                role: data.role
            }))

            // Перенаправляем на главную страницу
            navigate('/home')
        } catch (err) {
            // Показываем ошибку от сервера
            const message = err.response?.data?.error || 'Ошибка входа'
            setError(message)
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className={styles.page}>
            <div className={styles.card}>
                <h1 className={styles.title}>РОДНИКЪ</h1>
                <p className={styles.subtitle}>Войдите в аккаунт</p>

                <form onSubmit={handleSubmit} className={styles.form}>
                    <input
                        type="text"
                        placeholder="Логин"
                        value={loginValue}
                        onChange={e => setLoginValue(e.target.value)}
                        className={styles.input}
                        autoFocus
                        required
                    />
                    <input
                        type="password"
                        placeholder="Пароль"
                        value={password}
                        onChange={e => setPassword(e.target.value)}
                        className={styles.input}
                        required
                    />

                    {error && <p className={styles.error}>{error}</p>}

                    <button
                        type="submit"
                        className={styles.button}
                        disabled={loading}
                    >
                        {loading ? 'Вход...' : 'Войти'}
                    </button>
                </form>

                <p className={styles.link}>
                    Нет аккаунта? <Link to="/register">Зарегистрироваться</Link>
                </p>
            </div>
        </div>
    )
}

export default LoginPage