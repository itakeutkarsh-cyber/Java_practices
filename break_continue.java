public class break_continue {
    public static void main(String[] args) {

        System.out.println("Lets study break and continue function of java.");

// break statement: the break statement is used to exit the loop
// irrespective of whether the condition is true or false.
// Whenever a "break" is encountered inside the loop,
// the control is sent outside the loop.
// ex:



        int j = 0;
        while (j<50){
            System.out.println(j);
            System.out.println("Java is great");
            if (j==22){
                System.out.println("Ending the loop");
                break;
            }
            j++;
        }


// continue statement: this statement is used to immediately move
// to the next iteration of the loop. the control is taken to the
// next iteration thus skipping everything below
// "continue" inside the loop for that iteration.

    }
    }