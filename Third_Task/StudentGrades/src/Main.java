import java.util.Scanner;

    String[] names = {"Ahmed Hassan", "Layla Mohamed", "Omar Ali",
                      "Fatima Khaled", "Youssef Ibrahim"};
    double[] grades = {85.5, 92.0, 58.5, 76.0, 88.5};
    int studentCount = 5;

void main() {
    // Initialize data (declared here in main, passed into methods as parameters)


    Scanner scanner = new Scanner(System.in);
    int choice;

    do {
        DisplaySTUDENTGRADEMENU();

        choice = scanner.nextInt();
        scanner.nextLine(); // clear the buffer

        switch (choice) {
            case 1 -> {
                System.out.println("Is 85.5 valid? " + isValidGrade(85.5) );
                System.out.println("Is 150 valid? "  + isValidGrade(150) );
                System.out.println("Is 'Ahmed Hassan' valid? " +  isValidName("Ahmed Hassan") );
                System.out.println("Is '' valid? "  +  isValidName("") );
                System.out.println("Is 75 passing? " +  isPassingGrade(75.0) );
            }
            case 2 -> {
                double average =  calculateAverage(grades, studentCount) ;
                System.out.printf("Class Average: %.2f%n", average);
            }
            case 3 -> {
                System.out.print("Enter student index (0-4): ");
                int index = scanner.nextInt();
                if (index >= 0 && index < studentCount) {
                    char letter =getLetterGrade (index);
                    System.out.println(names[index] + " has letter grade: " + letter);
                } else System.out.println("Invalid index!");
            }
            case 4 -> {
                System.out.print("Exam 1: "); double e1 = scanner.nextDouble();
                System.out.print("Exam 2: "); double e2 = scanner.nextDouble();
                System.out.print("Final:  "); double fin = scanner.nextDouble();
                double weighted = calculateWeightedAverage(e1, e2, fin) ;
                System.out.printf("Weighted Average: %.2f%n", weighted);
            }
            case 5 -> System.out.println("Passing: " + countPassingStudents());
            case 6 -> {
                System.out.print("Name to format: ");
                String raw = scanner.nextLine();
                System.out.println("Formatted: " + formatStudentName(raw) );
            }
            case 7 -> {
                System.out.print("Enter student index (0-4): ");
                int p = scanner.nextInt();
                if (p >= 0 && p < studentCount)
                    System.out.println(names[p] + " - " + getPerformanceLevel(p));

            }
            case 8 -> {
                System.out.print("Name to search: ");
                String q = scanner.nextLine();
                int found =  findStudentByName(q) ;
                if (found != -1) System.out.println("Found at index " + found + ": " + names[found]);
                else System.out.println("Student not found!");
            }
            case 9 -> {
                int top =  findTopStudent() ;
                System.out.println("Top: " + names[top] + " (" + grades[top] + ")");
            }
            case 10 -> {
                System.out.printf("Highest: %.2f%n", findHighestGrade() );
                System.out.printf("Lowest:  %.2f%n", findLowestGrade() );
            }
            case 11 -> {
                String[] failing =  getFailingStudents();
                if (failing.length == 0) System.out.println("No failing students!");
                else for (String s : failing) System.out.println("- " + s);
            }
            case 12 -> {
                System.out.print("Enter student index (0-4): ");
                int s = scanner.nextInt();
                if (s >= 0 && s < studentCount) displayStudentRecord(s);
                else System.out.println("Invalid index!");
            }
            case 13 -> displayClassReport() ;
            case 14 -> displayTopPerformers();
            case 0  -> System.out.println("Exiting... Thank you!");
            default -> System.out.println("Invalid choice! Try again.");
        }
    } while (choice != 0);

    scanner.close();
}

    void DisplaySTUDENTGRADEMENU() {
        System.out.println("\n========================================");
        System.out.println("    STUDENT GRADE PROCESSOR MENU");
        System.out.println("========================================");
        System.out.println("1.  Test Validation Functions");
        System.out.println("2.  Calculate Class Average");
        System.out.println("3.  Get Letter Grade for a Student");
        System.out.println("4.  Calculate Weighted Average");
        System.out.println("5.  Count Passing Students");
        System.out.println("6.  Format a Student Name");
        System.out.println("7.  Get Performance Level");
        System.out.println("8.  Find Student by Name");
        System.out.println("9.  Find Top Student");
        System.out.println("10. Find Highest and Lowest Grades");
        System.out.println("11. Get Failing Students List");
        System.out.println("12. Display Single Student Record");
        System.out.println("13. Display Full Class Report");
        System.out.println("14. Display Top 3 Performers");
        System.out.println("0.  Exit");
        System.out.print("Enter your choice: ");
    }
    boolean isValidGrade(double grade){
        int idx=0;
            while(grade != grades[idx]){
                System.out.println(grade + "Grade not found");
                return false;
            }
            System.out.println(grade + "Valid Grade");
            return true;
    }
    boolean isValidName(String name){
        int idx=0;
        while(name != names[idx]){
            System.out.println(name + "Grade not found");
            return false;
        }
        System.out.println(name + "Valid Grade");
        return true;
    }
    boolean isPassingGrade(double grade){
        int idx=0;
        while(grade == grades[idx]) {
            if (grade < 60) {
                System.out.println("Student Name: " + names[idx] + "Student Grade : " + grade + "Status fail");
                return false;
            }
            else{
                System.out.println("Student Name: " + names[idx] + "Student Grade : " + grade + "Status Pass");
                return true;
            }
        }
       return false;
    }
    double calculateAverage(double []grades, int studentCount){
        double sum=0;
        for(int i =0;i<studentCount;i++){
           sum+=grades[i];

        }
       return sum/studentCount;

    }

    // A (90–100), B (80–89), C (70–79), D (60–69), F (0–59)

     char getLetterGrade(int index){
       if(grades[index]>=90 && grades[index]<=100){
           return 'A';
       }
       else if(grades[index]>=80 && grades[index]<=89){
           return 'B';
       }
       else if(grades[index]>=70 && grades[index]<=79){
           return 'C';
       }
       else if(grades[index]>=60 && grades[index]<=69){
           return 'D';
       }
        else {
            return 'F';
       }
     }

     double  calculateWeightedAverage(double e1,double e2,double fin){
        return (e1*0.3 + e2*0.3 + fin*0.4) ;
     }
    int countPassingStudents() {
        int count = 0;
        for (int idx = 0; idx < 5; idx++) {
            if (grades[idx] >= 60) {
                count++;
            }
        }
        return count;
    }

    String formatStudentName(String name) {
        if (name == null || name.isEmpty()) {
            return name;
        }

        char[] namechar = name.toCharArray();
        boolean capitalizeNext = true;

        for (int i = 0; i < namechar.length; i++) {
            if (Character.isWhitespace(namechar[i])) {
                capitalizeNext = true;
            } else if (capitalizeNext) {
                namechar[i] = Character.toUpperCase(namechar[i]);
                capitalizeNext = false;
            } else {
                namechar[i] = Character.toLowerCase(namechar[i]);
            }
        }

        return new String(namechar);
    }

    //"Excellent" (≥90), "Good" (≥80), "Satisfactory" (≥70), "Needs Improvement" (≥60), "Failing" (<60).


    String getPerformanceLevel(int index){
        if(grades[index]>=90 && grades[index]<=100){
             return "Excellent";
        }
        else if(grades[index]>=80 && grades[index]<=89){
             return  "Good";
        }
        else if(grades[index]>=70 && grades[index]<=79) {
             return "Satisfactory";
        }
        else if(grades[index]>=60 && grades[index]<=69){
            return "Needs Improvement";
        }
        else {
            return "Failing";
        }
    }
    int findStudentByName(String StudentName){
        for(int i =0;i<studentCount;i++){
            if (StudentName == names[i]) {return i;}
            break;
        }

        return -1;
    }

    int findTopStudent(){
        int top = 0 ;
        for(int i =1;i<studentCount;i++){
            if ( grades[i] > grades[top]) {
                top=i;
            }
        }
        return top;
    }

    double findHighestGrade(){
        int top = 0 ;
        for(int i =1;i<studentCount;i++){
            if ( grades[i] > grades[top]) {
                top=i;
            }
        }
        return grades[top];
    }

    double findLowestGrade(){
        int top = 0 ;
        for(int i =1;i<studentCount;i++){
            if ( grades[i] < grades[top]) {
                top=i;
            }
        }
        return grades[top];
    }

    String[] getFailingStudents(){
        int failcount=0;

        for(int i =0;i<studentCount;i++){
            if (!isPassingGrade(grades[i])){
                failcount++;}
        }

        String [] failing =new String [failcount];

        for(int i =0;i<studentCount;i++){
                if (!isPassingGrade(grades[i])){
                    failing[i]=names[i];
                }
        }

        System.out.println("Number of failing Studet: " + failcount );
        return failing;
    }

    void displayStudentRecord(int index) {

        System.out.println("\n===== Student Record =====");

        System.out.println("Name: " + names[index]);
        System.out.println("Grade: " + grades[index]);
        System.out.println("Letter: " +
                getLetterGrade(index));

        System.out.println("Performance: " +
                getPerformanceLevel(index));
    }

    void displayClassReport() {
        System.out.println("\n==================== CLASS REPORT ====================");

        System.out.printf("%-25s %-15s %-10s%n", "Student Name", "Grade", "Letter");
        System.out.println("======================================================");

        for (int i = 0; i < studentCount; i++) {
            System.out.printf("%-25s %-15.2f %-10s%n", names[i], grades[i], getLetterGrade(i));
        }

        System.out.println("======================================================");
    }

    void displayTopPerformers() {
        System.out.printf("%-25s %-15s %-10s%n", "Student Name", "Grade", "Letter");
        System.out.println("======================================================");

        // Sort student indices by their grades in descending order (highest first)
        Integer[] topIndices = IntStream.range(0, grades.length)
                .boxed()
                .sorted((a, b) -> Double.compare(grades[b], grades[a]))
                .limit(3)
                .toArray(Integer[]::new);

        for (int idx : topIndices) {
            System.out.printf("%-25s %-15.2f %-10s%n", names[idx], grades[idx], getLetterGrade(idx));
        }

        System.out.println("======================================================");
    }


