package commons.security.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.apache.commons.lang3.time.DateUtils;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

public class JwtUtil {
    public static String encodeJwt(String applicationName,String username,String password,int expiresSecond){
        Algorithm algorithm=Algorithm.HMAC512(password);
        JWTCreator.Builder builder=JWT.create();
        builder.withHeader(new HashMap<>(){{
            put("typ","JWT");
            put("alg","HS512");
        }});
        builder.withIssuer(applicationName);//签发者
        builder.withSubject(username);//主题
        builder.withAudience(username);//接收方
        Date now=new Date();
        builder.withIssuedAt(now);//签发时间
        Date expires=DateUtils.addSeconds(now,expiresSecond);
        builder.withExpiresAt(expires);//过期时间
        builder.withNotBefore(now);//生效时间
        String token=builder.sign(algorithm);
        Base64.Encoder encoder=Base64.getEncoder();
        return encoder.encodeToString(token.getBytes());
    }
    public static boolean verifierJwt(String password, String jwt){
        Base64.Decoder decoder=Base64.getDecoder();
        byte[] bytes=decoder.decode(jwt);
        String token=new String(bytes);
        Algorithm algorithm=Algorithm.HMAC512(password);
        JWTVerifier verifier=JWT.require(algorithm).build();
        boolean result=false;
        try {
            verifier.verify(token);
            result=true;
        } catch (JWTVerificationException e) {
            result=false;
        }
        return result;
    }

    public static String decodeJwtSubject(String jwt) {
        String subject;
        try {
            Base64.Decoder decoder=Base64.getDecoder();
            byte[] bytes=decoder.decode(jwt);
            String tokens=new String(bytes);
            DecodedJWT decodeJWT=JWT.decode(tokens);
            return decodeJWT.getSubject();
        }catch (Exception e){
           subject=null;
        }
        return subject;
    }
}
