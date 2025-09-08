package Object_Oriented_Programming;

import Object_Oriented_Programming.Abstract.Abstract;
import Object_Oriented_Programming.Abstract.Abstract1;
import Object_Oriented_Programming.AnonymousObject.AnonymousObject;
import Object_Oriented_Programming.CollectionApi.CollectionApi;
import Object_Oriented_Programming.Constructor.Constructor;
import Object_Oriented_Programming.Encapsulation.Encapsulation;
import Object_Oriented_Programming.Encapsulation.EncapsulationWthThisKeyword;
import Object_Oriented_Programming.Enum.Enum_1;
import Object_Oriented_Programming.Enum.Enum_2;
import Object_Oriented_Programming.Exception.ThrowKeyword;
import Object_Oriented_Programming.Exception.ThrowsKeyword;
import Object_Oriented_Programming.Exception.TryCatch;
import Object_Oriented_Programming.Exception.TryWithMultipuleCatch;
import Object_Oriented_Programming.FinalKeyword.FinalKeyword;
import Object_Oriented_Programming.Inheritance.AdvanceCalculator;
import Object_Oriented_Programming.Inheritance.VeryAdvanceCalc;
import Object_Oriented_Programming.InnerClass.InnerClassWithStaticKeyword;
import Object_Oriented_Programming.InnerClass.InnerClassWithoutStaticKeyword;
import Object_Oriented_Programming.Input.Input;
import Object_Oriented_Programming.Interfaces.FunctionalInterface1;
import Object_Oriented_Programming.Interfaces.Implementation;
import Object_Oriented_Programming.Interfaces.InnerInterfaceWithClass;
import Object_Oriented_Programming.Interfaces.LamdaExpression;
import Object_Oriented_Programming.MethodOverLoading.Methodoverloding;
import Object_Oriented_Programming.MethodOverRiding.Child;
import Object_Oriented_Programming.MethodOverRiding.Parent;
import Object_Oriented_Programming.Polymorphisam.ComplieTime;
import Object_Oriented_Programming.Polymorphisam.RunTimeOrDynamicPolymorphisam.Class1;
import Object_Oriented_Programming.Polymorphisam.RunTimeOrDynamicPolymorphisam.Class2;
import Object_Oriented_Programming.Polymorphisam.RunTimeOrDynamicPolymorphisam.Class3;
import Object_Oriented_Programming.RecordClass.RecordClass;
import Object_Oriented_Programming.StaticKeyword.StaticBlock;
import Object_Oriented_Programming.StaticKeyword.StaticMethod;
import Object_Oriented_Programming.StaticKeyword.StaticVariable;
import Object_Oriented_Programming.StreamApi.StreamApi;
import Object_Oriented_Programming.ThisAndSuperMethods.B;
import Object_Oriented_Programming.Thread.AnotherExampleOfSynchronized;
import Object_Oriented_Programming.Thread.Synchronized;
import Object_Oriented_Programming.Thread.ThreadExample;
import Object_Oriented_Programming.UpCastingAndDownCasting.DownCasting;
import Object_Oriented_Programming.UpCastingAndDownCasting.UpCasting;

class Demo {
  int a = 10;

  public void add() {
    System.out.println(a);
  }

  public int add1(int a, int b) {
    return a + b;
  }
}

public class ClassDemo {

