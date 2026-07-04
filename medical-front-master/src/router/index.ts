import {createRouter, createWebHistory} from 'vue-router'
import {loginUserStore} from "@/stores/loginUser.ts";

const router = createRouter({
    history: createWebHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: '/',
            name: 'login',
            component: () => import('@/views/LonginView.vue'),
        },
        {
            path: '/mainLayout',
            name: 'mainLayout',
            component: () => import('@/views/MainLayout.vue'),
            children: [
                {
                    path: 'welcome',
                    name: 'welcome',
                    component: () => import('@/views/Welcome.vue'),
                },
                {
                    path: 'userList',
                    name: 'userList',
                    component: () => import('@/views/user/UserListView.vue'),
                },
            ]
        },
    ],
})
router.beforeEach((to, from) =>{
    if (to.name==='login'){
        return true
    } else {
        const userStore=loginUserStore()
        if (userStore.currentUser.isLoggedIn){
            return true
        }else {
            return {
                name:'login',
            }
        }
    }
    return true
} )
router.afterEach((to, from, failure) =>{

})
export default router
