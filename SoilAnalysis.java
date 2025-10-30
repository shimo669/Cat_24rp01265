import java.util.ArrayList;
import java.util.List;

/**
 * SoilAnalysis - holds soil nutrient readings for a farmer and provides
 * methods to check balance and compute fertilizer recommendations.
 */
public class SoilAnalysis {
    private String farmerId;
    private String districtName;
    private double nitrogenLevel;   // N (ppm)
    private double phosphorusLevel; // P (ppm)
    private double potassiumLevel;  // K (ppm)
    private String cropType;

    /**
     * Constructor - initializes all fields.
     *
     * @param farmerId        farmer identifier
     * @param districtName    district name
     * @param nitrogenLevel   nitrogen (ppm)
     * @param phosphorusLevel phosphorus (ppm)
     * @param potassiumLevel  potassium (ppm)
     * @param cropType        crop type
     */
    public SoilAnalysis(String farmerId, String districtName,
                        double nitrogenLevel, double phosphorusLevel,
                        double potassiumLevel, String cropType) {
        this.farmerId = farmerId;
        this.districtName = districtName;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
        this.cropType = cropType;
    }

    // --- Getters ---
    public String getFarmerId() {
        return farmerId;
    }

    public String getDistrictName() {
        return districtName;
    }

    public double getNitrogenLevel() {
        return nitrogenLevel;
    }

    public double getPhosphorusLevel() {
        return phosphorusLevel;
    }

    public double getPotassiumLevel() {
        return potassiumLevel;
    }

    public String getCropType() {
        return cropType;
    }

    /**
     * isBalanced - returns true if all three nutrients are between 20 and 100 ppm (inclusive).
     *
     * @return boolean
     */
    public boolean isBalanced() {
        return inRangeInclusive(nitrogenLevel, 20, 100)
                && inRangeInclusive(phosphorusLevel, 20, 100)
                && inRangeInclusive(potassiumLevel, 20, 100);
    }

    // helper
    private boolean inRangeInclusive(double value, double lower, double upper) {
        return value >= lower && value <= upper;
    }

    /**
     * calculateFertilizerNeeded - returns a recommendation string according to rules:
     *  - If any nutrient <= 0 -> throw IllegalArgumentException("Invalid nutrient reading")
     *  - If isBalanced() -> "OPTIMAL – Maintenance fertilizer only"
     *  - If any nutrient < 20 -> "DEFICIENT – High application needed for [names]"
     *  - If any nutrient > 100 -> "EXCESS – Reduce [names] application"
     *
     * Note: If both deficiency and excess exist across different nutrients, deficiency
     * is reported first (based on the requirement order).
     *
     * @return recommendation string
     */
    public String calculateFertilizerNeeded() {
        // Validate: any nutrient 0 or negative -> invalid
        if (nitrogenLevel <= 0 || phosphorusLevel <= 0 || potassiumLevel <= 0) {
            throw new IllegalArgumentException("Invalid nutrient reading");
        }

        // If fully balanced
        if (isBalanced()) {
            return "OPTIMAL – Maintenance fertilizer only";
        }

        // Check for deficiencies (below 20)
        List<String> deficient = new ArrayList<>();
        if (nitrogenLevel < 20) deficient.add("Nitrogen");
        if (phosphorusLevel < 20) deficient.add("Phosphorus");
        if (potassiumLevel < 20) deficient.add("Potassium");
        if (!deficient.isEmpty()) {
            return "DEFICIENT – High application needed for " + String.join(", ", deficient);
        }

        // Check for excesses (above 100)
        List<String> excess = new ArrayList<>();
        if (nitrogenLevel > 100) excess.add("Nitrogen");
        if (phosphorusLevel > 100) excess.add("Phosphorus");
        if (potassiumLevel > 100) excess.add("Potassium");
        if (!excess.isEmpty()) {
            return "EXCESS – Reduce " + String.join(", ", excess) + " application";
        }

        // Fallback (shouldn't happen with the rules above)
        return "Recommendation unavailable";
    }

    @Override
    public String toString() {
        return "SoilAnalysis{" +
                "farmerId='" + farmerId + '\'' +
                ", districtName='" + districtName + '\'' +
                ", N=" + nitrogenLevel +
                ", P=" + phosphorusLevel +
                ", K=" + potassiumLevel +
                ", cropType='" + cropType + '\'' +
                '}';
    }
}
