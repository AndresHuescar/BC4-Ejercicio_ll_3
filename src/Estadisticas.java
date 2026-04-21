import java.sql.*;

public class Estadisticas {

    static String url = "jdbc:oracle:thin:@localhost:1521:XE";
    static String user = "RIBERA";
    static String password = "ribera";

    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // 1. CLASIFICACION CICLISTAS
            System.out.println("\n-- CICLISTAS --");

            PreparedStatement ps1 = conn.prepareStatement(
                    "SELECT c.NOMBRE, e.NOMBRE, SUM(p.PUNTOS) " +
                            "FROM CICLISTA c JOIN EQUIPO e ON c.ID_EQUIPO=e.ID_EQUIPO " +
                            "JOIN PARTICIPACION p ON c.ID_CICLISTA=p.ID_CICLISTA " +
                            "GROUP BY c.NOMBRE, e.NOMBRE " +
                            "ORDER BY SUM(p.PUNTOS) DESC");

            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next())
                System.out.println(rs1.getString(1) + " - " + rs1.getInt(3));

            // 2. EQUIPOS
            System.out.println("\n-- EQUIPOS --");

            PreparedStatement ps2 = conn.prepareStatement(
                    "SELECT e.NOMBRE, SUM(p.PUNTOS) " +
                            "FROM EQUIPO e JOIN CICLISTA c ON e.ID_EQUIPO=c.ID_EQUIPO " +
                            "JOIN PARTICIPACION p ON c.ID_CICLISTA=p.ID_CICLISTA " +
                            "GROUP BY e.NOMBRE ORDER BY SUM(p.PUNTOS) DESC");

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next())
                System.out.println(rs2.getString(1) + " - " + rs2.getInt(2));

            // 3. TOP 3 ETAPAS
            System.out.println("\n-- ETAPAS TOP 3 --");

            PreparedStatement ps3 = conn.prepareStatement(
                    "SELECT NUMERO, DISTANCIA_KM FROM ETAPA " +
                            "ORDER BY DISTANCIA_KM DESC FETCH FIRST 3 ROWS ONLY");

            ResultSet rs3 = ps3.executeQuery();

            while (rs3.next())
                System.out.println(rs3.getInt(1) + " - " + rs3.getInt(2));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}