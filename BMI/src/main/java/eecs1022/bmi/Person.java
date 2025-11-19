package eecs1022.bmi;

/**
 * The person class is a template for person entities
 */
public class Person
{
    /*
       Attributes are data that we store to represent the
       STATE (i.e., combination of attribute values) of each entity.
     */
    /* Each declaration of an attribute consists of:
       1. The type (the set/collection of allowed values) of the attribute
          Common data types in Java:
             int for integers (e.g. 3.2, 4.9)
             double,char,string
       2. The name of the attribute
     */
    // declaring int name is not
    String name; // it is not appropriate to declare 'int name'
    double weight;
    double height;
    // Define a constructor for creating instance pf Person.
    // This constructor has three parameters (i.e., inputs) in order to create instances.
    public Person (String n, double w, double h) {
        this.name = n;
        this.weight = w;
        this.height = h;
    }

    //Define accessor methods, which ask questions about the context object and get RETURNED
    //some answers to the questions.

    /*
    Given the current context object's weight and height, apply the BMI calculator formula
     */
    double getBMI() {
        // Make use of the attribute values of the current context objects,
        //do some computation, then return the computation result.

        //Declare a local variable to store the intermediate computation result.
        double bmi = this.weight / (this.height * this.height);
        return bmi;

    }
    /*
    Return a string representation of the current person object
     */

    @Override
    public String toString()
    {
        String s = "";

        s = s + this.name;
        s += "'s BMI is ";
        double bmi = getBMI();
        s += + bmi;

        return s;

        if (bmi < 18.5) {
            String t = "";
            t = t + this.name;
            t += "is Underweight";
        }
        if (bmi >= 18.5 && bmi < 25.0 ) {
            String u = "";
            u = u + this.name;
            u += "is Normal";
        }

    }

    /*
      Define MUTATOR methods which modify the state (i.e., attribute values) of the current context object
     */
    void setWeight(double w) {
        this.weight = w;
    }

    void setHeight(double h) {
        this.height = h;
    }


}
