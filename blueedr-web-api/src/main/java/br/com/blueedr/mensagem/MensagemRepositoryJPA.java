package br.com.blueedr.mensagem;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MensagemRepositoryJPA implements MensagemRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("blueedr-pu");
    private EntityManager em;

    public MensagemRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Mensagem> findAll() {
        return em.createQuery("from Mensagem").getResultList();
    }

    @Override
    public Optional<Mensagem> getById(Long id) {
        em.getTransaction().begin();
        Mensagem mensagem  = em.find(Mensagem.class, id);
        em.getTransaction().commit();
        return mensagem != null ? Optional.of(mensagem) : Optional.empty() ;
    }

    @Override
    public Mensagem save(Mensagem mensagem) {
        em.getTransaction().begin();
        em.persist(mensagem);
        em.getTransaction().commit();
        return mensagem;
    }

    @Override
    public Mensagem update(Mensagem mensagem) {
        em.getTransaction().begin();
        mensagem = em.merge(mensagem);
        em.getTransaction().commit();
        return mensagem;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(Mensagem.class, id));
        em.getTransaction().commit();
    }
    
}
