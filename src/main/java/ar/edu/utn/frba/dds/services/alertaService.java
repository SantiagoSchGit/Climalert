package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;
import ar.edu.utn.frba.dds.models.entities.IAlertas.IAlertas;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class alertaService {
  private List<IAlertas> calculadorasDeAlertas;
  private int idUltimoDato;

  public boolean hayAlerta(DatosClimaticos datos){
    if(datos.getId() == idUltimoDato)
      return false;
    idUltimoDato = datos.getId();
    return calculadorasDeAlertas.stream().anyMatch(c -> c.hayAlerta(datos));
  }
}
