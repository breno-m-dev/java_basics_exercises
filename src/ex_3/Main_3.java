// 3️⃣ Even or Odd
// Write a program that:
// reads an integer number
// prints whether the number is even or odd
package ex_3;

public class Main_3{
    public static void main(String[] args) {
        System.err.println(Number.even_or_odd(3));
        System.err.println(Number.even_or_odd(4));
        
        Number n1 = new Number(5);
        Number n2 = new Number(6);
        System.out.println(n1.even_or_odd());
        System.out.println(n2.even_or_odd());
    }


}