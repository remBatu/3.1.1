package pp.spring.crud.service;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pp.spring.crud.model.User;
import pp.spring.crud.repository.UserRepository;

import java.util.List;

@Component
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<User> getUsers() {
        return userRepository.getUsers();
    }

    @Transactional(readOnly = true)
    @Override
    public User getUser(Long id) {
        return userRepository.getUser(id);
    }

    @Transactional
    @Override
    public void addUser(User user) {
        userRepository.addUser(user);
    }

    @Transactional
    @Override
    public void editUser(User changedUser) {
        userRepository.editUser(changedUser);
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        userRepository.deleteUser(id);
    }
}
