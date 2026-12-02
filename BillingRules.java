package vehiclerental;
public interface BillingRules {
    double BASE_RENTAL_FEE = 1000.0;
    double INSURANCE_FEE = 300.0;
    double TAX_PERCENT = 0.15;

    double calculateBill(int days);
    void printBill();
}