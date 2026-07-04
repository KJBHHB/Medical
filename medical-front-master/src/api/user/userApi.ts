import requestClient from "@/api/request.ts";
import type {DataPage} from "@/api/commons/dataPage.ts";
export interface User{
    userId?:string,
    username:string,
    password:string,
    fullName:string
}
export function findUserApi(pageNumber:number,pageSize:number):Promise<DataPage<User>>{
    return requestClient.get('system/findUser',{
        params:{
            pageNumber,
            pageSize
        }
    })
}

export function isUserNameExistApi(username:string):Promise<boolean>{
    return requestClient.get('/system/isUserNameExist',{
        params:{
            username
        }
    })
}

export function addOrUpdateUserApi(user:User):Promise<void>{
    return requestClient.post('/system/addUser',user)
}

export function deleteUserApi(usernames:string[]):Promise<void>{
    return requestClient.delete('/system/deleteUser',{
        params:{
            usernames
        }
    })
}

export function getUserApi(username:string):Promise<User>{
    return requestClient.get('/system/getUser',{
        params:{
            username
        }
    })
}