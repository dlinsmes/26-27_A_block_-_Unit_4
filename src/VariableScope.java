public class VariableScope {

    public static void main(String [] args) {
        int [] n = {5, 1, 2, -3, 10, 2, 2, 4, 3};
        sort(n);
        //memory location, not array values
        System.out.println(n);

        for(int num: n) {
            System.out.print(num + " ");
        }
        System.out.println();

        String sentence = "the misha danced under the red turtle disco ball";
        String [] words = sentence.split(" ");
        for (String s: words)
            System.out.println(s);

        //substring() is overloaded bc there are multiple versions of
        //the method with the same name but differing parameters
        //-overloaded methods let you have flexibility the type data type and
        //quantity of parameters

        //gives the starting index of the first occurrence of the argument
        //-1 if it does not appear
        System.out.println( "samantha".indexOf("o") );

        String w1 = "apple";
        String w2 = "banana";

        //the string method compareTo(String) returns an int
        //to help you alphabetize the words
        //negative when left to right, the words are already in order
        //positive when left to right, the words are out of order
        //0 when the words are the same
        System.out.println("apple compare to banana: " + w1.compareTo(w2) );

        System.out.println("banana compare to apple: " + w2.compareTo(w1) );

        System.out.println("apple compare to apple: " + w1.compareTo("apple") );

        //the actual value doesn't matter - just look at the sign (pos or neg)
        String w3 = "and";
        System.out.println("apple compare to and: " + w1.compareTo(w3) );

        //NOT ON THE TEST - all capital letters are considered to come before any
        //lowercase letters
        String w4 = "Zebra";


        sort(words);
        for(String s: words)
            System.out.println(s);

        //the scope of these variables is only the method where they were
        //declared
        int a = 0;
        double b = -20.4;
        boolean c = false;
        String d = "potato";
        //for primitive data types (int, double, boolean, String) - if you pass
        //these values to a method, the method gets a COPY of the values instead
        //of the originals
        blah(a, b, c, d);
        //a b c d are STILL the original values, unchanged by the method
        System.out.println(a + " " + b + " " + c + " " + d);

        //DIFFERENT FOR ARRAYS:
        // a method WILL affect and change an array so the original array gets
        //modified
        System.out.println(n[0] + " before calling blah2()");
        blah2(n);
        System.out.println(n[0] + " after calling blah2()");

    }

    public static void blah(int a, double b, boolean c, String d) {
        a = 4;
        b = 3.7;
        c = true;
        d = "dinosaur";
    }

    public static void blah2(int[] nums) {
        nums[0] = -5;
    }

    //write selection sort in a method for an int array:
    public static void sort(int [] nums) {

        for (int i = 0; i < nums.length; i++) {
            int smallestI = i;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] < nums[smallestI]) {
                    smallestI = j;
                }
            }
            //swap values between positions i and smallestI
            int temp = nums[i];
            nums[i] = nums[smallestI];
            nums[smallestI] = temp;
        }

    }

    //overload sort() to accept a string array
    //and use the string method compareTo() to alphabetize the string array
    public static void sort(String [] words) {

        for (int i = 0; i < words.length; i++) {
            int smallestI = i;
            for (int j = i; j < words.length; j++) {
                if (words[j].compareTo(words[smallestI]) < 0 ) {
                    smallestI = j;
                }
            }
            //swap values between positions i and smallestI
            String temp = words[i];
            words[i] = words[smallestI];
            words[smallestI] = temp;
        }

    }
}
