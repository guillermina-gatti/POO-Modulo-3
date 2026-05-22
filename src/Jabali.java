public class Jabali extends Animal {
    //No tiene atributos

    public Jabali(String nombre, int edad, int codigo, double peso, String comida) {
        super(nombre, edad, codigo, peso, comida);
    }

    @Override
    public void comer(String comidaBalanceada) {
        System.out.println("Comiendo "+comidaBalanceada);
    }

    @Override
    public void sonidoCaracteristico() {
        System.out.println("¡Uff!¡Ggggrrruuufff!");
    }

    @Override
    public String toString() {
        return "Jabali {" +
                "datosGenerales=" + super.toString() +
                '}'+"\n";
    }
}
