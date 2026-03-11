package cl.duoc.exequiel.controller;

import cl.duoc.exequiel.model.User;
import cl.duoc.exequiel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    private UserRepository datos = new UserRepository();

    @GetMapping("")
    public String test(){
        return "Hola mundo";
    }

    @GetMapping("/mostrar")
    public List<User> mostrarTodo(){
        return datos.obtener();
    }
}
