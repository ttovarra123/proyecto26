
package controlador;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;
// Clase GestorProductos
public class GestorProductos {
    private List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto p) {
        productos.add(p);
        System.out.println("Producto agregado correctamente.");
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        productos.forEach(System.out::println);
    }

    public Producto buscarPorId(int id) {
        for (Producto p : productos)
            if (p.getId() == id) return p;
        return null;
    }

    public void eliminarProducto(int id) {
        Producto p = buscarPorId(id);
        if (p != null) {
            productos.remove(p);
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}