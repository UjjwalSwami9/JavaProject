package methods;

public class StaticMethods {

    static void main(String[] args) {
        a();
        StaticMethods staticMethods=new StaticMethods();
        staticMethods.b();
    }
    public static void a (){
        System.out.println(" A method");
    }
    public void b  (){
        System.out.println("B method");
    }
}
