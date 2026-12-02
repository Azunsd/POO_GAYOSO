public class Main {
    public static void main(String[] args) {
        Superheroe batman = new Superheroe("Batman");
        batman.setDescripcion("Traje oscuro y máscara");
        batman.setCapa(true);

        Superheroe spiderman = new Superheroe("Spider-Man");
        spiderman.setDescripcion("Traje rojo y azul");
        spiderman.setCapa(false);

        Superheroe ironman = new Superheroe("Iron Man");
        ironman.setDescripcion("Traje de alta tecnologia"); 
        ironman.setCapa(false);

        Dimension dimensionBatman = new Dimension(30, 12, 8);
        Dimension dimensionSpiderman = new Dimension(28, 10, 7);
        Dimension dimensionIronman = new Dimension(32, 14, 9);

        Figura figuraBatman = new Figura("BAT001", 15000,batman, dimensionBatman);
        Figura figuraSpiderman = new Figura("SPI001", 12000, spiderman, dimensionSpiderman);
        Figura figuraIronman = new Figura("IRM067", 20000, ironman, dimensionIronman);

        Coleccion Superheroes = new Coleccion("Héroes");

        Superheroes.agregarFigura(figuraBatman);
        Superheroes.agregarFigura(figuraSpiderman);
        Superheroes.agregarFigura(figuraIronman);

        Superheroes.subirPrecio(2000, "SPI001");

        System.out.println(Superheroes);
        System.out.println(Superheroes.conCapa());

        Figura masCara = Superheroes.figuraMasValiosa();
        if (masCara != null) {
            System.out.println("Figura más valiosa: " + masCara);
        } else {
            System.out.println("Figura más valiosa: La colección está vacía");
        }

        System.out.println("Valor total: " + Superheroes.getValorColeccion());
        System.out.println("Volumen de la colección: " +
                Superheroes.getVolumenColeccion());
    }
}