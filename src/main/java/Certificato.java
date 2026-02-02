/**
 * La classe {@code Certificato} descrive le proprietà di un certificato ambientale
 * Gli attributi sono:
 *  * <ul>
 *  *     <li><b>LCA</b> => Life Cycle Assessment</li>
 *  *     <li><b>CarbonFT</b> => Carbon Footprint</li>
 *  *     <li><b>WaterFT</b> => Water Footprint</li>
 *  * </ul>
 */
public class Certificato {
    private float lca;
    private float carbonFT;
    private float waterFT;

    /**
     * Costruttore della classe {@code Certificato}
     * @param lca Life Cycle Assessment
     * @param carbon Carbon Footprint
     * @param water Water Footprint
     */
    public Certificato(float lca, float carbon, float water) {
        this.lca = lca;
        this.carbonFT = carbon;
        this.waterFT = water;
    }

    /* getters */
    public float getLca(){return lca;}
    public float getCarbonFT(){return carbonFT;}
    public float getWaterFT(){return waterFT;}

    /* setters */
    public void setLca(float lca){this.lca = lca;}
    public void setCarbonFt(float carbon){this.carbonFT = carbon;}
    public void setWaterFt(float water){this.waterFT = water;}

    @Override
    public String toString() {
        return "Certificato{" +
                "lca=" + lca +
                ", carbonFT=" + carbonFT +
                ", waterFT=" + waterFT +
                '}';
    }
}
