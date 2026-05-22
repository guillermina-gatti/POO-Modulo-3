public class Gato extends Animal implements Domesticable {
    private int cantidadDePresas;

    public Gato(String nombre, int edad, int codigo, double peso, String raza, String comida, int cantidadDePresas) {
        super(nombre, edad, codigo, peso, raza, comida);
        this.cantidadDePresas = cantidadDePresas;
    }

    public void cazar(){
        System.out.println("Gato cazando...");
    }

    public void ronronear(){
        System.out.println("¡Prrrr-prrrr-prrrr!");
    }

    @Override
    public void comer() {
        System.out.println("El gato esta comiendo");
    }

    @Override
    public void comer(String alimentoBalanceado) {
        System.out.println("Comiendo "+alimentoBalanceado);
    }

    //    @Override  NO PUEDO SOBRESCRIBIRLO PORQUE LA CLASE PADRE TIENE EL METODO UN FINAL.
//    public void dormir(){
//
//    }

    @Override
    public void sonidoCaracteristico() {
        System.out.println("Miau!");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Gato)) return false;
        return super.equals(o) && this.cantidadDePresas == ((Gato) o).cantidadDePresas;
    }

    @Override
    public String toString() {
        return "Gato {" +
                "datosGenerales=" + super.toString() +
                ", cantidadDePresas=" + cantidadDePresas +
                '}'+"\n";
    }

    @Override
    public void domesticar(String comida) {
        System.out.println("Atacar al humano");
    }

    public int getCantidadDePresas() {
        return cantidadDePresas;
    }

    public void setCantidadDePresas(int cantidadDePresas) {
        this.cantidadDePresas = cantidadDePresas;
    }

}