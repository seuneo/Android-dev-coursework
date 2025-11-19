package eecs1022.lab_5;

/**
 * Created by user on 8/15/18.
 */
public class courserecord
{
    String title;
    int marks;
    /*
    this version of constructor initializes attributes.
    All attributes will have their values left as default
     */
    courserecord() {

    }
    /*this version of constructor initializes one atribute

     */
    courserecord(String title) {
        this.title = title;
    }

    courserecord(String title, int marks) {
        this.title = title;
        this.marks = marks;
    }

    void setTitle(String title) {
        this.title = title;
    }

    void setMarks(int marks) {
        this.marks = marks;
    }

    String getLetterGrade() {
        String lg;
        if(marks>=90) {
            lg="A+";
        }
        else if(marks>=80) {
            lg="A";
        }
        else if(marks>=75) {
            lg="B+";
        }
        else if(marks>=70) {
            lg="B";
        }
        else if(marks>=65) {
            lg="C+";
        }
        else if(marks>=60) {
            lg="C";
        }
        else {
            lg="F";
        }


        return lg;
    }
    double getGradePoint() {
        double gp;
        if(this.getLetterGrade() == "A+") {
            gp = 9.0;
        }
        else if(this.getLetterGrade() == "A") {
            gp = 8.0;
        }
        else if(this.getLetterGrade() == "B+") {
            gp = 7.0;
        }
        else if(this.getLetterGrade() == "B") {
            gp = 6.0;
        }
        else if(this.getLetterGrade() == "C+") {
            gp = 5.0;
        }
        else if(this.getLetterGrade() == "C") {
            gp = 4.0;
        }
        else {
            gp = 0.0;
        }


        return gp;
    }

    @Override
    public String toString()
    {
        return "Course record has title " + this.title + " and marks " + this.marks + " (grade: " + getLetterGrade() + ")";
    }
}
