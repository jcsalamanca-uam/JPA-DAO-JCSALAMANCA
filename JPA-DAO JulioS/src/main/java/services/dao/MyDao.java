package services.dao;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.PersistenceException;
import services.interfaces.ICRUD;
import util.JPAConexion;

public class MyDao implements ICRUD {

    @Override
    public <T> List<T> getAll(String nameQuery, Class<T> clazz) {
        EntityManager em = JPAConexion.getEntityManager();
        List<T> results = null;
        try {
            TypedQuery<T> query = em.createNamedQuery(nameQuery, clazz);
            results = query.getResultList();
        } catch (PersistenceException ex) {
            System.err.println("Error al obtener todos: " + ex.getMessage());
        } finally {
            em.close();
        }
        return results;
    }

    @Override
    public <T> void insert(T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        } catch (PersistenceException ex) {
            System.err.println("Error al insertar: " + ex.getMessage());
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    @Override
    public <T> void update(T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        } catch (PersistenceException ex) {
            System.err.println("Error al actualizar: " + ex.getMessage());
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    @Override
    public <T> void delete(T entity) {
        EntityManager em = JPAConexion.getEntityManager();
        try {
            em.getTransaction().begin();
            T managedEntity = em.merge(entity);
            em.remove(managedEntity);
            em.getTransaction().commit();
        } catch (PersistenceException ex) {
            System.err.println("Error al eliminar: " + ex.getMessage());
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    @Override
    public <T> T findById(Long id, Class<T> clazz) {
        EntityManager em = JPAConexion.getEntityManager();
        T entity = null;
        try {
            entity = em.find(clazz, id);
        } catch (PersistenceException ex) {
            System.err.println("Error al buscar por ID: " + ex.getMessage());
        } finally {
            em.close();
        }
        return entity;
    }
}
