import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
import java.lang.String;



public class Bankomat {

    static BigDecimal bd(String s) {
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
            System.out.println("Выберите операцию: Внести / Снять / Обменять / Баланс / Выход");
            String op = in.next();
            if (op.equals("Внести")) {
                System.out.println("Введите сумму и валюту");
                BigDecimal amount = bd(in.next());
                String cur = in.next().trim().toUpperCase();
                if (cur.equals("USD")) USD = USD.add(amount);
                else if (cur.equals("CNY")) CNY = CNY.add(amount);
                else if (cur.equals("KZT")) KZT = KZT.add(amount);
                else if (cur.equals("TRY")) TRY = TRY.add(amount);
                else if (cur.equals("RUB")) RUB = RUB.add(amount);
            }
            else if (op.equals("Снять")) {
                    System.out.println("Введите сумму и валюту");
                    BigDecimal amount = bd(in.next());
                    String cur = in.next().trim().toUpperCase();
                    if (cur.equals("USD")) {
                        if (amount.compareTo(USD) > 0) {
                            System.out.println("Недостаточно средств");
                            continue;
                        }
                        USD = USD.subtract(amount);
                     }
                    if (cur.equals("CNY")) {
                        if (amount.compareTo(CNY) > 0) {
                            System.out.println("Недостаточно средств");
                            continue;
                        }
                        CNY = CNY.subtract(amount);
                    }
                    else if (cur.equals("KZT")) {
                        if (amount.compareTo(KZT) > 0) {
                            System.out.println("Недостаточно средств");
                            continue;
                        }
                        KZT = KZT.subtract(amount);
                    }
                    else if (cur.equals("TRY")) {
                        if (amount.compareTo(TRY) > 0) {
                            System.out.println("Недостаточно средств");
                            continue;
                        }
                        TRY = TRY.subtract(amount);
                    }
                    else if (cur.equals("RUB")) {
                        if (amount.compareTo(CNY) > 0) {
                            System.out.println("Недостаточно средств");
                            continue;
                        }
                        RUB = RUB.subtract(amount);
                    }
            }

            else if (op.equals("Обменять")) {

                System.out.println("Выберите валюту");
                String cur1 = in.next().trim().toUpperCase();
                System.out.println("Введите сумму");
                BigDecimal am = bd(in.next());


                if (cur1.equals("USD")) {
                    if (am.compareTo(USD) > 0) {
                        System.out.println("Недостаточно средств");
                        continue;
                    }
                    System.out.println("Выберите новую валюту");
                    String newCur = in.next().trim().toUpperCase();
                    if (newCur.equals("RUB")) {
                        BigDecimal sum1 = am.multiply(USD_rub).setScale(2, RoundingMode.HALF_DOWN);
                        RUB = RUB.add(sum1);
                        USD = USD.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("CNY")) {
                        BigDecimal step1 = am.multiply(USD_rub).divide(CNY_rub,2,RoundingMode.HALF_DOWN);
                        CNY = CNY.add(step1);
                        USD = USD.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("TRY")) {
                        BigDecimal step1 = am.multiply(USD_rub).divide(TRY_rub,2,RoundingMode.HALF_DOWN);
                        TRY = TRY.add(step1);
                        USD = USD.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("KZT")) {
                        BigDecimal step1 = am.multiply(USD_rub).divide(KZT_rub,2,RoundingMode.HALF_DOWN);
                        KZT = KZT.add(step1);
                        USD = USD.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }

                }

                if (cur1.equals("TRY")) {
                    if (am.compareTo(TRY) > 0) {
                        System.out.println("Недостаточно средств");
                        continue;
                    }
                    System.out.println("Выберите новую валюту");
                    String newCur = in.next().trim().toUpperCase();
                    if (newCur.equals("RUB")) {
                        BigDecimal sum1 = am.multiply(TRY_rub).setScale(2, RoundingMode.HALF_DOWN);
                        RUB = RUB.add(sum1);
                        TRY = TRY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("CNY")) {
                        BigDecimal step1 = am.multiply(TRY_rub).divide(CNY_rub,2,RoundingMode.HALF_DOWN);
                        CNY = CNY.add(step1);
                        TRY = TRY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("KZT")) {
                        BigDecimal step1 = am.multiply(TRY_rub).divide(KZT_rub,2,RoundingMode.HALF_DOWN);
                        KZT = KZT.add(step1);
                        TRY = TRY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("USD")) {
                        BigDecimal step1 = am.multiply(TRY_rub).divide(USD_rub,2,RoundingMode.HALF_DOWN);
                        USD = USD.add(step1);
                        TRY = TRY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }
                }


                if (cur1.equals("CNY")) {
                    if (am.compareTo(CNY) > 0) {
                        System.out.println("Недостаточно средств");
                        continue;
                    }
                    System.out.println("Выберите новую валюту");
                    String newCur = in.next().trim().toUpperCase();
                    if (newCur.equals("RUB")) {
                        BigDecimal sum1 = am.multiply(CNY_rub).setScale(2, RoundingMode.HALF_DOWN);
                        RUB = RUB.add(sum1);
                        CNY = CNY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("TRY")) {
                        BigDecimal step1 = am.multiply(CNY_rub).divide(TRY_rub,2,RoundingMode.HALF_DOWN);
                        TRY = TRY.add(step1);
                        CNY = CNY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("KZT")) {
                        BigDecimal step1 = am.multiply(CNY_rub).divide(KZT_rub,2,RoundingMode.HALF_DOWN);
                        KZT = KZT.add(step1);
                        CNY = CNY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("USD")) {
                        BigDecimal step1 = am.multiply(CNY_rub).divide(USD_rub,2,RoundingMode.HALF_DOWN);
                        USD = USD.add(step1);
                        CNY = CNY.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }


                }

                if (cur1.equals("KZT")) {
                    if (am.compareTo(KZT) > 0) {
                        System.out.println("Недостаточно средств");
                        continue;
                    }
                    System.out.println("Выберите новую валюту");
                    String newCur = in.next().trim().toUpperCase();
                    if (newCur.equals("RUB")) {
                        BigDecimal sum1 = am.multiply(KZT_rub).setScale(2,RoundingMode.HALF_DOWN);
                        RUB = RUB.add(sum1);
                        KZT = KZT.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("CNY")) {
                        BigDecimal step1 = am.multiply(KZT_rub).divide(CNY_rub,2,RoundingMode.HALF_DOWN);
                        CNY = CNY.add(step1);
                        KZT = KZT.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("USD")) {
                        BigDecimal step1 = am.multiply(KZT_rub).divide(USD_rub,2,RoundingMode.HALF_DOWN);
                        USD = USD.add(step1);
                        KZT = KZT.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    } if (newCur.equals("TRY")) {
                        BigDecimal step1 = am.multiply(KZT_rub).divide(TRY_rub,2,RoundingMode.HALF_DOWN);
                        TRY = TRY.add(step1);
                        KZT = KZT.subtract(am);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }



                }

                else if (cur1.equals("RUB")) {
                    if (am.compareTo(RUB) > 0) {
                        System.out.println("Недостаточно средств");
                        continue;
                    }
                    System.out.println("Выберите новую валюту");
                    String newCur = in.next().trim().toUpperCase();
                    if (newCur.equals("USD")) {
                        BigDecimal amount1 = am.divide(USD_rub, 2, RoundingMode.HALF_DOWN);
                        RUB = RUB.subtract(am);
                        USD = USD.add(amount1);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("CNY")) {
                        BigDecimal amount1 = am.divide(CNY_rub, 2, RoundingMode.HALF_DOWN);
                        RUB = RUB.subtract(am);
                        CNY = CNY.add(amount1);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("KZT")) {
                        BigDecimal amount1 = am.divide(KZT_rub, 2, RoundingMode.HALF_DOWN);
                        RUB = RUB.subtract(am);
                        KZT = KZT.add(amount1);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }if (newCur.equals("TRY")) {
                        BigDecimal amount1 = am.divide(TRY_rub, 2, RoundingMode.HALF_DOWN);
                        RUB = RUB.subtract(am);
                        TRY = TRY.add(amount1);
                        System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);
                    }



                }



            }



            if (op.equals("Баланс")) {
                System.out.println("USD: " + USD + "; CNY: " + CNY + "; KZT: " + KZT + "; TRY: " + TRY + "; RUB: " + RUB);

            }


            if (op.equals("Выход")) {
                System.out.println("До свидания.");
                break;
            }





        }
    }
}