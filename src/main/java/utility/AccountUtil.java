package utility;

public class AccountUtil {

    public static String generateAccountNumber(int customerId) {
        return "ACC" + String.format("%06d", customerId);
    }

}