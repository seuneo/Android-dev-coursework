package ca.eecs1022.lab5;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

public class Lab5Activity extends AppCompatActivity
{
 Bank bank = new Bank();
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab5);
    }
    private void setContentsOfTextView(int id, String newContents){
        View view = findViewById(id);
        TextView textView = (TextView) view;
        textView.setText(newContents);
    }
    private String getInputOfTextField(int id)
    {
        View view = findViewById(id);
        EditText editText = (EditText) view;
        String input = editText.getText().toString();
        return input;

    }

    private String getItemSelected(int id)
    {
        View view = findViewById(id);
        Spinner spinner = (Spinner) view;
        String string = spinner.getSelectedItem().toString();
        return string;
    }
    public void buttonCreateAccount(View view)
    {
        String clientName = getInputOfTextField(R.id.client);
        String balance = getInputOfTextField(R.id.balance);

        double bal = Double.parseDouble(balance);

        Client client = new Client(clientName,bal);

        setContentsOfTextView(R.id.answer,bank.addClient(client));


    }
    public void buttonCompleteTransaction(View view)
    {
        String outPutTransactions;
        String transaction = getItemSelected(R.id.transcation);

        String from = getInputOfTextField(R.id.from);
        String to = getInputOfTextField(R.id.to);

        String amo = getInputOfTextField(R.id.amount);

        double amount = Double.parseDouble(amo);

     outPutTransactions=   bank.toTransaction(transaction,from,to,amount);

        setContentsOfTextView(R.id.answer,outPutTransactions);



    }
    public void buttonOutputStatement(View view)
    {
        String clientName =getInputOfTextField(R.id.clientName);

        setContentsOfTextView(R.id.answer, bank.outPutStatement(clientName));
    }
}
