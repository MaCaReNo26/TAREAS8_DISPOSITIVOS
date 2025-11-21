public class Telefono extends Dispositivo {

    private String numero;
    private String operador;

    public Telefono(String marca, String modelo, double precio, String numero, String operador)
            throws DatoInvalidoException {
        super(marca, modelo, precio);
        this.numero = numero;
        this.operador = operador;
    }

    @Override
    public String mostrarInfo() {
        return "\n--------|| TELEFONO ||--------"
                + super.mostrarInfo() +
                "\nNumero: " + numero +
                "\nOperador: " + operador;
    }
}

