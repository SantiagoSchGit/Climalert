package ar.edu.utn.frba.dds.repos;

import ar.edu.utn.frba.dds.models.entities.DatosClimaticos;

import java.util.Optional;

public interface IRepositryClima {

  void save(DatosClimaticos datosAGuardar);
  Optional<DatosClimaticos> getById(Integer id);
  Optional<DatosClimaticos> getLast();
}
