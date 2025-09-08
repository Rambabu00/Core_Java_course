package Object_Oriented_Programming.Interfaces;
// functional interface means only one abstract method , if u mention more  than it is not fucntional interface
@FunctionalInterface
public interface FunctionalInterface1 {
void show();
// void show1() if u write one more abstract method declaration it will give error
// this is error Invalid '@FunctionalInterface' annotation; FunctionalInterface1 is not a functional interfaceJava(553648792)
    
}