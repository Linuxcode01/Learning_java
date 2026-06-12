public class TemperatureConverter implements Temperature{
    public double cToF(double cel){
        double feh = (cel *1.8) + 32;
        return feh;
    }

    public double fToC(double feh){
        double cel = (feh  - 32) / 1.8; 
        return cel;
    }
    

}
