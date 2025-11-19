package ca.eecs1022.lab5;

/**
 * Created by user on 4/1/18.
 */
public class BankTester
{
    public static void main(String[] arg)
    {    Bank bank = new Bank();
        Client cl1 = new Client("Uche", 1000.567);
        Client cl2 = new Client("Enoma" , 1500.234);
        Client cl3 = new Client("Ichigo", 7000.768);
        Client cl4 = new Client("Uch", 500);

        Client cl5 = new Client("Uche", 1000.567);
        Client cl6 = new Client("Nk" , 70);
        Client cl7 = new Client("Hr", 7000.768);
        Client cl8 = new Client("Ok", 500);

//       System.out.println( bank.addClient(cl1));
//        System.out.println( bank.addClient(cl2));
//        System.out.println(   bank.addClient(cl3));
//        System.out.println( bank.addClient(cl4));
//
//        System.out.println( bank.addClient(cl5));
//        System.out.println( bank.addClient(cl6));
//        System.out.println(   bank.addClient(cl7));
//        System.out.println( bank.addClient(cl8));
        int i = 1;
        int ans ;
        ans = (i^i);

        int [] a = {1,3,5,7,9};
        int [] aNew= new int[a.length];
        int a20;

        for(int n =0; n < a.length; n++)
        {
            a20 = a[n] % 2;
            aNew[n] = a20;
            System.out.println(aNew[n]);

        }





//////////////////////////////////////////////////////////////////Complete Transaction

//        System.out.println();
//        System.out.println(bank.toTransaction("Deposit", " ", "Uche",100.0));
//        System.out.println();

//







    }
}
