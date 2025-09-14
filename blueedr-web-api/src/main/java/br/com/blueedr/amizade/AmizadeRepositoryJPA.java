package br.com.blueedr.amizade;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class AmizadeRepositoryJPA implements AmizadeRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("amizade-pu");
    private EntityManager em;

    public AmizadeRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Amizade> findAll() {
        return em.createQuery("from Amizade").getResultList();
    }

    @Override
    public Optional<Amizade> getById(Long id) {
        em.getTransaction().begin();
        Amizade amizade = em.find(Amizade.class, id);
        em.getTransaction().commit();
        return amizade != null ? Optional.of(amizade) : Optional.empty() ;
    }

    @Override
    public Amizade save(Amizade amizade) {
        em.getTransaction().begin();
        em.persist(amizade);
        em.getTransaction().commit();
        return amizade;
    }

    @Override
    public Amizade update(Amizade amizade) {
        em.getTransaction().begin();
        amizade = em.merge(amizade);
        em.getTransaction().commit();
        return amizade;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(Amizade.class, id));
        em.getTransaction().commit();
    }
    
}
