package br.com.blueedr.postagem;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class PostagemRepositoryJPA implements PostagemRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("blueedr-pu");
    private EntityManager em;

    public PostagemRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Postagem> findAll() {
        return em.createQuery("from Postagem").getResultList();
    }

    @Override
    public Optional<Postagem> getById(Long id) {
        em.getTransaction().begin();
        Postagem postagem = em.find(Postagem.class, id);
        em.getTransaction().commit();
        return postagem != null ? Optional.of(postagem) : Optional.empty() ;
    }

    @Override
    public Postagem save(Postagem postagem) {
        em.getTransaction().begin();
        em.persist(postagem);
        em.getTransaction().commit();
        return postagem;
    }

    @Override
    public Postagem update(Postagem postagem) {
        em.getTransaction().begin();
        postagem = em.merge(postagem);
        em.getTransaction().commit();
        return postagem;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(Postagem.class, id));
        em.getTransaction().commit();
    }
    
}
