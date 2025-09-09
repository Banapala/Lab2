/**
 * This is a program to print out values
 * as a way to verify that I learned this section!
 * @author Felix Ponomarenko
 * @since 9/7/2025
 * @version v1.0
 */
public class Imprecision
{
   public static void main(String [] args)
   {
       double x;
       double y;
       double z;
       
       x=12345.6789e200;
       y=1/x;
       z=x*y;
       
       System.out.println("The value of x is: " + x);
       System.out.println("The value of y is: " + y);
       System.out.println("The value of z (x*y) is: " + z);
       System.out.println("The value of 1 - z is: " + (1-z));
   }
    }