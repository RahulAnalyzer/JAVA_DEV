package Day_10;

import java.util.ArrayList;

class EmpWageBuilder implements IEmpWageBuilder {

    // Constants
    static final int IS_FULL_TIME = 1;
    static final int IS_PART_TIME = 2;

    ArrayList<CompanyEmpWage> companyList;

    // Constructor
    EmpWageBuilder() {

        companyList = new ArrayList<>();
    }

    // Add Company
    @Override
    public void addCompanyEmpWage(String company,
                                  int wagePerHour,
                                  int workingDays,
                                  int maxHours) {

        CompanyEmpWage companyEmpWage =
                new CompanyEmpWage(company,
                        wagePerHour,
                        workingDays,
                        maxHours);

        companyList.add(companyEmpWage);
    }

    // Compute Wage
    @Override
    public void computeWages() {

        for(CompanyEmpWage company : companyList) {

            computeCompanyWage(company);
        }
    }

    // Compute Individual Company Wage
    private void computeCompanyWage(CompanyEmpWage company) {

        int totalHours = 0;
        int totalWorkingDays = 0;
        int totalWage = 0;

        while(totalHours < company.maxHours &&
                totalWorkingDays < company.workingDays) {

            totalWorkingDays++;

            int empHours = 0;

            // Random Attendance
            int empCheck = (int)(Math.random() * 3);

            // Switch Case
            switch(empCheck) {

                case IS_FULL_TIME:
                    empHours = 8;
                    break;

                case IS_PART_TIME:
                    empHours = 4;
                    break;

                default:
                    empHours = 0;
            }

            totalHours += empHours;

            int dailyWage = empHours * company.wagePerHour;

            company.dailyWages.add(dailyWage);

            totalWage += dailyWage;

            System.out.println("Company : " + company.company +
                    " Day : " + totalWorkingDays +
                    " Daily Wage : " + dailyWage);
        }

        company.setTotalEmpWage(totalWage);

        System.out.println(company);
    }

    // Get Total Wage By Company
    @Override
    public int getTotalWage(String companyName) {

        for(CompanyEmpWage company : companyList) {

            if(company.company.equalsIgnoreCase(companyName)) {

                return company.totalEmpWage;
            }
        }

        return 0;
    }
}
