import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Producto p1 = new Producto("A01", "Coca Cola", "Proveedor A", 3200.0);
        Producto p2 = new Producto("B07", "Papas Fritas", "Proveedor B", 5000.0);

        ProductoRecord pr1 = new ProductoRecord(p1.getCodigo(), p1.getNombre(), p1.getPrecio());
        ProductoRecord pr2 = new ProductoRecord(p2.getCodigo(), p2.getNombre(), p2.getPrecio());

        List<ProductoRecord> listaRecords = new ArrayList<>();
        listaRecords.add(pr1);
        listaRecords.add(pr2);

        System.out.println("Lista de ProductoRecord:");
        for (ProductoRecord pr : listaRecords) {
            System.out.println(pr);
        }
    }
}
