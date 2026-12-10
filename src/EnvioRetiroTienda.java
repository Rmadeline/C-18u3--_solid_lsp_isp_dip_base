public class EnvioRetiroTienda implements MetodoEnvio {

    // TODO 1 (LSP): Retornar 0.00 en calcularTarifa(pesoKg) sin lanzar excepciones,
    // y retornar "Retiro en tienda" en getNombre() para poder sustituir a MetodoEnvio limpiamente.
 @Override
public double calcularTarifa(double pesoKg) {
    return 0.0;
}

@Override
public String getNombre() {
    return "Retiro en tienda";
}
}
