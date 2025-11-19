package eecs1022.lab_5;

public class studentTester
{
    public static void main(String[] args) {
        courserecord cr1 = new courserecord("EECS1022");
        courserecord cr2 = new courserecord("EECS3311");

        Student s = new Student("Sefemi");
        System.out.println(s.toString());
        System.out.println("After adding first course");
        s.addcourserecord(cr1);
        System.out.println(s.toString());
        System.out.println("After adding second course");
        s.addcourserecord(cr2);
        System.out.println(s.toString());
        s.courses[1].setMarks(84);

        System.out.println("Marks of EECS3311: " + s.getMarks("EECS 3311"));
        System.out.println("After setting marks 3311 to 72");
        s.setMarks("EECS3311",72);
        System.out.println(s.toString());

        System.out.println("GPA of student is " + s.getGPA());
    }
}
