package org.example.mapper;
import  org.example.dto.PedidoDTO;
import  org.example.dto.ProductoDTO;
import  org.example.modelo.Pedido;
import  org.example.modelo.Producto;
import java.util.stream.Collectors;

public class MapperUtil {

    public static ProductoDTO toProductoDTO(Producto producto) {
        // Usa el Builder generado por Lombok
        return ProductoDTO.builder()
                .nombre(producto.getNombre())
                .precio(producto.getPrecio())
                .build();
    }

    public static PedidoDTO toPedidoDTO(Pedido pedido) {
        // Usa el Builder generado por Lombok
        return PedidoDTO.builder()
                .id(pedido.getId())
                .clienteNombre(pedido.getCliente().getNombre())
                .productos(pedido.getProductos().stream()
                        .map(MapperUtil::toProductoDTO)
                        .collect(Collectors.toList()))
                .total(pedido.getTotal())
                .fechaPedido(FuncionApp.getFechaString(pedido.getFecha()))
                .build();
    }
}