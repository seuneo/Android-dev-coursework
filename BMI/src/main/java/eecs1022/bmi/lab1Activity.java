package eecs1022.bmi;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class lab1Activity extends AppCompatActivity
{

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);
    }

    private void setContentsOfTextView(int id, String newContents) {
        View view = findViewById(id);
        TextView textView = (TextView) view;
        textView.setText(newContents);
    }

    //private String getItemSelected(int id) {
      //  View view = findViewById(id);
        //Spinner spinner = (Spinner) view;
        //String string = spinner.getSelectedItem().toString();
        //return string;
    //}

    private String getInputOfTextField(int id) {
        View view = findViewById(id);
        EditText editText = (EditText) view;
        String input = editText.getText().toString();
        return input;
    }

    public void buttonClicked(View view) {

        String textName = getInputOfTextField(R.id.inputName);
        String textWeight = getInputOfTextField(R.id.inputWeight);
        String textHeight = getInputOfTextField(R.id.labelHeight);

        double weight = Double.parseDouble(textWeight);
        double height = Double.parseDouble(textHeight);

        //button will  execute every code here.

        //String selectedWeight = getItemSelected(R.id.spinnerWeight);
        //String selectedHeight = getItemSelected(R.id.spinnerHeight);
        //if(selectedWeight.equals("Pounds"))
            //setContentsOfTextView(R.id.);
            //testing..
            Person user = new Person(textName, weight, height);
            double userBMI = user.getBMI();
            setContentsOfTextView(R.id.labelAnswer, user.toString());
        }

    }

