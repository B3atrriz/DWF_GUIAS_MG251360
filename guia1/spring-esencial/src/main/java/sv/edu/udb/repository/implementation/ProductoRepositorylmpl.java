package sv.edu.udb.repository.implementation;

import sv.edu.udb.repository.ProductoRepository;
import sv.edu.udb.repository.domain.Producto;
import java.util.random.RandomGenerator;

public class ProductoRepositorylmpl implements ProductoRepository {
    @Override
    public Producto guardarProducto(final String nombre, final Double precio) {
        return new Producto(RandomGenerator.getDefault().nextInt(), nombre, precio);
    }
}