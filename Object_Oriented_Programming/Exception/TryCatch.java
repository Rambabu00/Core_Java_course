package Object_Oriented_Programming.Exception;

public class TryCatch {

    private int i = 0;
     @SuppressWarnings(value = "unused")
    private int j = 0;

    public void show() {
        try {
            j = 15 / i;
        } catch (Exception e) {
            System.out.println("something went wrong...! " + e);
        }
    }
}