package commons.security.rest;

import commons.mvc.WebResult;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import static commons.security.SecurityConfig.*;

@RestController
public class AuthController {
    @PostMapping(LOGIN_SUCCESS)
    public WebResult<Authentication> loginSuccess(@RequestAttribute Authentication authentication){
        return WebResult.createSuccessResult(authentication);
    }
    @PostMapping(LOGIN_FAILURE)
    public WebResult<String> loginFailure(@RequestAttribute String error){
        return WebResult.createFailureResult(error);
    }
    @RequestMapping(value = REQUIRE_AUTHENTICATION)
    public WebResult<String> requireAuthentication(@RequestAttribute(required = false) String error){
        return WebResult.createFailureResult(error);
    }
    @GetMapping(LOGOUT_SUCCESS)
    public WebResult<Authentication> logoutSuccess(@RequestAttribute(required = false) Authentication authentication){
        return WebResult.createSuccessResult(authentication);
    }
}
