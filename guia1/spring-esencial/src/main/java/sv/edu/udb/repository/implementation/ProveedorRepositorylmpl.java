package sv.edu.udb.repository.implementation;

import sv.edu.udb.repository.ProductoRepository;
import sv.edu.udb.repository.domain.Producto;
import java.util.random.RandomGenerator;

public class ProveedorRepositorylmpl implements ProductoRepository {

    @Override
    public Producto guardarProducto(final String nombre, final Double precio) {
        // Generamos un ID aleatorio y creamos el objeto Producto
        return new Producto(
                RandomGenerator.getDefault().nextInt(),
                nombre,
                precio
        );
    }
}