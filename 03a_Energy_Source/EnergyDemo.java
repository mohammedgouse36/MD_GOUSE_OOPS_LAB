abstract class EnergySource { abstract void generate(); }
class SolarEnergy extends EnergySource { void generate() { System.out.println("Solar panel converts sunlight into electricity."); } }
class WindEnergy extends EnergySource { void generate() { System.out.println("Wind turbine converts wind energy into electricity."); } }
public class EnergyDemo {
    public static void main(String[] args) {
        EnergySource source;
        source = new SolarEnergy(); source.generate();
        source = new WindEnergy(); source.generate();
    }
}
