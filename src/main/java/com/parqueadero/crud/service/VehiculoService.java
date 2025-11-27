package com.parqueadero.crud.service;

import com.parqueadero.crud.entity.Vehiculo;

import java.util.List;
import java.util.Optional;

public interface VehiculoService {

    Vehiculo registrarIngreso(Vehiculo vehiculo);

    Vehiculo actualizarVehiculo(Long id, Vehiculo vehiculo);

    List<Vehiculo> listarTodos();

    Optional<Vehiculo> buscarPorId(Long id);

    Optional<Vehiculo> buscarPorPlaca(String placa);

    void eliminarVehiculo(Long id);

    Vehiculo registrarSalida(Long id);
}
