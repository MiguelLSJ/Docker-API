package crud.training.services;

import crud.training.models.User;
import crud.training.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getUser(Long id) {
        return userRepository.findById(id).get();
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User updtName(Long id, User user) {
        User novo = userRepository.findById(id).get();
        novo.setNome(user.getNome());
        return userRepository.save(novo);
    }

    public User updtAge(Long id, User user) {
        User novo = userRepository.findById(id).get();
        novo.setIdade(user.getIdade());
        return userRepository.save(novo);
    }

    public User update(Long id, User user) {
        User novo = userRepository.findById(id).get();
        novo.setNome(user.getNome());
        novo.setIdade(user.getIdade());
        return userRepository.save(novo);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
