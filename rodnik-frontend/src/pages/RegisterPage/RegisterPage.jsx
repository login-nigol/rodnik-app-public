import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { register as registerApi } from '../../api/authApi'
import styles from './RegisterPage.module.css'

// Страница регистрации
function RegisterPage() {
    const [login, setLogin] = useState('')
    const [email, setEmail] = useState('')
    const [password, setPassword] = useState('')
    const [error, setError] = useState('')
    const [loading, setLoading] = useState(false)

    const navigate = useNavigate()

    const handleSubmit = async (e) => {
        e.preventDefault()
        setError('')
        setLoading(true)

        try {
            const data = await registerApi(login, email, password)

            // Сохраняем токен сразу после регистрации
            localStorage.setItem('token', data.token)
            localStorage.setItem('user', JSON.stringify({
                login: data.login,
                role: data.role
            }))

            // После регистрации — на главную
            navigate('/home')
        } catch (err) {
            // Ошибки валидации приходят как объект { поле: сообщение }
            const data = err.response?.data
            if (typeof data === 'object' && !data.error) {
                // Показываем первую ошибку валидации
                const firstError = Object.values(data)[0]
                setError(firstError)
            } else {
                setError(data?.error || 'Ошибка регистрации')
            }
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className={styles.page}>
            <div className={styles.card}>
                <h1 className={styles.title}>РОДНИКЪ</h1>
                <p className={styles.subtitle}>Создать аккаунт</p>

                <form onSubmit={handleSubmit} className={styles.form}>
                    <input
                        type="text"
                        placeholder="Логин"
                        value={login}
                        onChange={e => setLogin(e.target.value)}
                        className={styles.input}
                        autoFocus
                        required
                    />
                    <input
                        type="email"
                        placeholder="Email"
                        value={email}
                        onChange={e => setEmail(e.target.value)}
                        className={styles.input}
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
                        {loading ? 'Регистрация...' : 'Зарегистрироваться'}
                    </button>
                </form>

                <p className={styles.link}>
                    Уже есть аккаунт? <Link to="/login">Войти</Link>
                </p>
            </div>
        </div>
    )
}

export default RegisterPage