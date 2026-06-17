package controllstatements;

public class SwitchCase_Statements {
    static void main(String[] args) {
       char grade='z';
        switch (grade)
        {
            case 'a':
                System.out.println("excellent");
                break;
            case 'b':
                System.out.println("good");
                break;
            case 'c':
                System.out.println("average");
                break;
            case 'd':
                System.out.println("bad");
                break;
            default:
                System.out.println("Enter valid grade");
                break;
        }
    }
}
