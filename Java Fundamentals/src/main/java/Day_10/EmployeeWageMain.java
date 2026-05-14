package Day_10;

public class EmployeeWageMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        EmpWageBuilder empWageBuilder = new EmpWageBuilder();

        // Add Multiple Companies
        empWageBuilder.addCompanyEmpWage(
                "TCS",
                20,
                20,
                100);

        empWageBuilder.addCompanyEmpWage(
                "Infosys",
                25,
                22,
                120);

        empWageBuilder.addCompanyEmpWage(
                "Wipro",
                30,
                25,
                140);

        // Compute Wages
        empWageBuilder.computeWages();

        // Query Total Wage
        System.out.println("\nTotal Wage of TCS : " +
                empWageBuilder.getTotalWage("TCS"));

        System.out.println("Total Wage of Infosys : " +
                empWageBuilder.getTotalWage("Infosys"));
    }
}