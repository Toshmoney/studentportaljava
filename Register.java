import java.util.Scanner;

public class Register {
    Students[] students = new Students[10];

    public void register_student(){
        for(int i =0; i < students.length; i++){
            students[i] = new Students();
            students[i].setId(i);
        }

        System.out.println("done looping");
        for(Students std : students){
            System.out.println("student's id >> " + std.getId());
        }
    }
}
