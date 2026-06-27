class Calculator{
    void calculate(int x){
        System.out.println("Area of Square :"+(x*x));
    }
    void calculate(int x , int y ){
        System.out.println("Area of rectangle :"+ (x*y));
    }
}


public class overload1 {
    public static void main(String[] args) {
        Calculator cal = new Calculator();
        cal.calculate(3);
        cal.calculate(3, 6);
        
    }
}
