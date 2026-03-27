import { render, screen } from '@testing-library/react'
import { MemoryRouter } from 'react-router-dom'
import ProtectedRoute from '../components/ProtectedRoute/ProtectedRoute.jsx'

// Тесты для защищённого роута
describe('ProtectedRoute', () => {

    // Очищаем localStorage перед каждым тестом
    beforeEach(() => {
        localStorage.clear()
    })

    test('редиректит на логин если нет токена', () => {
        render(
            <MemoryRouter initialEntries={['/home']}>
                <ProtectedRoute>
                    <div>Защищённый контент</div>
                </ProtectedRoute>
            </MemoryRouter>
        )
        // Защищённый контент не должен отображаться
        expect(screen.queryByText('Защищённый контент')).not.toBeInTheDocument()
    })

    test('показывает контент если токен есть', () => {
        // Устанавливаем токен
        localStorage.setItem('token', 'test-token')

        render(
            <MemoryRouter>
                <ProtectedRoute>
                    <div>Защищённый контент</div>
                </ProtectedRoute>
            </MemoryRouter>
        )
        // Контент должен отображаться
        expect(screen.getByText('Защищённый контент')).toBeInTheDocument()
    })
})