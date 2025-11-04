package org.example.modelo;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {
    private Long id;
    private Cliente cliente;
    private List<Producto> productos;
    private LocalDate fecha;
    private Double total;

}
