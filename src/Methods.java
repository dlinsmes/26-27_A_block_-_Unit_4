public class Methods {
    public static void main(String [] args) {
        //write code that will calculate the sum of values
        //between 2 provided numbers
        //ex: 4 and 8 --> 4 + 5 + 6 + 7 + 8
        int small = 4;
        int big = 8;

        int sum = 0;
        for (int i = small; i <= big; i++) {
            sum += i;
        }
        System.out.println("sum of values between " + small +
                " and "  + big + " is " + sum);

        //Methods (same as functions) allow you to trigger the same code to run
        //in different places in your program
        //-just need to define (write) the needed code once, then call (use)
        //the function anywhere in your program

        //when you provide values for the method call, the values are called arguments
        //and the data type, quantity, and sequence of the arguments needs to match
        //how the method was defined - two int args for small and big

        //IMPORTANT - calling the method will not automatically output or do anything with the returned value
        //-the method code WILL get triggered, but no difference in output will appear from this line
        sumBtwn(1, 5);

        //-can save the returned value to a variable first, then use the variable to print or do other operations
        int s = sumBtwn(10, 15);
        System.out.println(s);

        //can also pass directly to a print statement bc the returned value will get output
        System.out.println( sumBtwn(20, 30) );

        //-treat the method call as if it's an int value/variable
        int twoSums = sumBtwn(11, 20) + sumBtwn(1, 10);
        System.out.println(twoSums);

        //invalid method calls:

        //too many arguments
        //sumBtwn(1, 2, 4);

        //mismatch of arg data types and defined param types
        //sumBtwn(3, "fadsf");

        //valid method call but 10 will be treated as the small number and the loop won't run in the method
        //so the sum will produce as 0
        System.out.println(  sumBtwn(10, 0) );

    }

    //for now, all method definitions will start with public static
    //-the return type of this method is int
    //-that means by the time the method finishes running, it will
    //produce an int value for use by where this method gets called (used)
    //-void means that a method doesn't have a return value (like main)
    //sumBtwn is the method name - use this name to call the function
    //small and big are parameters - need to define the type (like variables)
    //-parameters are used by the method as input variables
    public static int sumBtwn(int small, int big) {
        //use the parameters as if they're variables that have values
        //-the values for the params come from when you call the method
        int sum = 0;
        for (int i = small; i <= big; i++ ) {
            sum += i;
        }

        //return instead of print so that this value can be used where the method
        //gets called
        return sum;

        //since we defined the method to return an int, without the return line
        //there will be red bc java is expecting you to return an int value in the
        //method
    }
}
