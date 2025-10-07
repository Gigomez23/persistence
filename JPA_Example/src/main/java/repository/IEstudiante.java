package repository;

import entities.Estudiante;

import java.util.List;

public interface IEstudiante {

    public Estudiante guardar(Estudiante estudiante);
    public Estudiante buscarPorId(Long id);
    public Estudiante eliminar(Long id);
    public Estudiante actualizar(Estudiante estudiante);
    public List<Estudiante> listar();
}
