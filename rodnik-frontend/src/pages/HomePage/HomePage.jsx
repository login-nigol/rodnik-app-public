import { useNavigate } from 'react-router-dom'
import styles from './HomePage.module.css'

// Главная страница — после входа
function HomePage() {
    const navigate = useNavigate()

    // Получаем данные пользователя из localStorage
    const user = JSON.parse(localStorage.getItem('user'))

    const handleLogout = () => {
        // Очищаем токен и данные пользователя
        localStorage.removeItem('token')
        localStorage.removeItem('user')
        navigate('/login')
    }

    return (
        <div className={styles.page}>
            <div className={styles.header}>
                <h1 className={styles.logo}>РОДНИКЪ</h1>
                <div className={styles.userInfo}>
                    <span className={styles.userName}>👤 {user?.login}</span>
                    <button onClick={handleLogout} className={styles.logoutBtn}>
                        Выйти
                    </button>
                </div>
            </div>

            <div className={styles.content}>
                <h2>Добро пожаловать, {user?.login}! 🌿</h2>
                <p>Роль: {user?.role}</p>
            </div>
        </div>
    )
}

export default HomePage