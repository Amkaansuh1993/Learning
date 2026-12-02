package Learning.HackerRank.Java.Strings;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ValidUsernameRegularExpression {
    public static void main(String[] args) {
        class UserNameValidator {
            String Pattern="^[A-Za-z]{1}[A-Za-z0-9_]{7,29}";
        }

        UserNameValidator userNameValidator = new UserNameValidator();
        
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();sc.nextLine();
        for ( int i=0; i<N; i++){
            String str = sc.nextLine();
            if ( Pattern.matches(userNameValidator.Pattern, str) )
                System.out.println("Valid");
            else System.out.println("Invalid");
        }

        
    }
}
