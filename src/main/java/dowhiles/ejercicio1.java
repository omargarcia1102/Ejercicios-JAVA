package dowhiles;

public class ejercicio1 {
    private String titulo;
    private String autor;
    private int paginas;

    public ejercicio1(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public String mostrarLibro() {
        return "Título: " + titulo + " | Autor: " + autor + " | Páginas: " + paginas;
    }
}