package es.gossan.gosbilling.gosresources.facturas;

public class Mensaje {

    public static String getError(String sMensaje) {
        return "Error" + ((sMensaje != null) ? sMensaje : "");
    }

    public static String getMensaje(String sMensaje) {
        return "" + ((sMensaje != null) ? sMensaje : "");
    }

    public static void log(String sMensaje) {
    }
}
