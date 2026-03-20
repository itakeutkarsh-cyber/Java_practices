public class loops {
    public static void main(String[] args) {

        System.out.println("Lets study about loops in Java.");

// Sometimes we want our programs to execute a few
// set of instructions over and over again,
// for ex: Print 1 to 1000, Print multiplication table of 5, etc.
// So we do this like:

        System.out.println("1");
        System.out.println("2");
        System.out.println("3");

// Loops make it easy for us to tell the computer
// that a given set of instructions need to be executed repeatedly.

// Types of loops: Primarily, there are three types of loops in Java:
// 1.while loops
// this keeps executing as long as the condition is true.
// ex: Print 1 to 10 numbers using while loop.

        System.out.println("using loops");
        int i = 1;  // assign the value
        while (i<=10){  // giving the condition & the condition is true.
            System.out.println(i);  // print i, tab tak jab tak condition true hoti rahegi.
            i++;  // update
        }
       System.out.println("finish while loop.");

// if the condition never becomes false,
// the while loop keeps getting executed.
// Such loop is known as an Infinite Loop.

// Write a program to print natural numbers from 100 to 200.

        System.out.println("using loop");
        int x = 100;
        while (x<=200){
            System.out.println(x);
            x++;
        }
        System.out.println("finish while loop");

// 2.do while loops
// this loop is similar to while loop
// except the fact that it is guaranteed to execute at least once.

// while: checks the condition & execute the code.
// do while: executes the code & then checks the condition.

// Write a program to print first n numbers using do while loop.

        System.out.println("using do while loop");
        int c = 1;
        do {
            System.out.println(c);
            c++;
        }while (c<=30);
        System.out.println("finish while loop");

// 3.for loops
// the syntax of a for loop looks like this:
//             for(initialize; check condition; update){
//              code;
//               }
// ex:
        System.out.println("using for loop");
        for (int y = 1; y<=10; y++){
            System.out.println(y);
        }
        System.out.println("finish for loop");

// Decrementing for loop:-

        System.out.println("using for loop");
        for (int d = 6; d>=0; d--){
            System.out.println(d);
        }
        System.out.println("finish for loop");

// This for loop keeps running until y becomes 0.

    }
}