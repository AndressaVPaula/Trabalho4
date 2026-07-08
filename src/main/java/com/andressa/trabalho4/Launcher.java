package com.andressa.trabalho4;

import com.andressa.trabalho4.connection.ConnectionFactory;
import java.sql.Connection;

public class Launcher {
    public static void main(String[] args) {
        try {
            System.out.println("Tentando conectar ao banco de dados...");
            Connection conn = ConnectionFactory.getConnection();
            if (conn != null) {
                System.out.println("💥 SUCESSO! Conexão com o PostgreSQL realizada com sucesso!");
                conn.close();
            }
        } catch (Exception e) {
            System.out.println("❌ ERRO AO CONECTAR:");
            e.printStackTrace();
        }
    }
}