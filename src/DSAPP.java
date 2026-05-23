import java.util.Scanner;

public class DSAPP {


    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Your String that need to print the value of the each char in the string into the integer:");
        String str=sc.nextLine();

        int result=0;
        for(int i=0;i<str.length()-1;i++)
        {
            char a=str.charAt(i);
            char b=str.charAt(i+1);

            int aa=a;
            int bb=b;

            int c= Math.abs(aa-bb);

            result+=c;

            //System.out.println(aa +" "+ bb);

            System.out.println(c);

        }
        System.out.println("result of the given string value is: "+result);
    }
}
