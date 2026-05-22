package pp.spring.crud.repository;

import pp.spring.crud.model.User;

import java.util.List;

public interface UserRepository {
    List<User> getUsers();

    User getUser(Long id);

    void addUser(User user);

    void editUser(User changedUser);

    void deleteUser(Long id);
}
