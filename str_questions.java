public class str_questions {

    public static void main(String[] args) {

        System.out.println("Lets solve the questions");

// Que1: Write a Java Programme to convert a String to lowercase.

        String name = "UTKARSH TIWARI";
        name = name.toLowerCase();
        System.out.println(name);


// Que2: Write a Java Programme to replace spaces with underscores.

        String text = "Vishnu is a good boy.";
        text = text.replace(" ","_");
        System.out.println(text);


// Que3: Write a Java Programme to replace name heading with actual name.

        String letter = "Dear <|name|>, Have a great day.";
        letter = letter.replace("<|name|>","Vikram");
        System.out.println(letter);




    }
}