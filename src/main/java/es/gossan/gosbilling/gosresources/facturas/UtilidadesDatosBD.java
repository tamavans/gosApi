package es.gossan.gosbilling.gosresources.facturas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UtilidadesDatosBD {

    public String sNumFactura(Connection conn, String sNumFactInterno) {
        String sAux = "";
        try {
            String query = "SELECT NUM_FACTURA FROM BI_FACTURA WHERE NUM_FACTINTERNO = ? ";

            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, sNumFactInterno);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                sAux = rs.getString("NUM_FACTURA");
            }
            rs.close();
            pstmt.close();
        } catch (SQLException oExcep) {
            oExcep.printStackTrace();
        }

        return sAux;
    }
}
