package com.andressa.trabalho4.dao;

import com.andressa.trabalho4.connection.ConnectionFactory;
import com.andressa.trabalho4.model.Pessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PessoaDAO {

    // 1.salvar(Pessoa p) -> Executa o INSERT INTO
    public void salvar(Pessoa p) {
        String sql = "INSERT INTO pessoa (nome, cpf, email, telefone) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getEmail());
            stmt.setString(4, p.getTelefone());

            stmt.executeUpdate();
            System.out.println("Pessoa salva com sucesso no banco!");
        } catch (SQLException e) {
            System.err.println("Erro ao salvar pessoa: " + e.getMessage());
        }
    }

    // 2.listar() -> Executa o SELECT * FROM e converte ResultSet para Lista
    public List<Pessoa> listar() {
        String sql = "SELECT * FROM pessoa";
        List<Pessoa> pessoas = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Pessoa p = new Pessoa();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setCpf(rs.getString("cpf"));
                p.setEmail(rs.getString("email"));
                p.setTelefone(rs.getString("telefone"));

                pessoas.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar pessoas: " + e.getMessage());
        }
        return pessoas;
    }

    // 3.editar(Pessoa p) -> Executa o UPDATE
    public void editar(Pessoa p) {
        String sql = "UPDATE pessoa SET nome = ?, cpf = ?, email = ?, telefone = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getEmail());
            stmt.setString(4, p.getTelefone());
            stmt.setInt(5, p.getId());

            stmt.executeUpdate();
            System.out.println("Pessoa atualizada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao editar pessoa: " + e.getMessage());
        }
    }

    // 4.excluir(Pessoa p) -> Executa o DELETE
    public void excluir(Pessoa p) {
        String sql = "DELETE FROM pessoa WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, p.getId());
            stmt.executeUpdate();
            System.out.println("Pessoa excluída com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao excluir pessoa: " + e.getMessage());
        }
    }
}