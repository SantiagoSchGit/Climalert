package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;
import ar.edu.utn.frba.dds.models.entities.IAlertas.IAlertas;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class alertaService {
  private List<IAlertas> calculadorasDeAlertas;

  public boolean hayAlerta(DatosClimaticos datos){
    return calculadorasDeAlertas.stream().anyMatch(c -> c.hayAlerta(datos));
  }
}
