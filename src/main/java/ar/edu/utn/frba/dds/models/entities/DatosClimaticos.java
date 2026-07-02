package ar.edu.utn.frba.dds.models.entities;

import ar.edu.utn.frba.dds.models.DTO.WeatherAPIDTO;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DatosClimaticos {
  @Id
  private int id;
  private int humedad;
  private int temperatura;

  public static DatosClimaticos toDatosClimaticos(WeatherAPIDTO dto){
    return new DatosClimaticos(dto.getHumedad(), dto.getTemperatura());
  }
}
