public class SalaryCalculator {
    public double salaryMultiplier(int daysSkipped) {
        boolean expr = daysSkipped >=5;
        return expr? 0.85 : 1;
    }

    public int bonusMultiplier(int productsSold) {
        boolean expr1 = productsSold >=20;
        return expr1 ? 13 : 10;
    }

    public double bonusForProductsSold(int productsSold) {
        return productsSold * bonusMultiplier(productsSold);
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double finalSalary = (1000 * salaryMultiplier(daysSkipped))+ bonusForProductsSold(productsSold);
        boolean expr2 = finalSalary <= 2000;
        return expr2? finalSalary : 2000;
    } 
}
