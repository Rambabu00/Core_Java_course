package Object_Oriented_Programming.StaticKeyword;

public class StaticBlock {
    static {
        StaticVariable.Name = "LAPTOP";
        System.out.println("In static Block....");
    }

    public void show(StaticVariable obj) {
        System.out.println("brand: " + obj.brand + " " + "cost: " + obj.cost + " " + "Name: " + StaticVariable.Name);
    }
}
