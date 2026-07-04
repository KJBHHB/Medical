import {ref, computed} from 'vue'
import {defineStore} from 'pinia'

export interface LoginUser {
    fullName: string,
    username: string,
    accessToken: string,
    isLoggedIn: boolean

}

export const loginUserStore = defineStore('loginUser', () => {
    const currentUser = ref<LoginUser>({
        fullName: '',
        username: '',
        accessToken: '',
        isLoggedIn: false,
    })
    const accessToken = computed(() => currentUser.value?.accessToken)

    function saveToken(token: string) {
        currentUser.value.accessToken = token
        currentUser.value.isLoggedIn = true
    }

    function login(loginUser: LoginUser) {
        currentUser.value = loginUser
    }
    function logout() {
        currentUser.value={
            fullName: '',
            username: '',
            accessToken: '',
            isLoggedIn: false,
        }
    }

    return {currentUser, accessToken, saveToken, login, logout}
}, {
    persist: {
        storage: sessionStorage
    }
})
