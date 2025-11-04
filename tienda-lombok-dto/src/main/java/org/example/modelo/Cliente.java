package org.example.modelo;
import lombok.*;

import java.util.List;

@Setter
@Getter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private List<Pedido> pedidos;
}
