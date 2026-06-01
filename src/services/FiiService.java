package services;

import entities.Investiment;

public class FiiService implements InvestimentService {

    public static double monthlyFee = 0.008;

    @Override
    public double getMonthlyInterestRate() {
        return monthlyFee;
    }

    @Override
    public double calculateTax(double profit, int months) {
        return 0;
    }




}
