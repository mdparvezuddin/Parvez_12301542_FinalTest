public class Loan {
    private int loanId;
    private int customerId;
    private String loanType;
    private double principalAmount;
    private double rateOfInterest;
    private double timeInYears;

    public Loan(int loanId, int customerId, String loanType, double principalAmount, double rateOfInterest, double timeInYears) {
        this.loanId = loanId;
        this.customerId = customerId;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.rateOfInterest = rateOfInterest;
        this.timeInYears = timeInYears;
    }

    //
    public double calculateSimpleInterest() {
        return (principalAmount * rateOfInterest * timeInYears) / 100.0;
    }

    public double calculateCompoundInterest() {
        return (principalAmount * Math.pow((1 + rateOfInterest / 100.0), timeInYears)) - principalAmount;
    }

    public int getLoanId() { return loanId; }
    public int getCustomerId() { return customerId; }
    public String getLoanType() { return loanType; }
    public double getPrincipalAmount() { return principalAmount; }
    public double getRateOfInterest() { return rateOfInterest; }
    public double getTimeInYears() { return timeInYears; }
}