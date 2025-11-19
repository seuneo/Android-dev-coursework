package eecs1022.lab_5;

/**
 * Created by user on 8/15/18.
 */
public class Student
{
    String name;
    /*
     Declare a  reference variable called courses being an array
     Each element in this array is a reference variable
     e.g courses[0], courses[1].... are reference variables,
     */
    courserecord[] courses;
    int noc;
    final int MAX_COURSES = 5;
    boolean error = false;
    String errormsg = "";

    Student(String name) {
        this.name = name;
        courses = new courserecord[MAX_COURSES];
        noc = 0;
        error = false;
        errormsg = "";
    }
    void addcourserecord(courserecord cr) {
        this.courses[noc]= cr;
        noc++;
    }

    int indexcourse(String title)
    {
        int index = -1;
        for (int i = 0; i < this.noc; i++)
        {
            if (title == courses[i].title)
            {
                index = i;
            }
        }
        return index;
    }
    int getMarks(String title) {
        int marks = -1;
        //for(int i = 0; i < this.noc; i++) {
            //courserecord current = courses[i];
           // if(title == current.title) {
                //marks = current.marks;
            //}
        if (indexcourse(title)==-1){
            return marks;
        }
        else
        {
            marks = courses[indexcourse(title)].marks;

        }
        //}
        return marks;
    }

    void setMarks (String title, int newmarks) {
        //for(int i = 0; i<this.noc;i++) {
            //if(title == courses[i].title){
                //courses[i].marks = newmarks;
                //courses[i].setMarks(newmarks);

            //}
        //}
        if (indexcourse(title)>-1){
            courses[indexcourse(title)].setMarks(newmarks);
        }
    }

    double getGPA () {
        double gpa = 0.0;
        for (int i = 0; i<this.noc;i++){
            gpa +=this.courses[i].getGradePoint();
        }
        gpa = gpa / this.noc;
        return gpa;
    }

    @Override
    public String toString()
    {
        String s = "";
        s+= "noc: " + this.noc + "/n";
        s+= "courses: {";
        for(int i = 0; i <this.courses.length; i++) {
            if (this.courses[i] == null) {
                s+= "null";
            }
            else {
                s+= this.courses[i].toString();
            }
            if(i<this.courses.length-1) {
                s+= ", ";
            }
        }
        s+= "}";
        return s;
    }
}
