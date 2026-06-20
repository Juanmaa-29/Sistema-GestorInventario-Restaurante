
package proyectopoo.modelos;


public class Usuario {
    
    private String nombreUsuario;
    private String contraseña;
    private int nivel;
    
    
    public Usuario(){
        
    }
    
    
    public Usuario(String nombreUsuario, String contraseña, int nivel) {
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.nivel = nivel;
    }

   
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    
     @Override
    public String toString() {
        return nombreUsuario; 
    }
}
