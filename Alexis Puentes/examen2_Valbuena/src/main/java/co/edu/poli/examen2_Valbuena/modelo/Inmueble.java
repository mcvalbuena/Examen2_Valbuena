package co.edu.poli.examen2_Valbuena.modelo;
public abstract class Inmueble {
    private int numero;
    private String fechaCompra;
    private boolean estado;
    private Propietario propietario;

    public Inmueble(int numero, String fechaCompra, boolean estado, Propietario propietario) {
        this.numero = numero;
        this.fechaCompra = fechaCompra;
        this.estado = estado;
        this.propietario = propietario;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(String fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public String activar() {
        this.estado = true;
        return "Inmueble " + numero + " ACTIVADO.";
    }

    public String desactivar() {
        this.estado = false;
        return "Inmueble " + numero + " DESACTIVADO.";
    }

    @Override
    public String toString() {
        return "numero=" + numero + ", fechaCompra=" + fechaCompra + 
               ", estado=" + estado + ", propietario=" + propietario;
    }
}