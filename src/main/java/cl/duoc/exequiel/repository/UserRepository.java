package cl.duoc.exequiel.repository;
import cl.duoc.exequiel.model.User;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


public class UserRepository {

    private List<User> usuarios;

    public UserRepository(){
        usuarios = new ArrayList<>();
        usuarios.add(new User("A", 1, "a@a"));
    }

    public void guardar(User u){
        usuarios.add(u);
    }

    public List<User> obtener(){
        return usuarios;
    }
}
