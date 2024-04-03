package es.gossan.gosbilling.gosresources.facturas;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.Map;

public interface FacturaPDF {

    ByteArrayOutputStream m_buffer = null;

    public void OpenDocumento(String sNombreFichero, String sPath, ByteArrayOutputStream buffer);

    public void CloseDocumento();

    public void Cuerpo(Connection conn, String sId, int uIdEmpresa, PrintWriter salida, Map<String, Object> pGlobal);

}
