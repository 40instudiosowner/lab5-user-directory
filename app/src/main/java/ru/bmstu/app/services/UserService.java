package ru.bmstu.app.services;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import ru.bmstu.app.dto.CreateUserDTO;
import ru.bmstu.app.entity.User;
import ru.bmstu.app.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;
    private final BCryptPasswordEncoder passwords = new BCryptPasswordEncoder();

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllUsers() {
        return repository.findAll(Sort.by("id"));
    }

    public User createUser(CreateUserDTO request) {
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("Пароль должен занимать не более 72 байт UTF-8.");
        }

        User user = new User(request.firstname().strip(), request.lastname().strip(),
            request.username().toLowerCase(Locale.ROOT), request.email().strip().toLowerCase(Locale.ROOT),
            request.bio() == null ? "" : request.bio().strip(),
            passwords.encode(request.password()));
        return repository.saveAndFlush(user);
    }
}
