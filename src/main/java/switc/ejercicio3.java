package switc;

public class ejercicio3 {
    int edad = 0;

    public ejercicio3(int dato_edad) {
        this.edad = dato_edad;
    }

    public void recomendar_pelicula() {
        if (this.edad < 7) {
            System.out.println("Recomendacion: Peliculas animadas y educativas");
        } else if (this.edad >= 7 && this.edad <= 17) {
            System.out.println("Recomendacion: Peliculas familiares, aventuras y comedias");
        } else if (this.edad >= 18 && this.edad <= 30) {
            System.out.println("Recomendacion: Peliculas de accion, drama y ciencia ficcion");
        } else {
            System.out.println("Recomendacion: Peliculas clasicas y dramas");
        }
    }
}