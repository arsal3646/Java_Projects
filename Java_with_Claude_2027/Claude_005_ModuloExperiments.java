package Java_with_Claude_2027;

public class Claude_005_ModuloExperiments {
    

    // the below are just for testing the behavior of the modulo operator with negative numbers
        System.out.println("The below are just for testing\n"+(-48 % 18));
        System.out.println(18 % -12);
        // 2. A hidden trap (optional, just for fun). 
        // int can hold −2,147,483,648, but its positive twin doesn't fit. 
        // So Math.abs(-2147483648) stays negative. 
        // Try it once out of curiosity; nobody enters that number in real life. 
        System.out.println(Math.abs(-2147483648));
}
