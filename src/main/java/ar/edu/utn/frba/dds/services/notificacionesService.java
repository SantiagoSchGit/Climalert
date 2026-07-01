package ar.edu.utn.frba.dds.services;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;
import ar.edu.utn.frba.dds.models.entities.EnvioMail.EnvioMailAdapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class notificacionesService {
  private final List<String> mailsAInformar;
  private final EnvioMailAdapter enviadorDeMails;

  public notificacionesService(@Value("${mail.recipients}") List<String> mailsAInformar, EnvioMailAdapter enviadorDeMails) {
    this.mailsAInformar = mailsAInformar;
    this.enviadorDeMails = enviadorDeMails;
  }

  @EventListener
  public void avisarDeAlerta(AlertaClimaticaDetectadaEvent event){
    for(String destinatario : mailsAInformar){
      enviadorDeMails.mandarMail(destinatario, mensajeDeAlerta(event.getDatos()));
    }
  }

  private String mensajeDeAlerta(DatosClimaticos datos) {
    return String.format("Hay una alerta con la temperatura: %.1f° y con la humedad %.1f%%",
        datos.getTemperatura(), datos.getHumedad());
  }
}
