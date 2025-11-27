package com.parqueadero.crud.service;

import com.parqueadero.crud.entity.Vehiculo;
import com.parqueadero.crud.repository.VehiculoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;

    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @Override
    public Vehiculo registrarIngreso(Vehiculo vehiculo) {
        vehiculo.setHoraEntrada(LocalDateTime.now());
        vehiculo.setActivo(true);
        vehiculo.setHoraSalida(null);
        return vehiculoRepository.save(vehiculo);
    }

    @Override
    public Vehiculo actualizarVehiculo(Long id, Vehiculo vehiculoActualizado) {
        return vehiculoRepository.findById(id)
                .map(v -> {
                    v.setPlaca(vehiculoActualizado.getPlaca());
                    v.setMarca(vehiculoActualizado.getMarca());
                    v.setModelo(vehiculoActualizado.getModelo());
                    v.setTipoVehiculo(vehiculoActualizado.getTipoVehiculo());
                    return vehiculoRepository.save(v);
                })
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con id: " + id));
    }

    @Override
    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.findAll();
    }

    @Override
    public Optional<Vehiculo> buscarPorId(Long id) {
        return vehiculoRepository.findById(id);
    }

    @Override
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa);
    }

    @Override
    public void eliminarVehiculo(Long id) {
        vehiculoRepository.deleteById(id);
    }

    @Override
    public Vehiculo registrarSalida(Long id) {
        return vehiculoRepository.findById(id)
                .map(v -> {
                    v.setHoraSalida(LocalDateTime.now());
                    v.setActivo(false);
                    return vehiculoRepository.save(v);
                })
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con id: " + id));
    }
}
