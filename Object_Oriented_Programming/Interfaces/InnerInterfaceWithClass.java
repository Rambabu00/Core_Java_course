package Object_Oriented_Programming.Interfaces;
// by default every mwethod is public, abstract in interface and variables are by default final and static


 


 interface InterfaceWithClass {
      void show();
      void show1();
}

 public interface InnerInterfaceWithClass extends InterfaceWithClass
  {
 
     void show2();
    
}
 