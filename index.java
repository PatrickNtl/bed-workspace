// Data Types
package com.accenture.day2;

public class DataTypes implements Greeter{

    /*
        Types of variable declarations
        1. local/automatic variable (owned by the function)
        2. Instance variable (owned by the object)
        3. class/static variable (owned by the class)
     */

    String instanceVar = "Parocha"; //instance variable
    static int staticVar = 420; // class/static variable

    public static void main(String[] args) {

        // Primitive data types
        // Integer type
        byte age = 127;
        short num1 = 32_767;
        int num2 = 7123125;
        long num3 = 2026052103223323232L;


        // Floating type
        float attendanceRate = 96.5F;
        double examScore = 82.75;

        // Non-numeric type
        boolean isRaining = true;
        char section = 'A';


        // Non-Primitive type
        String customerName = "Dale";
        String studentName = "Dale"; // Both points to the same "Dale" object or stores the reference to it.

        int[] quizScores = {80, 78, 85};
        Integer batchNumber = 4;

        System.out.println("Age: " + age);
        System.out.println("num1: " + num1);
        System.out.println("num2: " + num2);
        System.out.println("num3: " + num3);
        System.out.printf("Attendance rate: %.5f\n", attendanceRate);
        System.out.printf("examScore: %.6f\n", examScore);

        DataTypes dt = new DataTypes();
        dt.greet(studentName);

        DataTypes dt1 = new DataTypes();
        dt.instanceVar = "Carl";
        dt1.instanceVar ="Dale";

        dt.staticVar = 67;
        dt1.staticVar = 1234;

        System.out.println("Instance variable of object 'dt': " + dt.instanceVar);
        System.out.println("Instance variable of object 'dt1': " + dt1.instanceVar);
        System.out.println("Class variable or static variable: " + dt.staticVar + " : " + dt1.staticVar);


        //Typecasting
        float passingRate = (float) 60.67; //explicit/narrowing/downcasting
        double randomPercentage = 535_465.89 + passingRate; // implicit/widening/upcasting

        int grades = 95;

        if (grades >= 100) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED");
        }

    }

    public void greet(String name){
        int ranNum = 123123; // local variable
        System.out.println("Hello I am " + name);
    }
}

// Greeter
package com.accenture.day2;

public interface Greeter {
    public void greet(String name);
}
 

package com.accenture.day2;

