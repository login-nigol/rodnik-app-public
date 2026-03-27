import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  // Настройка тестового окружения
    test: {
        environment: 'jsdom',
        globals: true,
        setupFiles: './src/setupTests.js',
        server: {
            deps: {
                inline: [
                  '@csstools/css-calc',
                  '@csstools/css-color-parser',
                  '@asamuzakjp/css-color'
                ]
            }
        }
    },
})
