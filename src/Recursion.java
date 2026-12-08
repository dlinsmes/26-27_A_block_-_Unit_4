public class Recursion {

    public static void main(String [] args) {
        System.out.println("2^3 is " + exponent(2, 3));
        System.out.println("2^0 is " + exponent(2, 0));
        System.out.println("2^10 is " + exponent(2, 10));

        //since hi() keeps calling itself, this is like an infinite
        //loop but eventually the program crashes bc the computer
        //runs out of resources
        //hi();

        System.out.println("recursive 2^3 is " + expRecursive(2, 3));
        System.out.println("recursive 2^0 is " + expRecursive(2, 0));
        System.out.println("recursive 2^1 is " + expRecursive(2, 1));
        System.out.println("recursive 2^10 is " + expRecursive(2, 10));

        System.out.println("count down");
        countDown(10);

        System.out.println("count up");
        countUp(20);

        System.out.println("fib recursive");
        for (int i = 1; i <= 50; i++) {
            System.out.print(fibR(i) + " ");
        }

        //if you call fibR(50), this needs to add up fibR(49) and fibR(48)
        //-for every recursive call to fibR() you need two additional, possibly recursive calls
        //-recursion can cause the time to run to grow exponentially based on how many more calls
        //need to be made

        System.out.println();
        System.out.println("fib loop");
        for (int i = 1; i <= 50; i++) {
            System.out.print(fibL(i) + " ");
        }
    }

    public static void hi() {
        System.out.println("hi");
        hi();
    }

    //recursive methods are methods that call themselves
    //IMPORTANT - recursive methods should have a way to stop
    //calling themselves, otherwise they can run infinitely
    //like loops

    public static int exponent(int base, int pow) {

        int p = 1;
        for (int i = 0; i < pow; i++) {
            p = p * base;
        }
        return p;
    }

    //2 ^ 5
    // = 2 * 2 * 2 * 2 * 2
    // = 2 * 2^4
    // 2^4 = 2 * 2^3
    // ...
    // 2^1 = 2 * 2^0
    // 2^0 = 1
    // 2^n = 2 * 2^(n-1)
    //to write a recursive method that eventually stops
    //call itself, you need to determine what the base case is
    //-the base case is the simplest form of the problem
    //where you can easily determine the answer
    public static int expRecursive(int base, int pow) {
        //base case is pow = 0, bc any base raised to 0 is 1
        if (pow == 0) {
            return 1;
        }
        //recursive case is when pow is any positive number
        //greater than 0
        else {
            return base * expRecursive(base, pow - 1);
        }
    }

    //ex call: expRecursive(2, 0) --> 1
    //expRecusive(2, 1) --> 2 * expRecusive(2, 0)


    //count down from n to 1: pass in 5, print 5 4 3 2 1
    public static void countDown(int n) {
        //base case is n = 1 bc regardless of the positive value passed,
        //eventually 1 always needs to be printed
        if (n == 1) {
            System.out.println(1);
        }
        else {
            System.out.println(n);
            //the recursive call should use an argument that slowly works toward
            //the base case
            countDown(n-1);
        }

    }

    public static void countUp(int n) {
        if (n == 1)
            System.out.println(1);
        else {
            //changed the order of these two lines from countDown()
            countUp(n-1);

            //if you pass in 10 for n, 10 does not print until after countUp(9) finishes
            //1 is the first number printed bc all other higher numbers are waiting on the
            //recursive method call to finish before that number can print
            System.out.println(n);
        }
    }
    //if you call countDown(3), the recursive case calls countDown(2) and that needs
    //to run BEFORE 3 will print
    //when you call countDown(2), the recursive case calls countDown(1) and that needs
    //to run BEFORE 2 will print
    //when you call countDown(1), 1 gets printed as the first output (base case)
    //THEN 2 can print (which finishes the call to countDown(2)) THEN 3 can print

    //recursive methods can always be written with a loop instead
    //-on tests, you won't be forced to write recursive methods for FRQs but
    //you do need to know how to interpret provided code

    //-there are occasional problems where recursive methods are easier to
    //write/understand than the loop equivalent
    //fibonacci sequence:
    // 1 1 2 3 5 8 13 21
    //the first two terms are 1, then every following term is the sum
    //of the previous two terms
    //f(1) = 1
    //f(2) = 1
    //f(n) = f(n-2) + f(n-1)
    public static int fibR(int n) {
        //base case: n is 1 or 2
        if (n == 1 || n == 2)
            return 1;
        //recursive case: n is anything higher than 1 or 2
        else
            return fibR(n-2) + fibR(n-1);
    }

    //try to write an equivalent method using loops instead of recursion
    //-example where the loop version takes more thought to formulate as an algorithm
    public static int fibL(int n) {
        int prev2 = 0;
        int prev1 = 0;
        int current = 1;
        for (int i = 2; i <= n; i++) {
            prev2 = prev1;
            prev1 = current;
            current = prev2 + prev1;
        }
        return current;
    }
}
