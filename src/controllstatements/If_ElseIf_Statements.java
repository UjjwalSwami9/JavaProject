package controllstatements;

public class If_ElseIf_Statements {

    static void main(String[] args) {
        String signal = "yellow";
        if (signal == "red") {
            System.out.println("please stop");
        } else if (signal == "yellow") {
            System.out.println("wait");
        } else if (signal == "green") {
            System.out.println("you can go");
        }
    }
}
