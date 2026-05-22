public class Caballo extends Animal implements Domesticable{
    private String color;

    public Caballo(String nombre, int edad, int codigo, double peso, String raza, String comida, String color) {
        super(nombre, edad, codigo, peso, raza, comida);
        this.color = color;
    }

    public void cabalgar(){
        System.out.println("Cabalgando");
    }

    @Override
    public void comer(String alimentoBalanceado){
        System.out.println("Los caballos "+ alimentoBalanceado);
    }

    @Override
    public void sonidoCaracteristico(){
        System.out.println("Iiiiihhh!");
    }

    @Override
    public void domesticar(String comida) {
        System.out.println("Atacar al humano - caballo");
    }

    @Override
    public String toString() {
        return "Caballo {" +
                "datosGenerales=" + super.toString() +
                ", color='" + color + '\'' +
                '}'+"\n";
    }
    public void setColorPelaje(String color) {
        this.color = color;
    }

    public String getColorPelaje() {
        return color;
    }

}
