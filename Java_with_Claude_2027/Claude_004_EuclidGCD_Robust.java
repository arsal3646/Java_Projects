// This is an improved and more robust version of Euclid's GCD algorithm in Java.
// Previous version gives the wrong answer for negative integers.
// It handles negative integers correctly.

// It also works for zero as input, returning the absolute value of the non-zero number as the GCD.
// In mathematics, the GCD of 'n' and 0 is defined as the absolute value of 'n'.

package Java_with_Claude_2027;      // in layman terms, this is like a folder where this class belongs

import java.util.*;
class Claude_004_EuclidGCD_Robust {
    public static void main(String[] args) {
// finding GCD of two positive integers using euclidean algorith for finding GCD
      Scanner scanner = new Scanner(System.in);
       
        int quotient, remainder;
        
        System.out.println("Please enter first integer: ");
         int a = Math.abs(scanner.nextInt());

        System.out.println("Please enter second integer: ");
        int b = Math.abs(scanner.nextInt());
        
        // while(b>0){.   // this was our original condition. We want to try another one for now
          if (a==0 && b==0) {
                System.out.println("GCD is undefined for both numbers being zero.");
                scanner.close();
            }
          else {
            while(b!=0){   // make condition as long as b is not zero
        
          
        
         quotient = a/b; // quotient is int so it will ignore decimal parts. QUestion for claude? will this round up or down? i think i remember it will round down (i.e. floor) and if yes then is correct. In reality we dont need the quotient here but I want to just practice it
         remainder = a % b;
         a = b;
            b = remainder;    
        }
        System.out.println("The GCD is: "+a);
        scanner.close();
        }
        

        // the below are just for testing the behavior of the modulo operator with negative numbers
        System.out.println("The below are just for testing\n"+(-48 % 18));
        System.out.println(18 % -12);
        // 2. A hidden trap (optional, just for fun). 
        // int can hold −2,147,483,648, but its positive twin doesn't fit. 
        // So Math.abs(-2147483648) stays negative. 
        // Try it once out of curiosity; nobody enters that number in real life. 
        System.out.println(Math.abs(-2147483648));
    }
}