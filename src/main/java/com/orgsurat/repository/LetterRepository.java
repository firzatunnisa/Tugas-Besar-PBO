package com.orgsurat.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.orgsurat.db.Database;
import com.orgsurat.model.IncomingLetter;
import com.orgsurat.model.Letter;
import com.orgsurat.model.OutgoingLetter;

public class LetterRepository implements CrudRepository<Letter> {

    @Override
    public void create(Letter data) throws Exception {
        String sql = "INSERT INTO letters(letter_number, letter_type, subject, sender, receiver, letter_date) VALUES (?,?,?,?,?,?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, data.getLetterNumber());
            ps.setString(2, (data instanceof IncomingLetter) ? "INCOMING" : "OUTGOING");
            ps.setString(3, data.getSubject());
            ps.setString(4, data.getSender());
            ps.setString(5, data.getReceiver());
            ps.setDate(6, Date.valueOf(data.getLetterDate()));
            ps.executeUpdate();
        }
    }

    @Override
    public List<Letter> findAll() throws Exception {
        List<Letter> result = new ArrayList<>();
        String sql = "SELECT * FROM letters ORDER BY id DESC";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    @Override
    public Optional<Letter> findById(int id) throws Exception {
        String sql = "SELECT * FROM letters WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public void update(Letter data) throws Exception {
        String sql = "UPDATE letters SET subject=?, sender=?, receiver=?, letter_date=? WHERE id=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, data.getSubject());
            ps.setString(2, data.getSender());
            ps.setString(3, data.getReceiver());
            ps.setDate(4, Date.valueOf(data.getLetterDate()));
            ps.setInt(5, data.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM letters WHERE id=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // === TAMBAHAN UNTUK SEED/RESET ===
    public int count() throws Exception {
        String sql = "SELECT COUNT(*) AS total FROM letters";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt("total");
        }
    }

    public void deleteAll() throws Exception {
        String sql = "DELETE FROM letters";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.executeUpdate();
        }
    }

    private Letter mapRow(ResultSet rs) throws Exception {
        int id = rs.getInt("id");
        String number = rs.getString("letter_number");
        String type = rs.getString("letter_type");
        String subject = rs.getString("subject");
        String sender = rs.getString("sender");
        String receiver = rs.getString("receiver");
        LocalDate date = rs.getDate("letter_date").toLocalDate();

        if ("INCOMING".equalsIgnoreCase(type)) {
            return new IncomingLetter(id, number, subject, sender, receiver, date);
        }
        return new OutgoingLetter(id, number, subject, sender, receiver, date);
    }
}
