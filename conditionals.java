import java.util.Scanner;

public class conditionals {

    public static void main(String[] args) {

        System.out.println("Lets study about conditionals method of Java.");

        int age;
        System.out.print("Enter your age:");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();

        switch (age){
            case 18:
                System.out.println("You are going to become an adult!");
                break;

            case 21:
                System.out.println("You are going to join a job!");
                break;

            case 25:
                System.out.println("You are having promotion in job!");
                break;

            case 60:
                System.out.println("You are going to get retired from job!");
                break;

            default:
                System.out.println("Enjoy your life!");

        }
        System.out.println("Thanks for using my Java Code!");
        sc.close();


    }
}

//        System.out.println("Lets start conditional statements.");
//        int age = 20;
//
//        if (age>18){
// 'if' means = (conditions to be checked)
//
//            System.out.println("Yeah! you can drive.");
//  statements if the 'if' condition true.
//
//        }
//        else {
//            System.out.println("Uh oh! you cannot drive.");
// statements if the condition not true(False).
//
//        int age;
//        System.out.print("Enter your age:");
//        Scanner sc = new Scanner(System.in);
//        age = sc.nextInt();
//
//        int age;
//        System.out.println("Enter your age:");
//        Scanner sc = new Scanner(System.in);
//        age = sc.nextInt();
//
//        if (age>56){
//
//
//
//
//            System.out.println("You are Experienced!");
//
//        } else if (age>46) {
//            System.out.println("You are Half-Experienced!");
//
//        } else if (age>36) {
//            System.out.println("You are Semi-Experienced!");
//
//        } else {
//            System.out.println("You are not Experienced!");
//
//
//        }
//    }
//    }
//
//    }
//}