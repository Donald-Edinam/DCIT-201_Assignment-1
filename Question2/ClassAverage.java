package Question2;

public class ClassAverage {
    
    public static double calculateClassAverage(double score1, double score2){
        double total = score1 + score2;
        return total / 2;
    }

    public static double calculateClassAverage(double score1, double score2, double score3){
        double total = score1 + score2 + score3;
        return total / 3;
    }
 
    public static double calculateClassAverage(double[] scores){
     double total = 0;
     for(double score : scores){
         total += score;
     }
     return total / scores.length;
 }                                                 
}
