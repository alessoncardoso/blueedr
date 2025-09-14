package br.com.blueedr.elementoPostagem;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ElementoPostagemRepositoryJPA implements ElementoPostagemRepository {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("blueedr-pu");
    private EntityManager em;

    public ElementoPostagemRepositoryJPA() {
        em = emf.createEntityManager();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<ElementoPostagem> findAll() {
        return em.createQuery("from ElementoPostagem").getResultList();
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<ElementoPostagem> findByPostagem(long postagem_id) {
        return em.createQuery("from ElementoPostagem where postagem_id = " + postagem_id).getResultList();
    }

    @Override
    public Optional<ElementoPostagem> getById(Long id) {
        em.getTransaction().begin();
        ElementoPostagem elementoPostagem = em.find(ElementoPostagem.class, id);
        em.getTransaction().commit();
        return elementoPostagem != null ? Optional.of(elementoPostagem) : Optional.empty() ;
    }

    @Override
    public ElementoPostagem save(ElementoPostagem elementoPostagem) {
        em.getTransaction().begin();
        em.persist(elementoPostagem);
        em.getTransaction().commit();
        return elementoPostagem;
    }

    @Override
    public ElementoPostagem update(ElementoPostagem elementoPostagem) {
        em.getTransaction().begin();
        elementoPostagem = em.merge(elementoPostagem);
        em.getTransaction().commit();
        return elementoPostagem;
    }

    @Override
    public void delete(Long id) {
        em.getTransaction().begin();
        em.remove(em.find(ElementoPostagem.class, id));
        em.getTransaction().commit();
    }
    
}
