import axios from "axios";
import {loginUserStore} from "@/stores/loginUser.ts";
import router from "@/router";
const requestClient = axios.create({
    baseURL:import.meta.env.VITE_SERVER_URL
})

requestClient.interceptors.request.use(
    function (config) {
        const userStore =loginUserStore()
        if (config.url !=import.meta.env.VITE_LOGIN_URL && userStore.currentUser.isLoggedIn){
            config.headers['Authorization'] = `Bearer ${userStore.accessToken}`
        }
        return config;
    },
    function (error) {
        return Promise.reject(error);
    }
)
requestClient.interceptors.response.use(
    function (response) {
    //2xx正常返回
    let success=response.data.success;
    if (success){
        return response.data.data
    }else {
        return Promise.reject(response.data.error);
    }
},
    async function (error){
    //2xx异常返回
    let errorMsg;
    if (error.status === 401){
        await router.push({
            name: 'login'
        })
        errorMsg=error.response.data.error
    }else{
        if (error.response&&error.response.data.error) {
            errorMsg=error.response.data.error;
        }else {
            errorMsg=error.message
        }
    }
    return Promise.reject(errorMsg)
});
export default requestClient;