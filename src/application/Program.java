package application;

import entities.DomainException;
import entities.Investiment;
import services.CdbService;
import services.FiiService;
import services.InvestimentService;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
    try{
        System.out.println("================================");
        System.out.println("-----------INVESTIMENT-----------");
        System.out.println("================================");
        System.out.println();
        System.out.print("How much do you want invest: ");
        double investimentAmount = sc.nextDouble();
        System.out.print("And for how long do you want to keep this money on it: ");
        int investimentMonths = sc.nextInt();
        Investiment investiment = new Investiment(investimentAmount, investimentMonths);
        InvestimentService investimentService = new CdbService();
        double cdbNetReturn= investimentService.simulatorNetReturn(investiment);
        InvestimentService investimentService2 = new FiiService();
        double fiiNetReturn= investimentService2.simulatorNetReturn(investiment);


        System.out.println();
        System.out.println("-----------Simulation-----------");
        System.out.println("FII net return (0% tax): " + String.format("%.2f ", fiiNetReturn));
        System.out.println("CDB net return: " + String.format("%.2f ", cdbNetReturn));

    }catch(DomainException e){
        System.out.println("Error: " + e.getMessage());

    }

    }
}
