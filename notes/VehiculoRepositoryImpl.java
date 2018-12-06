/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pe.edu.cibertec.carleasing.model.repository.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import pe.edu.cibertec.carleasing.model.entity.Vehiculo;
import pe.edu.cibertec.carleasing.model.repository.VehiculoRepository;

/**
 *
 * @author Java-VS
 */
public class VehiculoRepositoryImpl
    implements VehiculoRepository {

    static final AtomicInteger semilla = new AtomicInteger(1);
    static final Map<Integer, Vehiculo> mapaVehiculos = Collections.synchronizedMap(new LinkedHashMap<>());

    static {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setId(1);
        vehiculo.setMarca("NISSAN");
        vehiculo.setModelo("SENTRA");
        vehiculo.setAnio(2010);
        vehiculo.setDescripcion("Bonito carro");
        vehiculo.setInicioDisponibilidad(new Date());
        
        mapaVehiculos.put(vehiculo.getId(), vehiculo);
    }

    @Override
    public List<Vehiculo> getVehiculos(int from, int to) {
        List<Vehiculo> vehiculoList = new ArrayList<>(mapaVehiculos.values());
        if (vehiculoList.size() > to) {
            if (vehiculoList.size() > from) {
                vehiculoList = vehiculoList.subList(from, to);
            } else {
                vehiculoList = Collections.<Vehiculo>emptyList();
            }
        } else {
            vehiculoList = vehiculoList.subList(from, vehiculoList.size());
        }
        return vehiculoList;
    }

    @Override
    public void guardar(Vehiculo vehiculo) {
        vehiculo.setId(semilla.incrementAndGet());
        mapaVehiculos.put(vehiculo.getId(), vehiculo);
    }
}
