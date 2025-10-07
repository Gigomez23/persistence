package repository.dao;

import entities.Estudiante;
import jakarta.persistence.EntityManager;
import repository.IEstudiante;

import java.util.List;

public class EstudianteDao implements IEstudiante {
    private final EntityManager em;

    public EstudianteDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        if(estudiante.getId()==null){
            em.getTransaction().begin();
            em.persist(estudiante);
            em.getTransaction().commit();
            return estudiante;
        }
        return em.merge(estudiante);
    }

    @Override
    public Estudiante buscarPorId(Long id) {
        return em.find(Estudiante.class, id);
    }

    @Override
    public Estudiante eliminar(Long id) {
        Estudiante estudiante = buscarPorId(id);
        if (estudiante != null) {
            em.getTransaction().begin();
            em.remove(estudiante);
            em.getTransaction().commit();
        }
        return estudiante;
    }

    @Override
    public Estudiante actualizar(Estudiante estudiante) {
        if (estudiante.getId() != null) {
            em.getTransaction().begin();
            Estudiante actualizado = em.merge(estudiante);
            em.getTransaction().commit();
            return actualizado;
        }
        return null;
    }

    @Override
    public List<Estudiante> listar() {
        List<Estudiante> lista = em.createQuery("from Estudiante", Estudiante.class).getResultList();
        return lista;
    }
}
