package services;

import entities.DomainException;
import entities.Investiment;



public interface InvestimentService {

    double getMonthlyInterestRate();

    double calculateTax(double profit, int months);

    default double simulatorNetReturn (Investiment investiment){
        if(investiment.getInvestimentsMonths() < 1){
            throw new DomainException("Months must be bigger than 0");
        }
            double total = investiment.getInvestimentAmount() * Math.pow(1 + getMonthlyInterestRate(), investiment.getInvestimentsMonths());
            double profit = total - investiment.getInvestimentAmount();
            double taxAmount = calculateTax(profit, investiment.getInvestimentsMonths());
            double trueTotal = total - taxAmount;
            return trueTotal;

    }
}
