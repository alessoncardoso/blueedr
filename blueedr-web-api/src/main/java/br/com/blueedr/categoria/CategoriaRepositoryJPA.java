package br.com.blueedr.categoria;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class CategoriaRepositoryJPA implements CategoriaRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("blueedr-pu");
    private EntityManager em;

    public CategoriaRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Categoria> findAll() {
        return em.createQuery("from Categoria").getResultList();
    }

    @Override
    public Optional<Categoria> getById(Long id) {
        em.getTransaction().begin();
        Categoria categoria = em.find(Categoria.class, id);
        em.getTransaction().commit();
        return categoria != null ? Optional.of(categoria) : Optional.empty() ;
    }

    @Override
    public Categoria save(Categoria categoria) {
        em.getTransaction().begin();
        em.persist(categoria);
        em.getTransaction().commit();
        return categoria;
    }

    @Override
    public Categoria update(Categoria categoria) {
        em.getTransaction().begin();
        categoria = em.merge(categoria);
        em.getTransaction().commit();
        return categoria;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(Categoria.class, id));
        em.getTransaction().commit();
    }
    
}
