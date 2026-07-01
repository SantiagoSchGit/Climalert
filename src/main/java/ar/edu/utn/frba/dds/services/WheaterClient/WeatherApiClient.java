package ar.edu.utn.frba.dds.services.WheaterClient;

import ar.edu.utn.frba.dds.models.DTO.WeatherAPIDTO;
import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@AllArgsConstructor
public class WeatherApiClient implements IWeatherClient {

  @Value("${weather.api.url}")
  private String url;

  @Value("${weather.api.key}")
  private String apiKey;

  @Value("${weather.api.location}")
  private String location;


  private final WebClient webClient;

  @Override
  public DatosClimaticos obtenerClimaActual() {
    WeatherAPIDTO dto = webClient.get()
        .uri(url + "/current.json?key={key}&q={location}", apiKey, location)
        .retrieve()
        .bodyToMono(WeatherAPIDTO.class)
        .block();

    return DatosClimaticos.toDatosClimaticos(dto);
  }
}