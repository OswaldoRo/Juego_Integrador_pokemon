package Logica;

public abstract class Pokemon {
    protected int num_pokedex;
    protected String nombre_pokemon;
    protected double peso;
    protected String sexo;
    protected int temporada;

    //Metodos de los pokemon

    public  abstract void atacarPlacaje();

    public  abstract void atacarAraniazo();

    public  abstract void atacarMordisco();

}