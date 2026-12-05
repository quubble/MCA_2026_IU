import java.util.*;
import java.io.*;

public class method_overloading {

  public static int add(int a, int b, int c){
    return a+b+c;
  }

  
    public static int add(int a,int b)
    {
        return a+b;
    }
  public static void main(String args[]) {
    System.out.println("Eneter three numbers: ");
    Scanner sc = new Scanner(System.in);
    int a= sc.nextInt();
    int b= sc.nextInt();
    int c= sc.nextInt();

    int r = add(a,b,c);
    int z = add(a,b);
    
    System.out.println("Sum of x+y = " + z);
    System.out.println("Sum of a+b+c = " + r);
  }
}