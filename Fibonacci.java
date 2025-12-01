import java.util.*;
public class Fibonacci {
    public static void main(String[] args){
        //first method
        System.out.println(" First method ");
        Scanner in=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=in.nextInt();
        int a=0;
        int b=1;
        System.out.print(a+" "+b+" ");
        for(int i=2;i<n;i++){
            int c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
        }
        System.out.println();
        System.out.println("Second method ");
        //second method
        System.out.print("Enter a number:");
        int c=in.nextInt();
        int a1=0;
        int b1=1;
        while(c<=n){
            int t=b1;
            b1=b1+a1;
            a1=t;
            c++;
        }
        System.out.println(b);
    }
}
