package run;

import config.JPAUtil;
import entities.Carrera;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import repository.dao.CarreraDao;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManager em = JPAUtil.getEntityManager();

//        Carrera carrera = new Carrera();
//        carrera.setNombre("Marketing");
//        carrera.setPrecio(150);

        CarreraDao dao = new CarreraDao(em);

        Carrera d = dao.buscarPorId(5L);

        d.setNombre("Diseño de Modas");
        d.setPrecio(175);

//        dao.eliminar(4L);

        dao.actualizar(d);

//        System.out.println(dao.guardar(carrera));

//        System.out.println(d);

        List<Carrera> carreras = dao.listar();
        for (Carrera c : carreras) {
            System.out.println(c);
        }
        System.out.println("==================================================");


    }
}
