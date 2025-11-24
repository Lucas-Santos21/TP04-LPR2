import java.sql.*;

public class CriarBancoSQLite {
    public static void main(String[] args) {
        try {
            Class.forName("org.sqlite.JDBC");

            Connection conn = DriverManager.getConnection("jdbc:sqlite:aulajava.db");
            Statement st = conn.createStatement();


            st.execute("CREATE TABLE IF NOT EXISTS tbcargos (" +
                "cod_cargo INTEGER PRIMARY KEY," +
                "ds_cargo TEXT)");

            st.execute("CREATE TABLE IF NOT EXISTS tbfuncs (" +
                "cod_func INTEGER PRIMARY KEY," +
                "nome_func TEXT," +
                "sal_func REAL," +
                "cod_cargo INTEGER," +
                "FOREIGN KEY (cod_cargo) REFERENCES tbcargos(cod_cargo))");

            st.execute("DELETE FROM tbfuncs");
            st.execute("DELETE FROM tbcargos");

            st.execute("INSERT INTO tbcargos VALUES (1, 'Gerente')");
            st.execute("INSERT INTO tbcargos VALUES (2, 'Analista')");
            st.execute("INSERT INTO tbcargos VALUES (3, 'Programador')");

            st.execute("INSERT INTO tbfuncs VALUES (1, 'Joao Silva', 3500.50, 1)");
            st.execute("INSERT INTO tbfuncs VALUES (2, 'Maria Souza', 4200.00, 2)");
            st.execute("INSERT INTO tbfuncs VALUES (3, 'Carlos Pereira', 5000.00, 3)");
            st.execute("INSERT INTO tbfuncs VALUES (4, 'Joana Martins', 3900.75, 2)");
            st.execute("INSERT INTO tbfuncs VALUES (5, 'Marcos Paulo', 6100.00, 1)");

            System.out.println("Banco criado e populado com sucesso!");
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
