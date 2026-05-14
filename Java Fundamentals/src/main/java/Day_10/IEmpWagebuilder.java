package Day_10;

interface IEmpWageBuilder {

    void addCompanyEmpWage(String company,
                           int wagePerHour,
                           int workingDays,
                           int maxHours);

    void computeWages();

    int getTotalWage(String company);
}