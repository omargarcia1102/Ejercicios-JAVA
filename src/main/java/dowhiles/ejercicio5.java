package dowhiles;

public class ejercicio5 {
    private String descripcion;
    private String fechaVencimiento;

    public ejercicio5(String descripcion, String fechaVencimiento) {
        this.descripcion = descripcion;
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String mostrarTarea() {
        return "Tarea: " + descripcion + " | Vence: " + fechaVencimiento;
    }
}