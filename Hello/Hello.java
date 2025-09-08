package Hello;

class Hello {
    /// main method theory
    // why we write main only due to jvm looking for main method first then it
    /// executes code
    /*
     * public static void Hello(String[] args) {
     * System.out.println("Hello welcome");
     * }
     */
    // can't find main(String[]) method in class: Hello.Hello this is the error u
    // got if u write sometthing instead of main

    /// public keyword theory
    /*
     * static void main(String[] args) {
     * System.out.println("Hello welcome");
     * }
     */
    // can't find main(String[]) method in class: Hello.Hello same error u will get
    // due to main method wants public to use its private jvm can not find so here
    // the same thing happen
    /// static keyword theory
    /*
     * public void main(String[] args) {
     * System.out.println("Hello welcome");
     * }
     */
    // 'main' method is not declared 'public static' this error u will get due to
    // every class need obj to use but in main method we are not creating obj to
    // Hello class so instead of creating of obj to Hello class we use static
    // keyword to avoid creating obj
    /// void keyword
    /*
     * public static main(String[] args) {
     * System.out.println("Hello welcome");
     * }
     */

    // invalid method declaration; return type required public static main(String[]
    // args)

    public static void main(String[] args) {
        System.out.println("Hello welcome");
    }
}
