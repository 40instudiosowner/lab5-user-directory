package ru.bmstu.app.facade;

import org.springframework.stereotype.Component;
import ru.bmstu.app.dto.UserDTO;
import ru.bmstu.app.entity.User;

@Component
public class UserFacade {
    public UserDTO toDto(User user) {
        return new UserDTO(user.getId(), user.getFirstname(), user.getLastname(),
            user.getUsername(), user.getEmail(), user.getBio());
    }
}
