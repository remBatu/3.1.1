package pp.spring.crud.service;

import org.springframework.stereotype.Component;
import pp.spring.crud.model.User;
import pp.spring.crud.repository.UserRepository;

import java.util.List;

@Component
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getUsers() {
        return userRepository.getUsers();
    }

    @Override
    public User getUser(Long id) {
        return userRepository.getUser(id);
    }

    @Override
    public void addUser(User user) {
        userRepository.addUser(user);

    }

    @Override
    public void editUser(User changedUser) {
        userRepository.editUser(changedUser);

    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteUser(id);

    }
}
