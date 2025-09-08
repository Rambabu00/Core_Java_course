package Object_Oriented_Programming.Encapsulation;

// pervious example there is no this keyword
// here this keyword reffers to current object or calling object of methods
// here we can do this without using this keyword by passing object in methods
public class EncapsulationWthThisKeyword {

    private int age;
    private String name;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void show() {
        System.out.println("name:- " + name + " age:- " + age);
    }

}