package br.com.blueedr.busca;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class BuscaRepositoryJPA implements BuscaRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("blueedr-pu");
    private EntityManager em;

    public BuscaRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Busca> findAll() {
        return em.createQuery("from Busca").getResultList();
    }

    @Override
    public Optional<Busca> getById(Long id) {
        em.getTransaction().begin();
        Busca busca = em.find(Busca.class, id);
        em.getTransaction().commit();
        return busca != null ? Optional.of(busca) : Optional.empty() ;
    }

    @Override
    public Busca save(Busca busca) {
        em.getTransaction().begin();
        em.persist(busca);
        em.getTransaction().commit();
        return busca;
    }

    @Override
    public Busca update(Busca busca) {
        em.getTransaction().begin();
        busca = em.merge(busca);
        em.getTransaction().commit();
        return busca;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(Busca.class, id));
        em.getTransaction().commit();
    }
    
}
