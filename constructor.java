//public //Java Program to demonstrate the use of static variable    
class Student{    
   int rollno;//instance variable    
   String name;    
   static String college = "ITS";//static variable    
   //constructor    
   Student(int r, String n , String c){    
   rollno = r;    
   name = n;    
   college = c;
   }    
   //method to display the values    
   void display (){System.out.println(rollno+" "+name+" "+college);}    
}    
//Main class to show the values of objects    
public class constructor{    
 public static void main(String args[]){    
 Student s1 = new Student(111,"Karan","gggg");    
 Student s2 = new Student(222,"Aryan","uuh");    
 //we can change the college of all objects by the single line of code    
 //Student.college="BBDIT";    
 s1.display();    
 s2.display();    
 System.out.println(college);
 }    

    
}
