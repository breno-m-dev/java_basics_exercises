// 2️⃣ Sum of Two Numbers
// Write a program that:
// reads two integer numbers
// prints the sum of them
// 💡 Use Scanner to read input.
package ex_2;

public class Main{
    public static void main(String[] args) {
        Adder addition = new Adder(3,5);
        System.err.println(addition.get_sum()); 
    } 

}