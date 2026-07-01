package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;
import ar.edu.utn.frba.dds.repos.IRepositryClima;
import ar.edu.utn.frba.dds.services.WheaterClient.IWeatherClient;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Component
@AllArgsConstructor
public class climalertService {
  private final IRepositryClima repoDeClima;
  private final alertaService servicioDeAlerta;
  private final IWeatherClient clienteDelClima;
  private final ApplicationEventPublisher eventPublisher;

  @Scheduled(fixedDelayString = "${scheduler.weather.delay}")
  public void pullearDatosClimaticos() {
    try {
      DatosClimaticos datosAGuardar = clienteDelClima.obtenerClimaActual();
      repoDeClima.save(datosAGuardar);
    } catch (RestClientException e) {
      //excepcion
    } catch (Exception e) {
      //excepcion
    }
  }

  @Scheduled(fixedDelayString = "${scheduler.alert.delay}")
  public void calcularAlerta() {
    Optional<DatosClimaticos> ultimoDato = repoDeClima.getLast();

    if (ultimoDato.isEmpty())
      return;

    DatosClimaticos datos = ultimoDato.get();

    if (servicioDeAlerta.hayAlerta(datos)) {
      eventPublisher.publishEvent(new AlertaClimaticaDetectadaEvent(datos));
    }

  }
}

