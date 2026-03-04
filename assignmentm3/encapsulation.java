package assignmentm3;
class Person {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String n) {
        this.name = n;
    }
}
public class encapsulation {
    public static void main(String[] args) {
        Person p = new Person();
        p.setName("Keerthana");
        System.out.println("Encapsulated Name: " + p.getName());
    }
}

