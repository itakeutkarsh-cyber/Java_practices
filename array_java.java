public class array_java {
    public static void main(String[] args) {
        //Array is a collection of similar types of data
        //there are three main ways to create an array in Java

        //1. Declaration and memory allocation = int[] marks = new int[3];

        //2. Declaration and then memory allocation

        int [] marks;
         marks=new int[6];

//         //Initialization:

        marks[0]=23;
        marks[1]=32;
        marks[2]=41;
        marks[3]=14;
        marks[4]=50;
        marks[5]=87;

        System.out.println("print no.2 value");

        System.out.println(marks[2]);

        //3.Declaration, memory allocation and initialization together

        int [] home = {98, 45, 67, 89, 54};

        System.out.println("print no.4 value");

        System.out.println(home[4]);

        //Array indices starts from 0 and goes till (n-1),
        // where n is the size of the array.

        //Arrays have a length property which gives the length of the array.

        System.out.println("print length of array");

        System.out.println(marks.length);

        //We can make arrays with any datatypes.
        //1.float:

        float[] boys = new float[4];

        boys[0] = 54.3f;
        boys[1] = 52.4f;
        boys[2] = 25.5f;
        boys[3] = 45.6f;

        System.out.println("value no.2 of float");

        System.out.println(boys[2]);

        //2.String:

        String[] student = new String[5];

        student[0] = "Ram";
        student[1] = "Rahul";
        student[2] = "Ravi";
        student[3] = "Rakesh";
        student[4] = "Ramesh";

        System.out.println("name of student no.3");

        System.out.println(student[3]);



    }
}
