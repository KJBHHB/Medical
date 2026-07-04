export interface DataPage<T>{
    totalCount: number;
    pageNumber: number;
    pageSize: number;
    content:T[]
}