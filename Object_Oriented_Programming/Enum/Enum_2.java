package Object_Oriented_Programming.Enum;
// here methods shoud be a private methods and constructors also private
public enum Enum_2 {
    
  Apple(20000), Samsung(30000), Realme(10000), Redmi;
   
    private int price;
      private Enum_2 (){
        price=5000;
      }
      private Enum_2(int price){
        this.price=price;
      }
      public int getPrice() {
        return price;
    }
      public void setPrice(int price) {
        this.price = price;
    }
     
}
