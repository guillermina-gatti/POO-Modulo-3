import java.util.HashSet;
import java.util.Set;

public class Duenio {
    private String nombre;
    private int dni;
    private Set<Animal> listaAnimales= new HashSet<>();

    public Duenio(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public Set<Animal> getListaAnimales() {
        return listaAnimales;
    }

    public void adiestrar(Domesticable animal){
        System.out.println("Animal domesticado: "+ animal);
    }

    public void agregarAlaLista(Animal animal) {
        if (animal == null ) {
            System.out.println("no es posible agregar un animal vacio");
        } else{
            listaAnimales.add(animal);
        }
    }

    public void eliminarDeLaLista(Animal animal){
        if (animal == null){
            System.out.println("No ingresas ningun animal");
        } else {
            listaAnimales.remove(animal);
        }
    }

    public void consultarDatos(String nombre, Class especie){
        if (nombre.isBlank()){
            System.out.println("Ingrese un dato valido para consultar");
        } else{
            //ESPECIE= LAS CLASES TIENEN NOMBRE DE ESPECIE
            for(Animal animal: listaAnimales){
                if(nombre.equals(animal.getNombre())&& especie == animal.getClass()){
                    System.out.println("Informacion completa del animal"+ animal);
                }
            }
        }
    }

    public int getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }
}