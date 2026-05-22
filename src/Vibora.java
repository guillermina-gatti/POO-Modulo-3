public class Vibora extends Animal{
    private boolean esVenenosa;
    private double longitud;

    public Vibora(String nombre, int edad, int codigo, double peso, String comida, double longitud, boolean esVenenosa) {
        super(nombre, edad, codigo, peso, comida);
        this.longitud = longitud;
        this.esVenenosa = esVenenosa;
    }

    @Override
    public void comer(String comidaBalanceada) {
        System.out.println("Comiendo "+comidaBalanceada);
    }

    @Override
    public void sonidoCaracteristico() {
        System.out.println("¡Ssssssssss! ¡Ssssss!");
    }

    @Override
    public String toString() {
        return "Vibora {" +
                "datosGenerales=" + super.toString() +
                ", longitud=" + longitud + " metros" +
                ", esVenenosa=" + esVenenosa +
                '}'+"\n";
    }

    public boolean getEsVenenosa(){
        return this.esVenenosa;
    }

    public double getLongitud() {
        return this.longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }
}
