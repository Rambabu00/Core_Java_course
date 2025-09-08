package Object_Oriented_Programming.SealedClass;
// sealed keyword use for give permission to subclasses means can't create many subclasses for sealed class beacuase sealed classes we need to give permission to some subclasses only
// that permited subclasses should be final class or sealed class or non-sealed 

final class A extends SealedClass{

}
non-sealed class B extends SealedClass{

}

final  class C extends B{
    // here B is non-sealed so thats why C class extends B class
}

// final  class D extends Thread implements Cloneable{
//  // we can write like tis also for like extends class and that class having funcational interface so we need to implement that interface method
//  }

// we can use sealed keyword for Interfaces but we can't use fianl keyword for Interface
public sealed class SealedClass permits A,B {
    
}
