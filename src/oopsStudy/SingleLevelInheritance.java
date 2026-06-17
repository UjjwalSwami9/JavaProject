package oopsStudy;

public class SingleLevelInheritance {
    static void main(String[] args) {
        Mother mother=new Mother();
        mother.nature();
        Mother.height();
        System.out.println("++++++++++++++++++++++++++++++++");
        Son son=new Son();
        son.weight();
        Son.hobbies();
        System.out.println("++++++++++++++++++++++++++++++++");
        son.weight();
        son.nature();//calling super class method using sub class object
        Son.hobbies();
        Son.height();//calling super class method using sub class reference
        System.out.println(son.bloodGroup);
        System.out.println(son.colour);

    }
}
