package eecs1022.bmi;

/**
 * This is a tester program for testing the correctness of the person class
 */
public class TestPerson
{
    public static void main(String[] args) {
        Person p1 = new Person("jim", 80, 1.85);
        Person p2 = new Person("jonathan", 85, 1.76);

        //System.out.println("jim's BMI is: " + p1.getBMI());
        //System.out.println("jonathan's BMI is: " + p2.getBMI());
        System.out.println(p1.toString());
        System.out.println(p2.toString());

       
    }
}
//activity_bmi.xml
/*
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:paddingBottom="@dimen/activity_vertical_margin"
    android:paddingLeft="@dimen/activity_horizontal_margin"
    android:paddingRight="@dimen/activity_horizontal_margin"
    android:paddingTop="@dimen/activity_vertical_margin"
    tools:context="eecs1022.bmi.BMIActivity">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Enter your name"
        android:id="@+id/labelName"
        android:layout_alignParentTop="true"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_alignParentRight="true"
        android:layout_alignParentEnd="true"/>

    <EditText
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:id="@+id/inputName"
        android:layout_below="@+id/labelName"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_alignRight="@+id/labelName"
        android:layout_alignEnd="@+id/labelName"/>

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Enter your weight (in kg)"
        android:id="@+id/labelWeight"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_below="@+id/inputName"
        android:layout_alignRight="@+id/inputName"
        android:layout_alignEnd="@+id/inputName"/>

    <EditText
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:id="@+id/inputWeight"
        android:layout_below="@+id/labelWeight"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_alignRight="@+id/labelWeight"
        android:layout_alignEnd="@+id/labelWeight"/>

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Enter your height (in metres)"
        android:id="@+id/labelHeight"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_below="@+id/inputWeight"
        android:layout_alignRight="@+id/inputWeight"
        android:layout_alignEnd="@+id/inputWeight"/>

    <EditText
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:id="@+id/inputHeight"
        android:layout_below="@+id/labelHeight"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_alignRight="@+id/labelHeight"
        android:layout_alignEnd="@+id/labelHeight"/>

    <Button
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Compute BMI"
        android:id="@+id/buttonCompute"
        android:layout_centerVertical="true"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_alignRight="@+id/inputHeight"
        android:layout_alignEnd="@+id/inputHeight"
        android:onClick="computeBMIButtonClicked"/>

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Answer"
        android:layout_below="@+id/buttonCompute"
        android:layout_alignParentLeft="true"
        android:layout_alignParentStart="true"
        android:layout_marginTop="37dp"
        android:layout_alignRight="@+id/buttonCompute"
        android:layout_alignEnd="@+id/buttonCompute"
        android:textAlignment="center"
        android:id="@+id/labelAnswer"/>

</RelativeLayout>
 */
