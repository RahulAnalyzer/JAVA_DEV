package Day_4;

public class EmployeeWage {
    static final int IS_ABSENT = 0;
    static final int IS_FULLTIME  = 1;
    static final int IS_PARTTIME = 2;
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_TIME_HOUR = 8;
    static final int PART_TIME_HOUR = 8;
    static final int MAX_WORKING_DAY = 20;
    static final int MAX_WORKING_HOUR = 100;

    public static void main(String[] args){


        System.out.println("Welcome To Employee Wage Compuation Program");

        int totalWorkingDays = 0;
        int totalWokingHour = 0;
        int totalWage = 0;

        //Loop till Condition is met

        while(totalWokingHour <= MAX_WORKING_HOUR && totalWorkingDays < MAX_WORKING_DAY){
            totalWorkingDays++;

            int empCheck = (int)(Math.random() * 3); // 0 -> absent 1 -> full Time , 2-> part time
            int dailyHours = 0;

            // Switch case for attendance
            switch (empCheck){
                case IS_FULLTIME:
                    dailyHours = FULL_TIME_HOUR;
                    System.out.println("Day " + totalWorkingDays + ": Full Time Employee");
                    break;

                case IS_PARTTIME:
                    dailyHours = PART_TIME_HOUR;
                    System.out.println("Day " + totalWorkingDays + ": Part Time Employee");
                    break;

                default:
                    dailyHours = 0;
                    System.out.println("Day " + totalWorkingDays + ": Employee Absent");
            }

            int dailywage = dailyHours * WAGE_PER_HOUR;

            totalWokingHour += dailyHours;
            totalWage += dailywage;

            System.out.println("  Daily Hours: " + dailyHours + ", Daily Wage: " + dailywage);
        }
        System.out.println("\nTotal Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWokingHour);
        System.out.println("Total Employee Wage: " + totalWage);
    }
}
