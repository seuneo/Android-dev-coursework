package eecs1022.lab_5;

/**
 * Created by user on 8/15/18.
 */
public class courserecordTester
{
    public static void main(String[] args) {
        //Illustrate creating cr object using version 1 of constructor.
        courserecord cr1 = new courserecord();
        courserecord cr2 = new courserecord("EECS1022");

        System.out.println(cr1.toString());
        System.out.println(cr2.toString());

        System.out.println("============================");
        cr1.setMarks(78);
        cr2.setTitle("EECS3311");

        cr2.setMarks(91);

        System.out.println(cr1.toString());
        System.out.println(cr2.toString());

    }
}
