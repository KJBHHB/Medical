//import './assets/main.css'

import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPersistence  from 'pinia-plugin-persistedstate'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import zhCn from 'element-plus/es/locale/lang/zh-cn'


import App from './App.vue'
import router from './router'

const app = createApp(App)
const pinia =createPinia()
pinia.use(piniaPersistence)
app.use(pinia)
app.use(router)

app.use(ElementPlus,{
    size:'default',
    zIndex:2000,
    locale:zhCn
})
app.config.errorHandler =(err, instance, info) => {
    if (err){
        app.config.globalProperties.$message(err)
    }else {
        app.config.globalProperties.$message(info)
    }

}
app.mount('#app')