  public static void main(String[] args) {
    int num1 = 10;
    int num2 = 20;
    double num3 = 20.4;
    // creating obj to Demo Class
    Demo obj = new Demo();
    Methodoverloding obj1 = new Methodoverloding();
    obj.add();
    System.out.println(obj.add1(num1, num2));
    System.out.println("method overloading method " + obj1.add(num1, num2));
    System.out.println("method overloading method " + (obj1.add(num3, num1)));
    // static variables example

    StaticVariable Staticobj = new StaticVariable();
    StaticVariable.Name = "phone";
    Staticobj.cost = 20000;
    Staticobj.brand = "apple";
    StaticVariable Staticobj1 = new StaticVariable();

    StaticVariable.Name = "mobile";
    Staticobj1.cost = 20500;
    Staticobj1.brand = "samsung";

    Staticobj.show();
    Staticobj1.show();
    // static method example

    StaticMethod.show(Staticobj);
    // changing the value of static variable in static method which change in every
    // object.
    Staticobj.show();
    Staticobj1.show();

    // static Block example

    StaticBlock staticBlock = new StaticBlock();
    staticBlock.show(Staticobj1);
    // Encapsulation example 1
    System.out.println("encapsulation example without this keyword");
    Encapsulation encapsulation = new Encapsulation();
    encapsulation.show();
    encapsulation.setAge(num1);
    encapsulation.setName("Rambabu");
    encapsulation.show();
    // Encapsulation example 2
    System.out.println("encapsulation example with this keyword");
    EncapsulationWthThisKeyword encapsulationWthThisKeyword = new EncapsulationWthThisKeyword();
    encapsulationWthThisKeyword.show();
    encapsulationWthThisKeyword.setAge(num2);
    encapsulationWthThisKeyword.setName("Ram");
    encapsulationWthThisKeyword.show();

    // Constructor example

    /// default Constructor

    Constructor constructor = new Constructor();
    constructor.show();
    //// parameter Constructor

    Constructor constructor2 = new Constructor(num2, "ramesh");
    constructor2.show();
    /// here default and parameter constructor also example of method overloading

    // Anonymous object creation

    // AnonymousObject anonymousObject =new AnonymousObject() this is object
    // creation with name anonymousObject
    // but anonymous means no name so we need to create object that without name i.e
    // new AnonymousObject();

    new AnonymousObject(); // this is Anonymousobject creation of any class
    new AnonymousObject().show(); // we can call methods using anonymousobjects

    // inheritance
    /// single-level inheritance
    AdvanceCalculator advanceCalculator = new AdvanceCalculator();
    System.out.println("adding two numbers is:- " + advanceCalculator.add(num1, num2));
    System.out.println("dividing two numbers is:- " + advanceCalculator.div(num1, num2));

    /// multi-level inheritance
    VeryAdvanceCalc veryAdvanceCalc = new VeryAdvanceCalc();
    System.out.println("subtraction of two numbers is:- " + veryAdvanceCalc.sub(num1, num2));
    System.out.println("multiplication of two numbers is:- " + veryAdvanceCalc.multi(num1, num2));
    System.out.println("modulation of two numbers is:- " + veryAdvanceCalc.reminder(num1, num2));

    // this() and super() methods

    new B(7); // creating anonymous object for B class and calling parameter constructor of B
              // class

    // method overriding

    Parent parent = new Child(); // here parent object is created by Parent class reference but child class object
    parent.show(); // but it runs show method in child class 

    // Polymorphisam
    // 1. ComplieTime polymorphisam example is method overloading

    ComplieTime complieTime = new ComplieTime();
    // this is decide at complie time based on parameters u passed
    complieTime.add(num3, num2);
    complieTime.add(num1, num2);
    complieTime.add(num1, num2, num1);

    // 2. RunTime or Dynamic Dispatch polymorphisam

    Class1 class1 = new Class1();

    // here 'a' is object of 'A' class with reference 'A' class;
    class1.show();
    class1 = new Class2(); // we can create object of Class2 and store in a Class1 reference which is
                           // possible only if Class2 is a subclass of Class1
    class1.show();
    class1 = new Class3();
    class1.show();
    // see above class1 is Class1 reference but it works diferently on run time this
    // is called dynamic dispatch polymorphisam

    // Final keyword

    FinalKeyword finalKeyword = new FinalKeyword();
    finalKeyword.show();

    // if u trying to change final variable value it can't be possible
    // lets try

    // finalKeyword.Name="RAM"; this code gives error like The final field
    // FinalKeyword.Name cannot be assigned

    // Upcasting and downcasting

    // 1.upcasting

    UpCasting upCasting = new DownCasting();
    // by default it will be upcasting i.e
    // UpCasting upCasting =(UpCasting) new DownCasting();

    // upCasting.show2(); // this code gives error due to upcasting class don't have
    // show2 method.

    upCasting.show1();
    // 2. Downcasting

    DownCasting downCasting = (DownCasting) upCasting;

    downCasting.show2();

    // Innerclass

    /// 1. innerclass without static keyword
    InnerClassWithoutStaticKeyword innerClassWithoutStaticKeyword = new InnerClassWithoutStaticKeyword();
    innerClassWithoutStaticKeyword.show(); // this is outerclass show method

    // now i want inner class show method

    // Inner inner = new Inner() if u writing like this u will get error
    // the only way is creating object of Inner class u need to create object of
    // InnerClassWithoutStaticKeyword class

    InnerClassWithoutStaticKeyword.Inner inner = innerClassWithoutStaticKeyword.new Inner(); // this is inner class
                                                                                             // object

    inner.show();

    // 2.innerclass with static keyword

    InnerClassWithStaticKeyword.Inner inner2 = new InnerClassWithStaticKeyword.Inner(); // this is inner class object
                                                                                        // using Static keyword
    inner2.show();
    // 3. anonymous Inner class creation

    InnerClassWithStaticKeyword innerClassWithStaticKeyword = new InnerClassWithStaticKeyword() {

      public void show() {
        System.out.println("one more inner class");
      }

      @SuppressWarnings(value = { "unused" })
      public void show1() {
        System.out.println("this is one more anonymous inner class");
      }
    };
    // here innerClassWithStaticKeyword object is created for anonymous inner class
    // or anonymous subclass of InnerClassWithStaticKeyword class but object
    // reference is InnerClassWithStaticKeyword class.
    innerClassWithStaticKeyword.show(); // which is override show method from InnerClassWithStaticKeyword class show
                                        // method i.e it gives anonymous inner class show method as output
    // innerClassWithStaticKeyword.show1(); this will give an error due to show1
    // method is not in InnerClassWithStaticKeyword class

    // Abstraction
    /// hiding implementation and shows neccessary things is called abstraction

    Abstract1 abstract1 = new Abstract1();

    abstract1.show();
    abstract1.show2();
    /// abstract anonymous inner class

    Abstract abstract2 = new Abstract() {
      public void show() {
        System.out.println("this is abstract anonymous inner class, show() method implementation");
      }

      public void show2() {
        System.out.println("this is abstract anonymous inner class, show2() method implementation");
      }
    };

    abstract2.show();
    abstract2.show2();

    // Interface

    Implementation implementation = new Implementation();
    implementation.show();
    implementation.show1();
    implementation.show2();

    // Anonymous inner class for Interfaces

    InnerInterfaceWithClass innerInterfaceWithClass = new InnerInterfaceWithClass() {
      public void show() {
        System.out.println("this is show method implementation...");
      }

      public void show1() {
        System.out.println("this is show1 method implementation...");
      }

      public void show2() {
        System.out.println("this is show2 method implementation...");
      }
    };

    System.out.println("this is anonymous class for interface of InnerInterfaceWithClass");
    innerInterfaceWithClass.show();
    innerInterfaceWithClass.show1();
    innerInterfaceWithClass.show2();

    // lamda expression only for functional interfaces

    FunctionalInterface1 functionalInterface1 = () -> System.out
        .println("this is show method implementation using lamda expression...");

    functionalInterface1.show();
    /// lamda expression with return type example

    LamdaExpression lamdaExpression = (i) -> i; // automaticaly reutrn word is there also for more parameters same code
    System.out.println("this is lamda expression with return....");
    System.out.println(lamdaExpression.add(num2));

    // Enum concepts
    Enum_1 enum_1[] = Enum_1.values();
    for (Enum_1 s : enum_1) {
      System.out.println(s + "   ordinals:- " + s.ordinal());
    }

    // Enum with constructor

    Enum_2 enum_2[] = Enum_2.values();

    enum_2[0].setPrice(40000);
    System.out.println(enum_2[0] + ": price-> " + enum_2[0].getPrice());
    for (Enum_2 enum_22 : enum_2) {
      System.out.println(enum_22 + ": price-> " + enum_22.getPrice());
    }

    // Exception examples

    /// try-catch example
       
    TryCatch tryCatch = new TryCatch();
    tryCatch.show();

    // try with multiple catches 

    TryWithMultipuleCatch tryWithMultipuleCatch = new TryWithMultipuleCatch();

    tryWithMultipuleCatch.show(); 

    // throw keyword

    ThrowKeyword throwKeyword = new ThrowKeyword();
    throwKeyword.show();


    // throws keyword

    ThrowsKeyword throwsKeyword = new ThrowsKeyword();

    throwsKeyword.show();

    // Record class

    RecordClass recordClass = new RecordClass(1, "rambabu");
    System.out.println(recordClass);

    // input taken from user so input types

    /// first way of taking input 
    
    Input input = new Input();
     try {
      input.show(); 
     } catch (Exception e) {
    System.out.println("something is went wrong...! "+ e);
     }



     // Thread concept


     ThreadExample threadExample = new ThreadExample();
    
     threadExample.show();

       // Synchronized and join() method in thread 

     /// synchronized keyword used for methods runs one after another means if one thread runs synchronized method another need to wait to run that method
     /// join() method in thread used for wait until all the threads excutes if ur not mentioned join() method after start() may be it will print any statement after start() method without completing the the thread excution
     Synchronized synchronized1 = new Synchronized();

     synchronized1.show();

 // one more example of synchronized and used wait and notify instead of join() method

 AnotherExampleOfSynchronized anotherExampleOfSynchronized = new AnotherExampleOfSynchronized();
 anotherExampleOfSynchronized.show();

 //Collection Api 

 /// ArrayList


 CollectionApi collectionApi = new CollectionApi();
 collectionApi.arrayList();

 // Set

 collectionApi.set();

 // Map

 collectionApi.mapMethod();

   // Stream Api

  /// filter
 new StreamApi().show();
    
  }


 
    
}
