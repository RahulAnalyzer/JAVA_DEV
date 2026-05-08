package Java_basic.Method;

public class StudentResult {
    // method to calculate total marks
    int calculateTotal(int m1, int m2, int m3){
        return m1 + m2 + m3;
    }

    //method to calculate average
    double calculateAverage(int total){
        return total / 3.0;
    }

    //method to determine grade
    char getGrade(double avg){
        if(avg >= 90) return 'A';
        else if (avg >= 75) return 'B';
        else if (avg >= 50) return 'C';
        else return 'F';
    }

    //method to check pass/fail
    boolean isPass(char grade){
        return grade != 'F';
    }

    public static void main(String[] args){
        StudentResult sr = new StudentResult();
        int total = sr.calculateTotal(30,80,90);
        double avg = sr.calculateAverage(total);
        char grade = sr.getGrade(avg);
        boolean result = sr.isPass(grade);

        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + result);
    }
}

