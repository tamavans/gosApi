package es.gossan.utils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class Constantes {

    static Properties gsparam;

    public static int iNumPaginasImp = 0;

    static {
        gsparam = new Properties();
    }

    public static String getPropiedad(Connection conn, String sclave) {
        if (gsparam.isEmpty()) {
            try {
                PreparedStatement pstmt = conn.prepareStatement("select * from gs_param");
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    gsparam.setProperty(rs.getString("ID"), rs.getString("VALUE"));
                }
                rs.close();
                pstmt.close();

            } catch (SQLException sq) {
                sq.printStackTrace();
            }
            return gsparam.getProperty(sclave);
        } else {
            if (gsparam.contains(sclave)) {
                return gsparam.getProperty(sclave);
            } else {
                String valor = null;
                PreparedStatement pstmt = null;
                ResultSet rs = null;
                try {
                    pstmt = conn.prepareStatement("select VALUE from gs_param where ID='" + sclave + "'");
                    rs = pstmt.executeQuery();
                    while (rs.next()) {
                        valor = rs.getString("VALUE");
                        gsparam.setProperty(sclave, valor);
                    }
                } catch (SQLException sq) {
                    sq.printStackTrace();
                } finally {
                    if (rs != null) {
                        try {
                            rs.close();
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                    if (pstmt != null) {
                        try {
                            pstmt.close();
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                }
                return valor;
            }
        }
    }

    public static synchronized void refresh(Connection conn) {

        String valor = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // podemos tener problemas de concurrencia
        gsparam = new Properties();

        try {
            pstmt = conn.prepareStatement("select ID, VALUE from gs_param ");
            rs = pstmt.executeQuery();
            while (rs.next()) {
                valor = rs.getString("VALUE");
                gsparam.setProperty(rs.getString("ID"), valor);
            }
        } catch (SQLException sq) {
            sq.printStackTrace();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static synchronized String Esquema(Connection conn) {
        // TODO Auto-generated method stub
        return "BILLING";
    }
}
