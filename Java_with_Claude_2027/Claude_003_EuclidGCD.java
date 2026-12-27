// This is a basic version of Euclid's GCD algorithm in Java.
// It gives the wrong answer for negative integers.
// It is kept to show the first, unpolished version; the next version improves it.

package Java_with_Claude_2027;      // in layman terms, this is like a folder where this class belongs

import java.util.*;
class Claude_003_EuclidGCD {
    public static void main(String[] args) {
// finding GCD of two positive integers using euclidean algorith for finding GCD
      Scanner scanner = new Scanner(System.in);
       
        int quotient, remainder;
        
        System.out.println("Please enter first positive integer: ");
         int a = scanner.nextInt();

        System.out.println("Please enter second positive integer: ");
        int b = scanner.nextInt();
        
        while(b>0){
        quotient = a/b; // quotient is int so it will ignore decimal parts. QUestion for claude? will this round up or down? i think i remember it will round down (i.e. floor) and if yes then is correct. In reality we dont need the quotient here but I want to just practice it
         remainder = a % b; // i am stuck big time
         a = b;
            b = remainder;    
        }
        
        System.out.println("The GCD is: "+a);
        scanner.close();
           
    }
}