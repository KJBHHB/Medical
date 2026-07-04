package commons.mvc;

import lombok.Data;

import java.io.Serializable;

@Data
public class WebResult<T> implements Serializable {
    private boolean success;
    private String error;
    private T data;
    private String message;
    private int code;
    private WebResult() {}

    public static<T> WebResult<T> createSuccessResult(T data) {
        WebResult<T> webResult=new WebResult<>();
        webResult.setSuccess(true);
        webResult.setData(data);
        webResult.setMessage("操作成功");
        webResult.setCode(20000);
        return webResult;
    }
    public static<T> WebResult<T> createSuccessResult() {
        WebResult<T> webResult=new WebResult<>();
        webResult.setSuccess(true);
        webResult.setMessage("操作成功");
        webResult.setCode(20000);
        return webResult;
    }
    
    public static<T> WebResult<T> createSuccessResult(T data, String message) {
        WebResult<T> webResult=new WebResult<>();
        webResult.setSuccess(true);
        webResult.setData(data);
        webResult.setMessage(message);
        webResult.setCode(20000);
        return webResult;
    }

    public static<T> WebResult<T> createFailureResult(String error) {
        WebResult<T> webResult=new WebResult<>();
        webResult.setSuccess(false);
        webResult.setError(error);
        webResult.setCode(50000);
        return webResult;
    }
    
    // 兼容控制器中使用的方法名
    public static<T> WebResult<T> createSuccessWebResult(T data) {
        return createSuccessResult(data);
    }
    
    public static<T> WebResult<T> createSuccessWebResult() {
        return createSuccessResult();
    }
    
    public static<T> WebResult<T> createSuccessWebResult(T data, String message) {
        return createSuccessResult(data, message);
    }
    
    public static<T> WebResult<T> createFailureWebResult(String error) {
        return createFailureResult(error);
    }
}
