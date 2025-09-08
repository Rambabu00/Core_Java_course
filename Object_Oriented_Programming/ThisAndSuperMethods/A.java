package Object_Oriented_Programming.ThisAndSuperMethods;

// here A class extends object class by default
public class A extends Object { // this by default every first class can be exteds object class no problem if u
                                // are not mentioned extends Object its fine
    public A() {
        // this(); // if u mentioned this() method in the first class it will give error
        // due to recursive constructor calling because this() method call current class
        // constructor

        // by default there is a super method i.e super()
        super(); // this is default if u are not mentioned its fine
        // here super method is called parent class default constructor

        System.out.println("default A construcotr..");
    }

    public A(int n) {
           this(); // it calls current class constructor with no parameters
        System.out.println("parameter A construcotr.."); 
    }
}
