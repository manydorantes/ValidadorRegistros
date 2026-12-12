public class ValidadorRegistro {
    public static String validar(RegistroSensor registro) {
        if (registro == null) {
            return "El registro esta vacio.";
        }
        if (registro.getId() <= 0) {
            return "El ID debe ser mayor que cero.";
        }
        if (registro.getTemperatura() < -50 || registro.getTemperatura() > 80) {
            return "Temperatura fuera del rango permitido (-50 a 80).";
        }
        if (registro.getFechaHora() == null || registro.getFechaHora().trim().isEmpty()) {
            return "La fecha y hora son obligatorias.";
        }
        char zona = Character.toUpperCase(registro.getUbicacion());
        if (zona != 'N' && zona != 'S' && zona != 'E' && zona != 'O') {
            return "Ubicacion incorrecta.Usa N, S, E u O.";
        }
        return "VALIDO";
    }
}

