package es.gossan.gosbilling.gosresources.facturas;

public class Utilidades {
    public static String FormatearHora(String sCadena) {
        String sAux = "";
        if (sCadena.length() == 6)
            sAux = sCadena.substring(0, 2) + ":" + sCadena.substring(2, 4) + ":" + sCadena.substring(4, 6);
        else
            sAux = sCadena;
        return sAux;
    }
}
