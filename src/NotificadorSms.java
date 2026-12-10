// TODO 2b (ISP): Implementar solo CanalNotificacion y EnviadorSms (sin metodos de correo ni impresora).
public class NotificadorSms implements CanalNotificacion, EnviadorSms {

@Override
public String enviarSms(String numero, String texto) {
    return "SMS a " + numero + ": " + texto;
}

    @Override
    public String notificar(String mensaje) {
        return enviarSms("099000111", mensaje);
    }
}
