package Object_Oriented_Programming.Encapsulation;

// Encapsulation is nothing but binding data or variables with methods 
// here data or variables can't be accessble outside of the class  directly u can access data using methods
// this example without this keyword
public class Encapsulation {
    private int age;
    private String name;

    public void setAge(int a) {
        age = a;
    }

    public int getAge() {
        return age;
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void show() {
        System.out.println("name:- " + name + " age:- " + age);
    }
}
