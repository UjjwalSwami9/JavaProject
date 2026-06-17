package methods;

public class StudentsForm {
    static void main(String[] args) {
        StudentsForm studentsForm=new StudentsForm();

        studentsForm.studentsinfo("ujj",58,55.69f,true,'p');

    }
    public  void studentsinfo(String name, int rollno, float marks, boolean result, char attendance){
        System.out.println("my name is "+name);
        System.out.println("my roll number is "+rollno);
        System.out.println("my marks is "+marks);
        System.out.println("my result is "+result);
        System.out.println("my attendance is "+attendance);
    }
}
