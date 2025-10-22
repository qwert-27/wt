
<!-- DB Meta data -->


import java.sql.*;

public class DbMetaDemo {
// TODO: change these to your DB values

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/your_database?useSSL=false&serverTimezone=UTC";
    private static final String USER = "your_user";
    private static final String PASS = "your_password";
    private static final String SAMPLE_TABLE = "your_table"; // used for resultset metadata demo

    public static void main(String[] args) {
// load driver is optional for modern JDBC but harmless:
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ignored) {
        }

        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS)) {
            System.out.println("Connected to DB.");

// --- DatabaseMetaData ---
            DatabaseMetaData dbMeta = conn.getMetaData();
            System.out.println("\n=== DatabaseMetaData ===");
            System.out.println("Database Product Name: " + dbMeta.getDatabaseProductName());
            System.out.println("Database Product Version: " + dbMeta.getDatabaseProductVersion());
            System.out.println("Driver Name: " + dbMeta.getDriverName());
            System.out.println("Driver Version: " + dbMeta.getDriverVersion());
            System.out.println("URL: " + dbMeta.getURL());
            System.out.println("UserName: " + dbMeta.getUserName());

// List tables in current schema (third parameter null returns all tables)
            System.out.println("\nTables in the database:");
            try (ResultSet tables = dbMeta.getTables(null, null, "%", new String[]{"TABLE"})) {
                while (tables.next()) {
                    String schema = tables.getString("TABLE_SCHEM");
                    String tableName = tables.getString("TABLE_NAME");
                    System.out.printf(" - %s.%s%n", schema, tableName);
                }
            }

// --- ResultSetMetaData ---
// Query a single row to inspect columns (safer than SELECT * with many rows)
            String sql = "SELECT * FROM " + SAMPLE_TABLE + " LIMIT 1";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

                ResultSetMetaData rsMeta = rs.getMetaData();
                int colCount = rsMeta.getColumnCount();

                System.out.println("\n=== ResultSetMetaData for query: " + sql + " ===");
                System.out.println("Column Count: " + colCount);
                for (int i = 1; i <= colCount; i++) {
                    System.out.printf(
                    "Column %d: name='%s' , type='%s' , displaySize=%d,
    nullable =  % s % n", i, rsMeta.getColumnName(i), rsMeta.getColumnTypeName(i), rsMeta.getColumnDisplaySize(i),
    (rsMeta.isNullable(i) == ResultSetMetaData.columnNullable ? "YES" : "NO"  
            ) ); } } catch (SQLException e) {
                System.out.println("Warning: could not query table '" + SAMPLE_TABLE + "' : " + e.getMessage());
            }

        } catch (SQLException e) {
            System.err.println(" DB error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
