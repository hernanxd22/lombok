package org.example.data;

import org.example.modelo.Cliente;
import org.example.modelo.Pedido;
import org.example.modelo.Producto;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PedidoRepository {

    private static final List<Pedido> PEDIDOS_DB;

    static {
        Cliente cliente1 = Cliente.builder().id(1L).nombre("Ana García").email("ana@example.com").build();
        Cliente cliente2 = Cliente.builder().id(2L).nombre("Luis Pérez").email("luis@example.com").build();

        Producto p1 = Producto.builder().id(101L).nombre("Laptop 15").precio(999.99).categoria("Electrónica").build();
        Producto p2 = Producto.builder().id(102L).nombre("Mouse Inalámbrico").precio(25.50).categoria("Electrónica").build();
        Producto p3 = Producto.builder().id(103L).nombre("Libro Java").precio(45.00).categoria("Libros").build();

        Pedido pedido1 = Pedido.builder()
                .id(1L)
                .cliente(cliente1)
                .productos(Arrays.asList(p1, p2))
                .fecha(LocalDate.of(2025, 10, 10))
                .total(p1.getPrecio() + p2.getPrecio()) // 1025.49
                .build();

        Pedido pedido2 = Pedido.builder()
                .id(2L)
                .cliente(cliente2)
                .productos(Arrays.asList(p3))
                .fecha(LocalDate.of(2025, 10, 12))
                .total(p3.getPrecio()) // 45.00
                .build();

        PEDIDOS_DB = Arrays.asList(pedido1, pedido2);
    }

    public List<Pedido> findAll() {
        return PEDIDOS_DB;
    }

    public Optional<Pedido> findById(Long id) {
        return PEDIDOS_DB.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
}
