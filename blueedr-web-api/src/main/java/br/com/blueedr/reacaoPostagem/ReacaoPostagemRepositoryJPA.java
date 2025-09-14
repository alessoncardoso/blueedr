package br.com.blueedr.reacaoPostagem;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ReacaoPostagemRepositoryJPA implements ReacaoPostagemRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("blueedr-pu");
    private EntityManager em;

    public ReacaoPostagemRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<ReacaoPostagem> findAll() {
        return em.createQuery("from ReacaoPostagem").getResultList();
    }

    @Override
    public Optional<ReacaoPostagem> getById(Long id) {
        em.getTransaction().begin();
        ReacaoPostagem reacaoPostagem = em.find(ReacaoPostagem.class, id);
        em.getTransaction().commit();
        return reacaoPostagem != null ? Optional.of(reacaoPostagem) : Optional.empty() ;
    }

    @Override
    public ReacaoPostagem save(ReacaoPostagem reacaoPostagem) {
        em.getTransaction().begin();
        em.persist(reacaoPostagem);
        em.getTransaction().commit();
        return reacaoPostagem;
    }

    @Override
    public ReacaoPostagem update(ReacaoPostagem reacaoPostagem) {
        em.getTransaction().begin();
        reacaoPostagem = em.merge(reacaoPostagem);
        em.getTransaction().commit();
        return reacaoPostagem;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(ReacaoPostagem.class, id));
        em.getTransaction().commit();
    }
    
}
