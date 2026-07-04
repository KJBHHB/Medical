<!DOCTYPE html>
<html lang="en" xmlns="http://www.w3.org/1999/html">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
</head>
<body>
    <#list users.content as user>
    <span>用户名:${user.username},<#if user.fullName??>${user.fullName}</#if></span><#sep>,<br>
    </#list>
    <br>
    共${users.pageNumber}页，共${users.totalCount}条，当前第${users.totalPage}页，每页${users.pageSize}条<br>
    <#if users.pageNumber gt 1 >
    <a href="/system/findUserFtl?pageNumber=${users.pageNumber-1}&pageSize=${users.pageSize}">上一条</a>
    </#if>
    <#if users.pageNumber lt users.totalPage>
    <a href="/system/findUserFtl?pageNumber=${users.pageNumber+1}&pageSize=${users.pageSize}">下一条</a>
    </#if>
</body>
</html>