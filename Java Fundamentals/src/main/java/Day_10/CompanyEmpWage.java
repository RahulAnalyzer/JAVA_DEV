package Day_10;

import java.util.ArrayList;

class CompanyEmpWage {

    String company;

    int wagePerHour;
    int workingDays;
    int maxHours;

    int totalEmpWage;

    ArrayList<Integer> dailyWages;

    // Constructor
    CompanyEmpWage(String company,
                   int wagePerHour,
                   int workingDays,
                   int maxHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.workingDays = workingDays;
        this.maxHours = maxHours;

        dailyWages = new ArrayList<>();
    }

    // Set Total Wage
    public void setTotalEmpWage(int totalEmpWage) {

        this.totalEmpWage = totalEmpWage;
    }

    @Override
    public String toString() {

        return "\nCompany : " + company +
                "\nTotal Wage : " + totalEmpWage +
                "\nDaily Wages : " + dailyWages;
    }
}
