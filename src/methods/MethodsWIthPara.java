package methods;

public class MethodsWIthPara {
    static void main(String[] args) {
        sum(10,20);
        MethodsWIthPara methodsWIthPara=new MethodsWIthPara();
        methodsWIthPara.sub(9,49);
    }
    public static void sum(int a,int b){
        int addition=a+b;
        System.out.println("sumation  is"+addition);
    }
    public void sub(int a,int b){
        int subtraction=b-a;
        System.out.println("subtraction is"+subtraction);
    }
}
