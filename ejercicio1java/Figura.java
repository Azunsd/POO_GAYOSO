public class Figura {
    private String codigo; 
    private double precio;
    private Superheroe superheroe; 
    private Dimension dimension;

    public Figura(String Codigo, double Precio, Superheroe Superheroe, Dimension Dimension){
        this.codigo = Codigo; 
        this.precio = Precio;
        this.superheroe = Superheroe;
        this.dimension = Dimension; 
    }
    public String getCodigo(){
        return codigo;
    }
    public void setCodigo(String Codigo){
        this.codigo = Codigo;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double Precio){
        this.precio = Precio;
    }
    public Superheroe getSuperheroe(){
        return superheroe;
    }
    public void setSuperheroe(Superheroe Superheroe){
        this.superheroe = Superheroe;
    }
    public Dimension getDimension(){
        return dimension;
    }
    public void setDimension(Dimension Dimension){
        this.dimension = Dimension;
    }
    @Override
    public String toString(){
        return "Codigo: " + codigo + ", Precio: " + precio + ", Superheroe: " + superheroe + ", Dimension: " + dimension;
    }
    public void subirPrecio(double Cantidad) {
        this.precio += Cantidad;
    }
}
