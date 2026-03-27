import java.util.*;
public class CurrencyConverter{
    public static void main(String[]args){
        HashMap<Integer,String> currencyCodes=new HashMap<Integer,String>();

        currencyCodes.put(1,"USD");
        currencyCodes.put(1,"CAD");
        currencyCodes.put(1,"EUR");
        currencyCodes.put(1,"HKD");
        currencyCodes.put(1,"INR");
        String  fromCode,toCode;
        double amount;
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to the Currency Converter!");
        System.out.println("Currency Converting from?");
        System.out.println("1:USD \t 2:CAD \t 3:EUR  \t 4.HKD \t 5.INR");
        fromCode=currencyCodes.get(sc.nextInt());
        System.out.println("Amt you wish to convert?");
        amount=sc.nextFloat();
        //sendHttpGETRequest(fromCode,toCode,amount);
        System.out.println("Thank you for using the currency converter");
    }
}










