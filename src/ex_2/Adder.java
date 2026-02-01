package ex_2;

public class Adder {
    private int a;
    private int b;
    public Adder(int a, int b){
        this.a = a;
        this.b = b;      
    }
    public void set_values(int a, int b){
        this.a = a;
        this.b = b;
    }

    public int get_sum(){
        return a+b;
    }

}