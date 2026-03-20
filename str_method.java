public class str_method{
    public static void main(String[] args) {

        System.out.println("Lets study about String method in Java.");

        String name = "Utkarsh";
//        System.out.println(name);
//
        int value = name.length();
//  a code who show the no. of letters of string.

        System.out.println(value);
//
        String lstring = name.toLowerCase();
//  a code who change the letters of String into small.
//
        System.out.println(lstring);
//
        String ustring = name.toUpperCase();
//  a code who change the letters of String into
//  capital form(large).

        System.out.println(ustring);

        String nonTrimmedstring = "  Utkarsh  ";
        System.out.println(nonTrimmedstring);

        System.out.println(nonTrimmedstring.trim());
//  a code who remove spaces from the String.
//

        System.out.println(name.substring(2));

        System.out.println(name.substring(5));

        System.out.println(name.substring(1));
//  a code who print the String form the given index no.


        System.out.println(name.substring(1,5));
//  a code who print the String from the given
//  starting index to ending.


        System.out.println(name.replace('k' , 'b'));
//  a code who change given String's old character
//  to a new given character.


        System.out.println(name.replace("sh" , "ma"));

        System.out.println(name.startsWith("ut"));
//  a code who shows that the String's beginning
//  char are true or false.


        System.out.println(name.startsWith("Uk"));
//  a code who shows that the String's beginning
//  char are true or false.


        System.out.println(name.startsWith("Utk"));

        System.out.println(name.endsWith("sh"));
//  a code who shows that the String's ending
//  char are true or false.


        System.out.println(name.endsWith("thi"));
//  a code who shows that the String's ending
//  char are true or false.


        System.out.println(name.charAt(6));
//  a code who shows that String's which char
//  lies at the given no.


        System.out.println(name.charAt(4));
//  a code who shows that String's which char
//  lies at the given no.


        System.out.println(name.indexOf("r"));
//  a code who shows the no. of index of String's
//  given char.


        System.out.println(name.indexOf("o"));
//  if the char is not lies in String's index,
//  then it shows (-1).


        System.out.println(name.lastIndexOf("s"));
//  a code who shows the starting char no. of
//  index before String's given char
        System.out.println(name.lastIndexOf("ar"));


        System.out.println(name.equals("utkarsh"));
//  a code who shows that our String is equal with
//  char and spelling to input or not.


        System.out.println(name.equalsIgnoreCase("UTKarsh"));
//  a code who ignores the char are in lower or uppercase,
//  but equals the spelling of the given String.


        System.out.println("My name is Utkarsh \n who are you");
//  \n = this is called escape sequence character,
//  there are so many types of it like:\" , \t , \\ ,etc.


    }
}