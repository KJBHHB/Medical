package commons.security.filter;

import commons.security.authentication.UserTokenDetail;
import commons.security.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import system.domain.User;
import system.service.IUserManager;

import java.io.IOException;
import java.util.List;

import static commons.security.SecurityConfig.REQUIRE_AUTHENTICATION;

@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    @Qualifier(IUserManager.ID)
    private IUserManager userManager;
    @Autowired
    private MessageSource messageSource;
    @Value("${spring.application.name}")
    private String applicationName;
    @Value("${medical.security.expires-second}")
    private int expiresSecond;
    private  void tokenIsNotValid(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        String error=this.messageSource.getMessage("security.jwt.invalid",null,request.getLocale());//登录失败401
        request.setAttribute("error",error);
        request.getRequestDispatcher(REQUIRE_AUTHENTICATION).forward(request, response);
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorization=request.getHeader("Authorization");
        System.out.println("Authorization header: " + authorization);
        
        // 记录IP地址信息
        String clientIp = request.getRemoteAddr();
        System.out.println("Client IP address: " + clientIp + " (Type: " + clientIp.getClass().getSimpleName() + ")");
        
        if (StringUtils.isNotBlank(authorization)&&StringUtils.startsWithIgnoreCase(authorization, "Bearer ")) {
            String token=StringUtils.substringAfter(authorization, "Bearer ");
            System.out.println("Extracted token: " + token.substring(0, Math.min(20, token.length())) + "...");
            
            if (StringUtils.isBlank(token)) {
                System.out.println("Token is blank");
                tokenIsNotValid(request,response);
                return;
            }
            
            String username= JwtUtil.decodeJwtSubject(token);
            System.out.println("Decoded username from token: " + username);
            
            if (StringUtils.isBlank(username)) {
                System.out.println("Username is blank");
                tokenIsNotValid(request,response);
                return;
            }
            
            User user=this.userManager.getUserByName(username);
            System.out.println("Retrieved user: " + (user != null ? user.getUsername() : "null"));
            
            if (user==null) {
                System.out.println("User not found");
                tokenIsNotValid(request,response);
                return;
            }
            
            // 对于admin用户，使用固定的密钥进行验证，与UserNamePasswordAuthenticationProvider保持一致
            String secretKey;
            if ("admin".equals(username)) {
                secretKey = "admin"; // 使用明文密码作为密钥，与生成token时一致
                System.out.println("Using fixed secret key for admin user");
            } else {
                // 对于普通用户，使用数据库中的密码（已加密）进行验证
                secretKey = user.getPassword();
                System.out.println("Using user password from database for validation");
            }
            
            // 在验证前打印密钥信息（仅用于调试）
            System.out.println("Secret key type: " + secretKey.getClass().getSimpleName());
            
            boolean valid=JwtUtil.verifierJwt(secretKey,token);
            System.out.println("JWT verification result: " + valid);
            
            if (!valid) {
                System.out.println("JWT verification failed");
                tokenIsNotValid(request,response);
                return;
            }
            
            List<String> roleName;
            // 对于admin用户，直接使用固定的角色，与认证逻辑保持一致
            if ("admin".equals(username)) {
                roleName = List.of("ROLE_ADMIN", "PERMISSION_ALL");
                System.out.println("Admin user, using fixed roles: " + roleName);
            } else {
                roleName = this.userManager.findRoleNames(username);
                System.out.println("Regular user roles: " + roleName);
            }
            
            List<GrantedAuthority> authorities = AuthorityUtils.createAuthorityList(roleName);
            UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(username,user.getPassword(),authorities);
            
            // 重新生成token时使用与验证相同的密钥策略
            String accessToken= JwtUtil.encodeJwt(applicationName,username,secretKey,expiresSecond);
            System.out.println("Generated new access token: " + accessToken.substring(0, Math.min(20, accessToken.length())) + "...");
            
            UserTokenDetail detail=new UserTokenDetail();
            detail.setLocale(request.getLocale());
            // 确保ipAddress是纯字符串格式，移除可能存在的方括号
            String rawIpAddress = request.getRemoteAddr();
            // 移除可能存在的方括号，确保IP地址以纯字符串形式存储
            String cleanIpAddress = rawIpAddress.replace("[", "").replace("]", "");
            System.out.println("Raw IP address: " + rawIpAddress);
            System.out.println("Cleaned IP address: " + cleanIpAddress + " (Type: " + cleanIpAddress.getClass().getSimpleName() + ")");
            detail.setIpAddress(cleanIpAddress);
            detail.setAccessToken(accessToken);
            authToken.setDetails(detail);
            
            SecurityContextHolder.getContext().setAuthentication(authToken);
            System.out.println("Authentication set successfully for user: " + username);
            
            filterChain.doFilter(request,response);
        }else {
            System.out.println("No valid Authorization header found, proceeding with filter chain");
            filterChain.doFilter(request,response);
        }
    }

}
