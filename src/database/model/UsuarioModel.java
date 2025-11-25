package database.model;

public class UsuarioModel {
    private String usuario;
    private String senha;
    private String perfil;
    private Long id;

    public UsuarioModel() {

    }
    public UsuarioModel(String usuario,String senha,String perfil,Long id){
        this.usuario = usuario;
        this.senha = senha;
        this.perfil = perfil;
        this.id = id;
    }

    public String getUsuario(){

        return usuario;
    }

    public String getSenha(){

        return senha;
    }

    public Long getId(){

        return id;
    }

    public String getPerfil(){

        return perfil;
    }

    public void setUsuario(String usuario){
        this.usuario = usuario;
    }
    public void setSenha(String senha){
        this.senha = senha;
    }
    public void setPerfil(String perfil){
        this.perfil = perfil;
    }
    public void setId(Long id){
        this.id = id;
    }

}
