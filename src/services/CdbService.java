package services;

import entities.Investiment;

public class CdbService implements InvestimentService{
    public static double monthlyFee = 0.011;

    @Override
    public double getMonthlyInterestRate() {
        return monthlyFee;
    }

    @Override
    public double calculateTax(double profit, int months) {
        if (months <= 12){
           return profit * 0.2;
        }
         else if (months > 12){
           return profit * 0.15;
        } else{
             return 0;
        }

    }


}
