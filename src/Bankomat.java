import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
import java.lang.String;

public class Bankomat {

    static  BigDecimal bd(String s) {
    return new BigDecimal(s).setScale(2, RoundingMode.DOWN);
}

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        BigDecimal USD_rub = bd("91.45");
        BigDecimal CNY_rub = bd("11.91");
        BigDecimal KZT_rub = bd("0.19");
        BigDecimal TRY_rub = bd("2.69");
        BigDecimal RUB_rub = bd("1.00");

        BigDecimal USD = bd("0");
        BigDecimal CNY = bd("0");
        BigDecimal KZT = bd("0");
        BigDecimal TRY = bd("0");
        BigDecimal RUB = bd("0");


        while (true) {
            System.out.println("Choose your operation: Deposit / Withdrawal / Exchange / Balance/ Exit");
            String op = in.next();
            if (op.equals("Deposit")) {
                System.out.println("Input amount and currency");
                BigDecimal amount = bd(in.next());
                String cur = in.next();
                if ( cur.equals("USD")) USD = USD.add(amount);
                else if (cur.equals("CNY")) CNY = CNY.add(amount);
                else if (cur.equals("KZT")) KZT = KZT.add(amount);
                else if ( cur.equals("TRY")) TRY = TRY.add(amount);
                else if (cur.equals("RUB")) RUB = RUB.add(amount);

            }

            else if (op.equals("Withdrawal")) {
                System.out.println("Input amount and currency");
                BigDecimal amount = bd(in.next());
                String cur = in.next();
                if (cur.equals("USD")) USD = USD.subtract(amount);
                else if (cur.equals("CNY")) CNY = CNY.subtract(amount);
                else if (cur.equals("KZT")) KZT = KZT.subtract(amount);
                else if (cur.equals("TRY")) TRY = TRY.subtract(amount);
                else if (cur.equals("RUB")) RUB = RUB.subtract(amount);
            }


            else if (op.equals("Exchange")) {
                System.out.println("Choose your currency");
                String cur1 = in.next();
                System.out.println("amount");
                BigDecimal am = bd(in.next());
                System.out.println("choose new currency");
                String newCur = in.next();
                BigDecimal sum1 = am.multiply(USD_rub);
                RUB = RUB.add(sum1);
                USD = USD.subtract(sum1);
                System.out.println("Your Balance now:" + RUB + "RUB: " + USD + "USD.");


            }


            if (op.equals("Balance")) {
                System.out.println("USD: " + USD  + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);

            }


            if (op.equals("Exit")) {
                System.out.println("Goodbye");
                break;
            }



        }




    }

}
