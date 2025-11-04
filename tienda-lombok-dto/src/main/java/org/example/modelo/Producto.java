package org.example.modelo;

import lombok.*;

@Setter
@Getter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Producto {
   private long id;
   private String nombre;
   private String categoria;
   private Double precio;

}
