package ec.edu.ups.agenda.clases;

/**
 *
 * @author AAGR
 */
public class Telefono {
    private int numero;
    private String tipo;
    //Los siguientes atributos se crean a partir del diagrama de clases
    private Persona unaPersona;
    private OperadoraTelefonica unaOperadora;

    public Telefono(int numero, String tipo, Persona unaPersona, OperadoraTelefonica unaOperadora) {
        this.numero = numero;
        this.tipo = tipo;
        this.unaPersona = unaPersona;
        this.unaOperadora = unaOperadora;
    }

    public Telefono() {
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Persona getUnaPersona() {
        return unaPersona;
    }

    public void setUnaPersona(Persona unaPersona) {
        this.unaPersona = unaPersona;
    }

    public OperadoraTelefonica getUnaOperadora() {
        return unaOperadora;
    }

    public void setUnaOperadora(OperadoraTelefonica unaOperadora) {
        this.unaOperadora = unaOperadora;
    }
    
    public String toString(){
        String resultado = "DATOS DEL TELEFONO: \n";
        resultado+="Numero de telefono: " + numero + "\n";
        resultado+="Tipo de telefono: " + tipo + "\n";
        resultado+="Nombre de la persona: " + unaPersona.getNombre() + "\n";
        resultado+="Nombre de la operadora: " + unaOperadora.getNombre() + "\n";
        return resultado;
    }
}