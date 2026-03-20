public class brk_cont_Questions {
    public static void main(String[] args) {

        System.out.println("Lets solve the questions.");

// Que1: Write a Java program to print the pattern ****
//                                                 ***
//                                                 **
//                                                 *


       int n = 4;
       for (int i=n; i>0; i--){
           for (int j=0;j<i;j++){
               System.out.print("*");
           }
           System.out.print("\n");
       }

// Write a program to sum first n even numbers using for loop.

        int sum = 0;
        int m = 4;
        for (int i = 0;i<m;i++){
            sum = sum +(2*i);
        }
        System.out.println("Sum of even numbers is: ");
        System.out.println(sum);
//        first 4 even numbers are: 0+2+4+6=12

// Write a program to print multiplication table of
// a given number n using loops.



    }
}