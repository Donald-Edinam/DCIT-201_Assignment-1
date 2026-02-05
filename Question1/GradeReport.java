public class GradeReport {

    // Helpepr method to validate score
    public static boolean validateScore(double score){
        return score >= 0 && score <= 100;
    }

    // Helper method to calculate letter grade
    public static char calculateLetterGrade(double score){
        if(score >= 80){
            return 'A';
        } else if(score >= 70){
            return 'B'  ;
        } else if(score >= 60){
            return 'C';
        } else if(score >= 50){
            return 'D';
        } else {
            return 'F';
        }
    }
    
    // Helper method to display performance message
    public static char displayPerformanceMessage(char grade){
        char message;
        switch(grade){
            case 'A':
                message = 'A';
                break;
            case 'B':
                message = 'B';
                break;
            case 'C':
                message = 'C';
                break;
            case 'D':
                message = 'D';
                break;
            default:
                message = 'F';
        }
    System.out.println("Performance message for grade " + grade);
        return message;
    }

    public static void executeGradeReport(double score){
        if(!validateScore(score)){
            System.out.println("Invalid score");
            return;
        }

        char userGrade = calculateLetterGrade(score);
        char message = displayPerformanceMessage(userGrade);

        System.out.println("Grade message: " + message  + " for score: " + score);
    }
}
