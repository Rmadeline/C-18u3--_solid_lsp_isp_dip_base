// TODO 2a (ISP): Implementar solo las interfaces que realmente necesita Email: CanalNotificacion y EnviadorCorreo.
public class NotificadorEmail implements CanalNotificacion, EnviadorCorreo {

  @Override
public String enviarCorreo(String asunto, String cuerpo) {
    return "Email [" + asunto + "]: " + cuerpo;
}
    @Override
    public String notificar(String mensaje) {
        return enviarCorreo("Confirmacion", mensaje);
    }
}
