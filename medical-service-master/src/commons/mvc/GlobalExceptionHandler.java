package commons.mvc;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.apachecommons.CommonsLog;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
@CommonsLog
public class GlobalExceptionHandler {
    @ExceptionHandler(Throwable.class)
    @ResponseBody
    public ResponseEntity<WebResult> handleControllerException(WebRequest request, Throwable ex){
        String error=ExceptionUtils.getMessage(ex);
        log.error(error,ex);
        WebResult webResult=WebResult.createFailureResult(error);
        return ResponseEntity.ok().body(webResult);
    }
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseBody
    public ResponseEntity<WebResult> handleConstraintViolationException(WebRequest request,ConstraintViolationException ex) {
        List<String> messageList = new ArrayList<>();
        ex.getConstraintViolations().forEach(constraintViolation -> {
            messageList.add(constraintViolation.getMessage());
        });
        String errors= StringUtils.join(messageList, ",");
        return ResponseEntity.ok(WebResult.createFailureResult(errors));
    }

}
