// Conditions
public class IfElseDemo {
    public static void main(String[] args) {


        boolean isNov30Payday = true;
        boolean isOneDayMillionaire = true;

        // Ternary operator format: (condtion) ? value if true : value if false

        String message = (isNov30Payday)
                ? "\nYes, This November is our payday"
                : "\nNo, It could be earlier or on December 3";


        //If-else condition

        if(!isOneDayMillionaire){
            System.out.println("Always save 10-20% of your monthly slaary as emergency fund");
        } else {
            System.out.println("You need to be mindful of your spending");
        }

        String myMessage = new String("Welcome to ASE Amplifai Java BED Training");
        System.out.println(myMessage);

        //use of introspection
        if(args instanceof String[]){
            System.out.println("\nargs is of type String[]");
        }else {
            System.out.println("\nargs is NOT of type String[]");
        }

        if(args instanceof Object){
            System.out.println("\nargs is of type Object");
        } else {
            System.out.println("\nargs is NOT of type Object");
        }

        boolean condition1 = true;
        boolean condition2 = false;
        boolean condition3 = true;

        //use of & (without lazy evaluation)
        if (condition2 & condition1 & condition3) {
            System.out.println("T1 condition2 & condition1 & condition3: " + (condition2 & condition1 & condition3));
        } else {
            System.out.println("F1 condition2 & condition1 & condition3: " + (condition2 & condition1 & condition3));
        }

        //use of && (lazy evaluation)
        if (condition2 && condition1 && condition3) {
            System.out.println("T2 condition2 && condition1 && condition3: " + (condition2 && condition1 && condition3));
        } else {
            System.out.println("F2 condition2 && condition1 && condition3: " + (condition2 && condition1 && condition3));
        }

        //use of | (without lazy evaluation)
        if (condition1 | condition2 | condition3) {
            System.out.println("T1 condition1 | condition2 | condition3: " + (condition1 | condition2 | condition3));
        } else {
            System.out.println("F1 condition1 1 condition2 1 condition3: " + (condition1 | condition2 | condition3));
        }

        //use of || (with lazy evaluation)
        if (condition1 || condition2 || condition3) {
            System.out.println("T2 condition1 || condition2 || condition3: " + (condition1 || condition2 || condition3));
        } else {
            System.out.println("F2 condition1 || condition2 || condition3: " + (condition1 || condition2 || condition3));
        }

        //use of shorthand notation
        int numberVal = 5;
        numberVal += 10; // numberVal = numberVal + 10
        System.out.println("numberVal: " + numberVal);

        String valueMessage = "The resulting value is ";
        valueMessage += numberVal;
        System.out.println(valueMessage);

        System.out.println("8 | 2: " + (8 | 2)); // 10
        System.out.println("8 & 2: " + (8 & 2)); // 0
    }
}