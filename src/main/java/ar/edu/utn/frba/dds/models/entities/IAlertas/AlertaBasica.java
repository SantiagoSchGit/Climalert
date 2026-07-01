package ar.edu.utn.frba.dds.models.entities.IAlertas;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;

public class AlertaBasica implements IAlertas {

  @Override
  public boolean hayAlerta(DatosClimaticos datos) {
    return datos.getTemperatura() > 35 && datos.getHumedad() > 60;
  }
}
