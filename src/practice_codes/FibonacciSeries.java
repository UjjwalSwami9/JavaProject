package practice_codes;

public class FibonacciSeries {
    static void main(String[] args) {
       int a=0;
       int b=1;
       for(int i=0; i < 10; i++){
           System.out.println(a + " ");
           int next = a + b;          // Add them
           a = b;                     // Shift: old b becomes new a
           b = next;                  // Shift: next becomes new b
       }
       }
    }
}
