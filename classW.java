public class classW {
    public static void main(String[] args) {
        String studentName = "Anup";
        int stdID = 691268;
        double obtainedScore1 = 87.62;
        double obtainedScore2 = 56.22;
        double obtainedScore3 = 81.65;
        char grade;
        boolean passed;

        double total = obtainedScore1 + obtainedScore2 + obtainedScore3;
        double average = total / 3.0;

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else {
            grade = 'F';
        }

        passed = (grade != 'F');

        System.out.println("--------------- STUDENT REPORT ------------------");
        System.out.println("Name       : " + studentName);
        System.out.println("Student ID : " + stdID);
        System.out.println("Total Marks: " + total);
        System.out.println("Average    : " + average);
        System.out.println("Grade      : " + grade);
        System.out.println("Result     : " + (passed ? "Passed" : "Failed"));
        System.out.println("-------------------------------------------------");
    }
}
