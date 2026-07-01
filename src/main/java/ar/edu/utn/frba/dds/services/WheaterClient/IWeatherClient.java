package ar.edu.utn.frba.dds.services.WheaterClient;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;

public interface IWeatherClient {
  DatosClimaticos obtenerClimaActual();
}
