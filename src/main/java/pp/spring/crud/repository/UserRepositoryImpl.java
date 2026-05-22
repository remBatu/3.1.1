package pp.spring.crud.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pp.spring.crud.model.User;

import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository{

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    @Override
    public List<User> getUsers() {
        return em.createQuery("FROM User u ORDER BY u.id", User.class).getResultList();
    }

    @Transactional(readOnly = true)
    @Override
    public User getUser(Long id) {
        return em.find(User.class, id);
    }

    @Transactional
    @Override
    public void addUser(User user) {
        em.persist(user);
    }

    @Transactional
    @Override
    public void editUser(User changedUser) {
        em.merge(changedUser);
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }
}
