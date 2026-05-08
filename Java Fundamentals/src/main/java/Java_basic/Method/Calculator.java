package Java_basic.Method;

// Method Overaloading
public class Calculator {
    // 2 integers
    int add(int a , int b){
        return a + b;
    }

    // 3 integers
    int add(int a, int b , int c){
        return a + b + c;
    }

    //double value
    double add(double a, double b){
        return a + b;
    }

    public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println(calc.add(10,20));
        System.out.println(calc.add(10,20,30));
        System.out.println(calc.add(5.5,2.5));
    }
}
