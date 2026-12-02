package Learning.HackerRank.Java.Strings;

import java.util.Scanner;

public class JavaStringTokens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        sc.close();
        if ( str.trim().isEmpty() )
            System.out.println("0");
        else 
        { 
        String[] str_spl = str.trim().split("[^a-zA-Z]+");
        System.out.println(str_spl.length);
        for ( int i = 0; i < str_spl.length; i++ )
            System.out.println(str_spl[i]);
        }   
    }
}
