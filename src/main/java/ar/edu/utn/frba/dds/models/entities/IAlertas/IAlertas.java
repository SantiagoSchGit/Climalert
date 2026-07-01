package ar.edu.utn.frba.dds.models.entities.IAlertas;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;

public interface IAlertas {
  public boolean hayAlerta(DatosClimaticos datos);
}
