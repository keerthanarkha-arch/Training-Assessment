package assignmentm3;
class Calculator{
    void add(int a,int b){
        System.out.println("Sum:"+(a+b));
    }
    void Subract(int a,int b){
        System.out.println("Diff:"+(a-b));
    }
}
public class addandsub {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.add(4,2);
        calc.Subract(10,6);
    }
}


