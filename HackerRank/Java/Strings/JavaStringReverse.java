package Learning.HackerRank.Java.Strings;

import java.util.Scanner;

public class JavaStringReverse {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int flag=0;
        sc.close();
        char[] str_coll = str.toCharArray();
        for ( int i=0; i <= str_coll.length/2; i++ )
        { 
            if ( str_coll[i] != str_coll[str_coll.length-i-1] )
                flag=1;
        }
        if (flag==0)
            System.out.println("Yes");
        else System.out.println("No");
    }
}
