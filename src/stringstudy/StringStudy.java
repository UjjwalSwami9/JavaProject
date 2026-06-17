package stringstudy;

import java.util.Locale;

public class StringStudy {
    static void main(String[] args) {
        String a="velocity";    //          v=0,e=1.....
        String c="velocity";
        String b=new String("Velocity");




        System.out.println(a.length());

        System.out.println(a==b);//memory location of that object
        String s4=null;
        System.out.println(s4.length());
        System.out.println(a.equals(b));

        System.out.println(a.equalsIgnoreCase(b));





    }
}
