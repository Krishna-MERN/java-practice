class student{
int id;
String name;
int rollno;

student(int id, String name , int rollno ){
  
    this.id=id;
    this.name=name;
    this.rollno=rollno;

}
void display(){
    System.out.println(id + " " + name +" "+ rollno) ;
}
}


public class construct1 {
    public static void main(String[] args) {
        student s1 = new student(122,"Ram", 12);
        student s2 = new student(123,"Ramesh", 13);
        student s3 = new student(124,"Mohan", 14);
        s1.display();
        s2.display();
        s3.display();
        
    }
}
