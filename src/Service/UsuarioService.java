package Service;

import model.Usuario;
import Repository.UsuarioRepository;

public class UsuarioService {

    private UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public boolean cadastrar(String nome, String email, String senha) {
        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            return false;
        }

        if (repository.buscarPorEmail(email) != null) {
            return false;
        }

        repository.salvar(new Usuario(nome, email, senha));
        return true;
    }

    public Usuario login(String email, String senha) {
        Usuario usuario = repository.buscarPorEmail(email);

        if (usuario == null) return null;
        if (!usuario.getSenha().equals(senha)) return null;

        return usuario;
    }
}
