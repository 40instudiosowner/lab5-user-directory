package ru.bmstu.app.web;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ru.bmstu.app.dto.CreateUserDTO;
import ru.bmstu.app.dto.UserDTO;
import ru.bmstu.app.facade.UserFacade;
import ru.bmstu.app.services.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService service;
    private final UserFacade facade;

    public UserController(UserService service, UserFacade facade) {
        this.service = service;
        this.facade = facade;
    }

    @GetMapping("/all")
    public List<UserDTO> getAllUsers() {
        return service.getAllUsers().stream().map(facade::toDto).toList();
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO createUser(@Valid @RequestBody CreateUserDTO request) {
        try {
            return facade.toDto(service.createUser(request));
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage(), exception);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Логин или почта уже заняты.", exception);
        }
    }
}
