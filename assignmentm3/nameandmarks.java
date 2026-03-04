package assignmentm3;
class Student{
    String name;
    int marks;
    Student(String n,int m){
        name= n;
        marks=m;
        }
        void display(){
        System.out.println("Name:"+name+",Marks:"+marks);
        }
    }
    public class nameandmarks {
    public static void main(String[] args) {
        Student s1 = new Student("keerthana",80);
        s1.display();
    }
}

