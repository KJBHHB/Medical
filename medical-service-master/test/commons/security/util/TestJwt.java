package commons.security.util;

import org.junit.jupiter.api.Test;

public class TestJwt {
    @Test
    public void testEncode(){
        String applicationName="medical";
        String username="admin";
        String password="admin";
        int exp=600;
        String jwt=JwtUtil.encodeJwt(applicationName,username,password,exp);
        System.out.println(jwt);

    }
    @Test
    public void testVerify(){
        String jwt="ZXlKMGVYQWlPaUpLVjFRaUxDSmhiR2NpT2lKSVV6VXhNaUo5LmV5SnBjM01pT2lKdFpXUnBZMkZzSWl3aWMzVmlJam9pWVdSdGFXNGlMQ0poZFdRaU9pSmhaRzFwYmlJc0ltbGhkQ0k2TVRjMU9EZzFOVEF5TWl3aVpYaHdJam94TnpVNE9EVTFOakl5TENKdVltWWlPakUzTlRnNE5UVXdNako5LjhHZDIyc2FYbS1RV1luaXF1RFE5ODQzUjA3WUNlcGItemlub09ucE1XT2VReXU4bnhlaG5KZUxqb25Lc3NYdk1SSzJmcjdwd2RhX3NfTWhsZ1lVcVNB";
        String password="admin";
        if (JwtUtil.verifierJwt(password,jwt))
        {
            System.out.println("有效的token");
        }else{
            System.out.println("无效的token");
        }
    }
}
