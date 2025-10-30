/**
 * FertilizerAdvisorySystem_24RP01265
 * Processes multiple SoilAnalysis samples and gives fertilizer advice.
 * Includes a summary report of all categories.
 */
public class FertilizerAdvisorySystem_24RP01265 {

    /**
     * processSample - prints analysis results for each SoilAnalysis object
     * and displays a summary report at the end.
     */
    public void processSample(SoilAnalysis[] samples) {
        System.out.println("========== FERTILIZER ADVISORY REPORT ==========");

        int balancedCount = 0;
        int deficientCount = 0;
        int excessCount = 0;
        int invalidCount = 0;

        for (SoilAnalysis s : samples) {
            System.out.println("-----------------------------------------------");
            System.out.println("Farmer ID: " + s.getFarmerId());
            System.out.println("District: " + s.getDistrictName());
            System.out.println("Crop Type: " + s.getCropType());
            System.out.println("Nutrient Levels (ppm): N=" + s.getNitrogenLevel() +
                    ", P=" + s.getPhosphorusLevel() +
                    ", K=" + s.getPotassiumLevel());

            try {
                String recommendation = s.calculateFertilizerNeeded();
                System.out.println("Balanced Soil? " + s.isBalanced());
                System.out.println("Recommendation: " + recommendation);

                // Count category
                if (s.isBalanced()) {
                    balancedCount++;
                } else if (recommendation.startsWith("DEFICIENT")) {
                    deficientCount++;
                } else if (recommendation.startsWith("EXCESS")) {
                    excessCount++;
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
                invalidCount++;
            }
        }

        // Summary section
        System.out.println("===============================================");
        System.out.println("SUMMARY REPORT");
        System.out.println("-----------------------------------------------");
        System.out.println("Balanced Samples:  " + balancedCount);
        System.out.println("Deficient Samples: " + deficientCount);
        System.out.println("===============================================");
    }

    /**
     * main method - creates sample data and runs processSample()
     */
    public static void main(String[] args) {
        // Create 5 diverse soil samples using your table data
        SoilAnalysis s1 = new SoilAnalysis("F001", "Kirehe", 50, 70, 80, "Maize");      // Balanced
        SoilAnalysis s2 = new SoilAnalysis("F002", "Bugesera", 10, 45, 60, "Rice");     // Deficient
        SoilAnalysis s3 = new SoilAnalysis("F003", "Nyagatare", 110, 90, 85, "Beans");  // Excess
        SoilAnalysis s4 = new SoilAnalysis("F004", "Gatsibo", -5, 40, 60, "Maize");     // Invalid
        SoilAnalysis s5 = new SoilAnalysis("F005", "Huye", 15, 15, 18, "Rice");         // Deficient (all below 20)

        // Store samples in an array
        SoilAnalysis[] samples = { s1, s2, s3, s4, s5 };

        // Create system object and process the samples
        FertilizerAdvisorySystem_24RP01265 system = new FertilizerAdvisorySystem_24RP01265();
        system.processSample(samples);
    }
}
