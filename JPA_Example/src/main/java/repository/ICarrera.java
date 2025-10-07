package repository;

import entities.Carrera;

import java.util.List;

public interface ICarrera {
    Carrera guardar(Carrera carrera);
    Carrera buscarPorId(Long id);
    Carrera eliminar(Long id);
    Carrera actualizar(Carrera carrera);
    List<Carrera> listar();
}

