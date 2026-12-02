package Learning.HackerRank.Java.Strings;

import java.util.Scanner;
import java.util.regex.Pattern;

public class PatternSyntaxChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();sc.nextLine();
        String[] str = new String[N];

        for ( int i = 0; i < N; i++ )
            {
                str[i] = sc.nextLine();
                try {
                    if ( Pattern.compile(str[i]) != null )
                        System.out.println("Valid");
                } catch (Exception e) {
                    System.out.println("Invalid");
                }
            }
    }
}
