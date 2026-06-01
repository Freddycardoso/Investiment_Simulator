package entities;

public class Investiment {
    private Double investimentAmount;
    private Integer investimentsMonths;

    public Investiment(Double investimentAmount, Integer investimentsMonths) {
        if (investimentAmount < 0){
            throw new DomainException("Investiment amount must be greater than 0 ");
        }
        if (investimentsMonths < 0){
            throw new DomainException("Investiment months must be greater than 0 ");
        }
        this.investimentAmount = investimentAmount;
        this.investimentsMonths = investimentsMonths;
    }

    public Double getInvestimentAmount() {
        return investimentAmount;
    }

    public void setInvestimentAmount(Double investimentAmount) {
        this.investimentAmount = investimentAmount;
    }

    public Integer getInvestimentsMonths() {
        return investimentsMonths;
    }

    public void setInvestimentsMonths(Integer investimentsMonths) {
        this.investimentsMonths = investimentsMonths;
    }
}
