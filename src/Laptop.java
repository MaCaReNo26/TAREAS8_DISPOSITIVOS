public class Laptop extends Dispositivo {

    private int ram;
    private int disco;

    public Laptop(String marca, String modelo, double precio, int ram, int disco) throws DatoInvalidoException {
        super(marca, modelo, precio);
        this.ram = ram;
        this.disco = disco;
    }

    @Override
    public String mostrarInfo() {
        return "\n--------|| LAPTOP ||-------- "
                + super.mostrarInfo() +
                "\nRAM: " + ram + "GB" +
                "\nDisco: " + disco + "GB";
    }
}

