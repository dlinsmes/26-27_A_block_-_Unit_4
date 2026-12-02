public class OverloadedMethods {

    public static void main(String [] args) {
        //count and output how many times a letter
        //appears in a word: ex: a in banana --> 3
        String word = "banana";

        int count = 0;

        for (int i = 0; i < word.length(); i++) {
            //substring indexing - inclusive of the first index, exclusive
            //of the second index so for just one char, use consecutive index
            //values
            String letter = word.substring(i, i+1);
            System.out.println(letter);
            if(letter.equals("a")) {
                count++;
            }
        }
        System.out.println(count + " letter a in banana");

        //this will call and run the method code but since we
        // don't print or save the value returned, nothing happens
        howManyLetters("sourdough", "o");

        System.out.println( howManyLetters("sourdough", "o") + " letter o in sourdough ");


        //String methods
        //-substring(int a, int b) - returns a string defined by the starting
        //index a and exclusive of the ending index b
        //-substring(int a) - returns a string defined by the starting
        //index a and ending at the end of the string

        System.out.println(word.substring(2));


        //-length() - returns an int representing how many
        // characters are in the string, no parameters

        //-indexOf(String s) - return an int representing the first index
        //where s appears in the word
        //when s does NOT appear in the word, indexOf returns -1
        //when s is more than just one character, indexOf gives the
        //starting index, ex "na" in banana starts at index 2
        System.out.println(word.indexOf("a") + " is where the first a in banana is");

        //split(String s) - returns a string array,
        // will cut up a string into multiple words separated by s
        String sentence = "the lazy frog jumps b leaps over the rocky lazy dog x";
        String [] words = sentence.split(" ");
        for(String s: words)
            System.out.println(s);


        //the quantity and data type of passed values (arguments)
        //needs to match how the method was defined
        System.out.println( max(20, 58) +  " is bigger");

        System.out.println( max(4, 7, 10) +  " is bigger");

        System.out.println( max(20.4, 58.9) +  " is bigger");

    }

    //write a method that calculates how many times a letter
    //appears in a word
    //return type int bc we're counting how many times
    //two params: one string for the word, another string for the letter
    public static int howManyLetters(String word, String letter) {

        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            String currentletter = word.substring(i, i+1);
            if(currentletter.equals(letter)) {
                count++;
            }
        }

        //eventually this method needs to return an int value
        //bc we defined the return type to be int
        return count;
    }

    //there are two versions of substring:
    // one that takes one param, another that takes 2 params

    //Overloaded methods - you can have multiple methods with the same name
    //but differing quantities of parameters

    public static int max(int a, int b) {
        if (a > b) {
            return a;
        }
        //an else isn't necessary bc once the first return is reached,
        //the method code will stop
        return b;
    }

    //when you call the max() method, java will look at
    //how many arguments you pass to determine which version
    //of the method you're intending to call

    public static int max(int c, int d, int e) {
        if (c > e && c > d)
            return c;
        if (d > c && d > e)
            return d;
        return e;
    }

    //you can overload a method multiple times
    //and changing the parameter data type will let you keep
    //the same quantity of params

    //-the param names can also be the same between multiple methods
    //-the scope of each parameter is only the method it's defined for
    public static double max(double a, double b) {
        if (a > b) {
            return a;
        }
        //an else isn't necessary bc once the first return is reached,
        //the method code will stop
        return b;
    }

    public static int max(int a, int b, int c, int d) {
        //you can call one overloaded method inside a different one

        //check the biggest of a,b,c first, then compare to d
        if (max(a,b,c) > d)
            return max(a,b,c);

        return d;

        //same thing
        //return max( max(a,b,c), d );

    }

    //overload print() to accept different data types when called
    public static void print(String s) {
        System.out.println(s);
    }
    public static void print(int i) {
        print("" + i);
    }

    public static void print(double d) {
        print("" + d);
    }
}
