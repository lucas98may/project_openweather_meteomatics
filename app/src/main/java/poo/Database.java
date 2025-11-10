package poo;

import java.sql.*;

public class Database {
    
    // ⚠️ CONFIGURE: Coloque sua senha do PostgreSQL aqui
    private static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5432/clima_db");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "postgres");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");  // ← TROQUE pela sua senha!
    
    public Database() {
        criarTabelaSeNaoExistir();
    }

    private void criarTabelaSeNaoExistir() {
        String sql = "CREATE TABLE IF NOT EXISTS dados_clima (" +
                     "id SERIAL PRIMARY KEY, " +
                     "json_data JSONB NOT NULL, " +
                     "criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                     ")";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD); 
            Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("✅ Verificação concluída: tabela 'dados_clima' pronta para uso.");    
          
            
        } catch (SQLException e) {
            System.err.println("\n Erro ao salvar no banco:");
            e.printStackTrace();
        }             
    }


    public void salvarJSON(String jsonData) {
        String sql = "INSERT INTO dados_clima (json_data) VALUES (?)";
        
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, jsonData);
            int linhas = stmt.executeUpdate();
            
            System.out.println("\n JSON salvo no banco! Linhas inseridas: " + linhas);
            
        } catch (SQLException e) {
            System.err.println("\n Erro ao salvar no banco:");
            e.printStackTrace();
        }
    }
}




