package Object_Oriented_Programming.ThisAndSuperMethods;

public class B extends A {
    public B() {
        super(5); // this calls parent parameter constructor;

        System.out.println("default B construcotr..");
    }

    public B(int n) {
        this(); // this calls current class constructor with no parameters

        System.out.println("parameter B construcotr..");
    }
}
