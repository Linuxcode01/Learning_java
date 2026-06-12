public class Implementation implements Question{
    public void cesciusToforenhiet(double celcious){
        double forenhit = (celcious * 1.8) + 32;
        System.out.println("forenhit " + forenhit);
    }

    public void forenhitTocelcious(double forenhit){
        double celcious = (forenhit - 32) / 1.8;
        System.out.println(celcious);
    }
    
    public static void main(String[] args) {
        Implementation implementation = new Implementation();
        implementation.cesciusToforenhiet(33);
        implementation.forenhitTocelcious(98);
    }
}
