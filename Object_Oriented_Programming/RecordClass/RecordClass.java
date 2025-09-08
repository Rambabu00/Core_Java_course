package Object_Oriented_Programming.RecordClass;
// record class can be used when u work on data only 
// u can create constructors but by default it will create based on ur argument , and u can create ur own constructors also but that is use case of record class
// by default arguments are private and fianl becuase record class use case is constant data carring, 
// u can create variables with private and fianl but that is not use case of record class
// record class can't be inherited, and be extends
// but record class can be use implement keyword to implements the interfaces
public record RecordClass(int id, String Name)  implements Cloneable {
   
}
