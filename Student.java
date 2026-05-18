public class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;

        double percentage = (marks / 100.0) * 100;

        if(marks >= 50)
            System.out.println("Status: Pass");
        else
            System.out.println("Status: Fail");


    }
}
