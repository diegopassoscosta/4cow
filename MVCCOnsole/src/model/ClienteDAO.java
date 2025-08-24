/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import br.org.codeforlife.exemplo.conexao.banco.diego.Conexao;
import br.org.codeforlife.exemplo.conexao.banco.diego.FaltaParametroDeConexaoException;
import br.org.codeforlife.exemplo.conexao.banco.diego.NaoFoiEscolhidoBancoParaConectarException;
import java.sql.SQLException;


/**
 *
 * @author kc4z
 */
public class ClienteDAO {
    /**
     * @param c
     * @return
     * @throws ClassNotFoundException
     * @throws FaltaParametroDeConexaoException
     * @throws NaoFoiEscolhidoBancoParaConectarException
     * @throws SQLException
     */
    public static int insereCliente(Cliente c) throws ClassNotFoundException, FaltaParametroDeConexaoException, NaoFoiEscolhidoBancoParaConectarException, SQLException {
        Conexao conn = new Conexao();
        String host = System.getenv().getOrDefault("DB_HOST", "localhost");
        String porta = System.getenv().getOrDefault("DB_PORT", "3306");
        String usuario = System.getenv().getOrDefault("DB_USER", "root");
        String senha = System.getenv().getOrDefault("DB_PASS", "123123");
        conn.conecteAoBanco("mysql", host, porta, "exemplo_mvc_simples", usuario, senha);
        String comando = "INSERT INTO `exemplo_mvc_simples`.`cliente` (`cpf`, `primeiroNome`, `segundoNome`) VALUES (?, ?, ?)";
        return conn.grava(comando, c.getCPF(), c.getPrimeiroNome(), c.getSegundoNome());
    }
    
    
}