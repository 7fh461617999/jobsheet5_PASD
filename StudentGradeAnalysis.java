public class StudentGradeAnalysis {
    public static void main(String[] args) {
        // Sample data based on the table
        int[] utsScores = {78, 85, 90, 76, 92, 88, 80, 82};
        int[] uasScores = {82, 88, 87, 79, 95, 85, 83, 84};
        
        // Find highest UTS (Divide and Conquer)
        int maxUTS = findMaxUTS(utsScores, 0, utsScores.length - 1);
        System.out.println("Highest UTS Score: " + maxUTS);
        
        // Find lowest UTS (Divide and Conquer)
        int minUTS = findMinUTS(utsScores, 0, utsScores.length - 1);
        System.out.println("Lowest UTS Score: " + minUTS);
        
        // Calculate average UAS (Brute Force)
        double avgUAS = averageUAS(uasScores);
        System.out.println("Average UAS Score: " + avgUAS);
    }
}