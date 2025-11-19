 //package eecs1022.bmi;
/*
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class BMIActivity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);
    }

    /*
       Helper methods for retrieving/changing content from the GUI.
       Given the id (set in the View xml file of a TextView,
       we change its content to 'newContents'.
     */
   /* private void setContentsOfTextView(int id, String newContents) {
        View view = findViewById(id);
        TextView textView = (TextView) view;
        textView.setText(newContents);
    }

    /*
       Helper methods for retrieving contents from the GUI.
       Given the id (set in the View xml file) of an EditText.
       retrieve what the has user entered there.
     */
  /*  private String getInputOfTextField(int id) {
        View view = findViewById(id);
        EditText editText = (EditText) view;
        String input = editText.getText().toString();
        return input;
    }



    public void computeBMIButtonClicked(View view) {
        /* Implementation body of method 'computeBMIButtonClicked' */
        /* This block of code can be attached to some GUI component in the view xml file,
        *by setting the 'onClick'. */
        /* Phase 1: Retrieve values for the EditText fields.
        * To do this we can call some helper methods.
         */
   /*     String textName = getInputOfTextField(R.id.inputName);
  /*      String textWeight = getInputOfTextField(R.id.inputWeight);
        String textHeight = getInputOfTextField(R.id.labelHeight);

        /*
           Phase 2: Based on the information retrieved,
           display them.
         */
        // + here is the string concatenation
        //String contents = textName + " has weight " + textWeight + " and height " + textHeight;
        //setContentsOfTextView(R.id.labelAnswer, contents); // comment these two out so that they are not executed.

        /*
        Alternative Phase 2: Based on information retrieved.
        convert them into numbers if necessary.
        Caution: Every input value that the user entered is retrieved as a string.
        e.g. when the user enters the name jackie, it's retrieved by the controller as " jackie"
                                   the weight 70, it's retrieved as "70" (i.e., a a string of four characters)
                                   the height 1.70, it's retrieved as "1.70" (i.e., a string of four characters)
         */
        // No conversion needed for the name.
        // Conversions for weight and height:
     //   double weight = Double.parseDouble(textWeight);
     //   double height = Double.parseDouble(textHeight);

        //Computation should not be done in the context of controller.
        // because of the 'separation of concern' principle.
        // In general, the computation required for a specific app can
        // be very complicated, in which case, it is bad to have the controller responsible for
        //both input retrieves and computations.
        //That is in general. we want to have a separate component responsible for computations
        // related to the specific app.
        //double bmi = weight / (height * height);

        //String contents = textName + " has bmi " + bmi;
        //setContentsOfTextView(R.id.labelAnswer, contents);

        /*
        Proper Phase 2: Based on the information retrieved.
        create a model and let it return the computation to be displayed.
         */
    //    Person user = new Person(textName, weight, height);
    //    double userBMI = user.getBMI();
  //      setContentsOfTextView(R.id.labelAnswer, user.toString());


//    }
//}
