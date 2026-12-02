import java.util.ArrayList;
public class Coleccion {
    private String nombreColeccion;
    private ArrayList<Figura> listaFiguras;

    public Coleccion(String NombreColeccion){
        this.nombreColeccion = NombreColeccion;
        this.listaFiguras = new ArrayList<>();
    }
    public String getNombreColeccion(){
        return nombreColeccion;
    }
    public void setNombreColeccion(String NombreColeccion){
        this.nombreColeccion = NombreColeccion; 
    }
    public void agregarFigura(Figura Figura){
        this.listaFiguras.add(Figura);
    }
    public void subirPrecio(double Cantidad, String idCodigo){
        for(Figura figura : listaFiguras){
            if(figura.getCodigo().equals(idCodigo)){
                figura.subirPrecio(Cantidad);
                break;
            }

    }
}
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre de la Coleccion: ").append(nombreColeccion).append("\n");
        sb.append("Lista de Figuras:\n");
        for(Figura figura : listaFiguras){
            sb.append(figura.toString()).append("\n");
        }
        return sb.toString();
    }
    public String conCapa(){
        StringBuilder sb = new StringBuilder();
        sb.append("Figuras con capa:\n");
        for(Figura figura : listaFiguras){
            if(figura.getSuperheroe().getCapa() == true){
                sb.append(figura.toString()).append("\n");
            }
        }
        return sb.toString();
    }
    public Figura figuraMasValiosa(){
        if(listaFiguras.isEmpty()){
            return null;
        }
        Figura figuraMasValiosa = listaFiguras.get(0);
        for(Figura figura : listaFiguras){
            if(figura.getPrecio() > figuraMasValiosa.getPrecio()){
                figuraMasValiosa = figura;
            }
        }
        return figuraMasValiosa;
    }
    public double getValorColeccion(){
        double valorTotal = 0.0;
        for(Figura figura : listaFiguras){
            valorTotal += figura.getPrecio();
        }
        return valorTotal;
    }
    public double getVolumenColeccion(){
        double volumenTotal = 0.0;
        for(Figura figura : listaFiguras){
            volumenTotal += figura.getDimension().getVolumen();
        }
        return volumenTotal + 200.0;
    }
}
