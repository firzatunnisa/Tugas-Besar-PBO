package com.orgsurat;

import com.orgsurat.db.Database;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Database.getConnection().close();
            System.out.println("KONEKSI JDBC BERHASIL");
        } catch (Exception e) {
            System.out.println("KONEKSI GAGAL: " + e.getMessage());
        }
    }
}
