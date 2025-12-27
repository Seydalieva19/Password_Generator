import java.util.Random;

public class PasswordGenerator {
    static void main() {

        String upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCase = "abcdefghijklmnopqrstuvwxyz";
        String number = "0123456789";
        String symbol = "@#$%!&*?";

        String source = upperCase + lowerCase + number + symbol;

        Random rand = new Random();
        String password = "";

        int length = 13;

        password+= symbol.charAt(rand.nextInt(symbol.length()));
        password+= upperCase.charAt(rand.nextInt(upperCase.length()));
        password+= number.charAt(rand.nextInt(number.length()));
        password+= lowerCase.charAt(rand.nextInt(lowerCase.length()));

        while(password.length() < length){
            password+= source.charAt(rand.nextInt(source.length()));

        }

        System.out.println("security password: " + password);


    }


}
