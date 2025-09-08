package Object_Oriented_Programming.WrapperClasses;
@Deprecated
public class WrapperClasses {
    int num = 20;
    Integer num1 = new Integer(8);  // this is called boxing boxing means store primitive data in Integer object
    Integer num2 = num;   // this is called auto-boxing means assign primitive value to integer object
    int num3 = num1.intValue(); // unboxing means getting value from object
    int num4 = num2;   // this is called auto-unboxing

    String str = "12";
    int num5 = Integer.parseInt(str);
    // these are all Integer, Character, Double, etc all the primitive data types having own classess those are called wrapper classes

}
