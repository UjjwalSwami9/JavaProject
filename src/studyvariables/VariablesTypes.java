package studyvariables;

public class VariablesTypes {
    static int b=20;              //static variable
    int c=30;                     //instance variable
    static void main(String[] args) {
        int a=10;                 //Local variables
        VariablesTypes variablesTypes=new VariablesTypes();//objectb is created to call global variable
        System.out.println(a);
        System.out.println(VariablesTypes.b);//static variables called by classname.variablename
        System.out.println(variablesTypes.c);//global variables called by objectname.variablename
    }
}
