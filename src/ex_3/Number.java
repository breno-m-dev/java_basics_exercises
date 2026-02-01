package ex_3;

public class Number {
    private int num;
    public Number(int num){
        this.num = num;
    } 
    public static String even_or_odd(int num){
        if (num % 2 == 0){
            return "Even";
        }else{
            return "Odd";
        }

    }
    public  String even_or_odd(){
    if (this.num % 2 == 0){
        return "Even";
    }else{
        return "Odd";
    }

    } 
}