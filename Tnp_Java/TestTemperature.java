public class TestTemperature {
    public static void main(String[] args) {
        TemperatureConverter tConverter = new TemperatureConverter();
        double feh = tConverter.cToF(32);
        System.out.println("feh : " + feh);
        
        double cel = tConverter.fToC(98);
        System.out.println("cel : " + cel);
    }
    
}
