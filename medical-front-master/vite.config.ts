import {fileURLToPath, URL} from 'node:url'

import {defineConfig} from 'vite'
import vue from '@vitejs/plugin-vue'
import vueDevTools from 'vite-plugin-vue-devtools'

// https://vite.dev/config/
export default defineConfig({
    plugins: [
        vue(),
        vueDevTools(),
    ],
    resolve: {
        alias: {
            '@': fileURLToPath(new URL('./src', import.meta.url))
        },
    },
    base:'',
    build:{
        outDir:'dist/html',
    },
    server: {
        host: '0.0.0.0',
        port: 8101,
        cors: true,
        proxy: {
            '/api':{
                target: 'http://192.168.57.128:8080',
                rewrite: (path) => path.replace(/^\/api/, ''),
                changeOrigin: true

            }
        }
    }
})
