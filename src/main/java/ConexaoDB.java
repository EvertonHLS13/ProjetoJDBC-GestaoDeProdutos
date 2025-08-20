import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL_JDBR_PADRAO = "jdbc:sqlite:meu_banco_de_dados.db";

    // Método conectar padrão
    public static Connection conectar () {
        try {
            return DriverManager.getConnection(URL_JDBR_PADRAO); // Estabelece uma conexão com o bansco de dados
        } catch (SQLException e){
             System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());// A mensagem sai destacada em vermelho
            return null;
        }

    }

    // Método para conectar com o url, usuário e senha
    public static Connection conectarGenerico(String url, String usuario, String senha ){
        try {
           return DriverManager.getConnection(url, usuario,senha);
        } catch (SQLException e){
          System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
           return null;
        }

    }

    public static void main (String [] args){


    }

}
