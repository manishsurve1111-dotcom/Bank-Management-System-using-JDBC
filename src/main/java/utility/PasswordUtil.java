package utility;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;


public class PasswordUtil {


    public static String hash(String password) throws NoSuchAlgorithmException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest((password).getBytes(StandardCharsets.UTF_8));

            StringBuilder builder=new StringBuilder();

            for(byte value: hashed)
            {
                builder.append(String.format("%02x", value));
            }
            return builder.toString();

        }
        catch (NoSuchAlgorithmException e)
        {
            throw  new IllegalStateException("SHA-256 are not available");
        }
    }

}
