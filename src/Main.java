import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {
        Animal animal1=  new Perro("Momo", 1, 111, 11, "caniche", "huesos",1, "pelota");
        Animal animal2= new Perro("Soda", 1, 111, 11, "caniche", "huesos",1, "pelota");
        Animal animal3= new Gato("Mimi", 1, 111, 11, "calleConVereda", "huesos",1);

//        listaDeAnimales.add(animal1);
//        listaDeAnimales.add(animal2);
//        listaDeAnimales.add(animal3);

        //polimorfismo del perro a gato
        animal1 = new Gato("Momo", 2, 112, 4, "gatolindo", "atun", 0);
        animal2= new Gato("Purin", 3, 110, 3, "gatoLindo2", "pollo", 2);

        //listaDeAnimales.clear();
//        listaDeAnimales.add(animal1);
//        listaDeAnimales.add(animal2);
//        listaDeAnimales.add(animal3);

        //Lista
//        List<Animal> listaDeAnimales = new ArrayList<>(Arrays.asList(animal1, animal2, animal3));
//
//        //collections.sort
//        Collections.sort(listaDeAnimales);
//
//        System.out.println(listaDeAnimales);

        //casting para poder usar los metodos de otra clase
//        int cantidadPresas= ((Gato) animal1).getCantidadDePresas();
//        System.out.println("Cantidad de presas del michi: "+ cantidadPresas);
//
//        int cantidadPresas2= ((Gato) animal2).getCantidadDePresas();
//        System.out.println("Cantidad de presas del michi: "+ cantidadPresas2);

        //Animal animal4= new Animal();
        //'Animal' is abstract; cannot be instantiated

       // ((Gato)animal2).domesticar("Atun");
        //System.out.println(listaDeAnimales);

        Duenio duenio1= new Duenio("Juan", 123 );


        duenio1.adiestrar((Gato)animal3);
        duenio1.agregarAlaLista(animal1);
        duenio1.agregarAlaLista(animal2);
        duenio1.agregarAlaLista(animal3);
        //No te va a aparecer cuando lo ejecutes
        duenio1.agregarAlaLista(animal3);

        //System.out.println(duenio1.getListaAnimales());

        duenio1.consultarDatos("Mimi", animal3.getClass());

        duenio1.eliminarDeLaLista(animal1);

//        System.out.println(duenio1.getListaAnimales());

        Perro perro1= new Perro("Manu", 1,101, 4, "calleConVereda", "Pollito", 1, "Oso");
        Perro perro2= new Perro("Pipa", 12,202, 8, "calleConVereda", "Pollito", 2, "Pelota");

        Animal vibora= new Vibora("Pan", 1,125, 1, "Ratas", 2, true);

        Jabali jabali= new Jabali("Bob", 2, 303, 12, "Lombrices");

        Animal caballo= new Caballo("Lus", 4, 207, 16, "calleVereda","Manzana", "Marron");

        //Perro
//        System.out.println(perro1.equals(perro2));
//        System.out.println(perro1.getRaza());
        perro2.sonidoCaracteristico();
//        System.out.println(perro2.getNumeroCucha());
//        System.out.println(perro2.obtenerJugueteFavorito());
        perro1.dormir();
        perro1.domesticar("Hueso");

        //Vibora
        vibora.sonidoCaracteristico();
//        System.out.println(vibora.getNombre());
        vibora.comer();
        vibora.dormir();
        vibora.sonidoCaracteristico();
        Vibora vibora1 = ((Vibora) vibora);
//        System.out.println("Longitud de la vibora: "+vibora1.getLongitud());
        vibora1.setLongitud(12);
//        System.out.println("Longitud de la vibora: "+vibora1.getLongitud());
//        System.out.println("La vibora es venenosa?: "+vibora1.getEsVenenosa());

        //Jabali
        jabali.sonidoCaracteristico();
        jabali.comer();
        jabali.dormir();

        //Caballo
//        System.out.println(caballo.getNombre());
//        System.out.println(caballo.getRaza());
        caballo.sonidoCaracteristico();
        caballo.dormir();
        Caballo caballo1= (Caballo) caballo;
//        System.out.println(caballo1.getColorPelaje());
        caballo1.cabalgar();
        caballo1.domesticar("Manzanas");

        Duenio duenio2= new Duenio("Julia", 123546789);

        duenio2.agregarAlaLista(perro1);
        duenio2.agregarAlaLista(perro2);
        duenio2.agregarAlaLista(caballo);
        duenio2.agregarAlaLista(vibora);
        duenio2.agregarAlaLista(jabali);

//        System.out.println(duenio2.getListaAnimales());
        duenio2.consultarDatos("Manu",perro1.getClass());
        duenio2.adiestrar(caballo1);
        duenio2.eliminarDeLaLista(vibora);

//        System.out.println(duenio2.getListaAnimales());

        //CLASE 28 Y 29

        // Una lista de productos irrepetibles.
        Set<ProductosIrrepetibles> listaProductos = new HashSet<>();

        ProductosIrrepetibles producto1 = new ProductosIrrepetibles(101, "Alimento", 4500);
        ProductosIrrepetibles producto2 = new ProductosIrrepetibles(102, "Shampoo", 1800);
        ProductosIrrepetibles producto3 = new ProductosIrrepetibles(101, "Alimento", 4500);

        listaProductos.add(producto1);
        listaProductos.add(producto2);
        listaProductos.add(producto3);

        listaProductos.forEach(producto -> System.out.println(producto));

        // Una lista de dueños identificados por su id, que pueda buscarse forma eficiente por esa propiedad de forma inequívoca.
        Map<Integer, Duenio> mapaDuenios = new HashMap<>();
        Duenio duenio3 = new Duenio("Carlos", 123456787);

        mapaDuenios.put(duenio2.getDni(), duenio2);
        mapaDuenios.put(duenio3.getDni(), duenio3);
        mapaDuenios.putIfAbsent(duenio2.getDni(), duenio3);

        int dniBuscado = 123456787;
        Duenio duenioBuscado = mapaDuenios.get(dniBuscado);
        System.out.println("Duenio encontrado: " + duenioBuscado);

        // Crear una lista de Animales y ordenarla.
        List<Animal> listaNuevaDeAnimales = new ArrayList<>(Arrays.asList(perro1, perro2, jabali));
        Collections.sort(listaNuevaDeAnimales);
        System.out.println(listaNuevaDeAnimales);

    // Actualizar un 5% los precios de los productos.
        for (ProductosIrrepetibles producto : listaProductos) {
            double precioActual= producto.getPrecio();
            double aumento= (precioActual * 5) / 100;
            double precioNuevo= precioActual + aumento;
            producto.setPrecio(precioNuevo);
        }
        System.out.println("Productos con el aumento del 5%" + listaProductos);

        // Es necesario recorrer la lista de dueños para visualizar los nombres.
        mapaDuenios.forEach((k, v) -> {
            Duenio d = mapaDuenios.get(k);
            System.out.println("Nombre duenio: " + d.getNombre());
        });

        // Consultar si la colección de dueños tiene a alguien en particular.
        if (mapaDuenios.containsKey(123546789)) {
            System.out.println("Existe duenio");
        } else {
            System.out.println("No existe duenio");
        }

        // Eliminar los productos que cumplan cierta condición.
        listaProductos.removeIf(producto -> producto.getPrecio() < 2000.0);
        System.out.println("Lista de precios menores a 2000: " + listaProductos);

        // Filtrar por una condición la lista de animales y crear una nueva lista a partir de ello.
        Stream<Animal> animalesFiltroEdad = listaNuevaDeAnimales.stream().filter(animal -> animal.getEdad() == 1);
        List<Animal> filtroPorEdad = animalesFiltroEdad.toList();
        System.out.println("Animales de un anio: " + filtroPorEdad);
    }
}