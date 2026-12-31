package Java_with_Claude_2027;
public class Claude_005_ModuloExperiments {
    public static void main(String[] args) {

    // the below are just for testing the behavior of the modulo operator with negative numbers
        System.out.println("The below are just for testing modulo with negative numbers. \n"
        +"\nThe modulo of -48 % 18 in JAVA is "+(-48 % 18)+" while the expected result in Mathematics is 6. "
        +"\nThey are NOT matching because Java Rounds towards ZERO while Math rounds down to floor value. "
        +"\nFor example, Java rounds -2.67 to -2 while Math would round it to -3.\n");
        
        System.out.println("\nTo get the expected result in Mathematics, we need to adjust for negative numbers.     \n"+
        "There are two ways to do this.\n"+
        "\n1. When the result is negative, add the divisor (e.g. 18) to it to get the positive equivalent.\n"+
        
        "\n2. Use Math.floorMod() method which correctly handles negative numbers in line with mathematical expectations.");
               
        System.out.println("Using the built-in Math.floorMod() method, the remainder in Java is "+Math.floorMod(-48, 18)+", which matches the expected result in Mathematics.");
        
        
        // 2. A hidden trap (optional, just for fun). 
        // int can hold −2,147,483,648, but its positive twin doesn't fit. 
        // So Math.abs(-2147483648) stays negative. 
        // Try it once out of curiosity; nobody enters that number in real life. 
        System.out.println("Let us another strange thingy: The absolute value of -2147483648 is: "+Math.abs(-2147483648)+". Strange !! right?? in Math the absolute value should be positive while in Java it stays negative due to integer overflow (i.e. binary wrap around).");
}
}
