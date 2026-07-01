package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AlertaClimaticaDetectadaEvent {
  private final DatosClimaticos datos;
}
