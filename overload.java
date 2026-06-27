

class Calculator{

    void add(int a,int b){

        System.out.println(a+b);

    }

    void add(int a,int b,int c){

        System.out.println(a+b+c);

    }

}
public class overload {
    public static void main(String[] args) {

    Calculator cal = new Calculator();
    cal.add(6,7);
    cal.add(6,7 , 4);
}
}
