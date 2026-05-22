public class Perro extends Animal implements Domesticable{
    private int numeroCucha;
    private String jugueteFavorito;

    public Perro(String nombre, int edad, int codigo, double peso, String raza, String comida, int numeroCucha, String jugueteFavorito) {
        super(nombre, edad, codigo, peso, raza, comida);
        this.numeroCucha = numeroCucha;
        this.jugueteFavorito = jugueteFavorito;
    }

    public void pastorean(){
        System.out.println("El perro esta pastoreando");
    }

    @Override
    public void comer(String alimentoBalanceado){
        System.out.println("Comiendo "+alimentoBalanceado);
    }

    @Override
    public void sonidoCaracteristico(){
        System.out.println("Woof, woof");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Perro)) return false;
        return super.equals(o) && this.numeroCucha == ((Perro) o).numeroCucha;
    }

    @Override
    public String toString() {
        return "Perro {" +
                "datosGenerales=" + super.toString() +
                ", juguete='" + jugueteFavorito + '\'' +
                ", numeroCucha=" + numeroCucha +
                '}'+"\n";
    }

    public int getNumeroCucha() {
        return numeroCucha;
    }

    public String obtenerJugueteFavorito() {
        return "El juguete favorito de " + getNombre() + " es: " + this.jugueteFavorito;
    }

    @Override
    public void domesticar(String comida) {
        System.out.println("Domesticando al perro");
    }
}
