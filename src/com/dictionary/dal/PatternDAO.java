package com.dictionary.dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatternDAO implements IPatternDAO {

    private Connection conn;

    public PatternDAO() {
        try {
            this.conn = DBConnectionManager.getInstance().getConnection();
        } catch (Exception e) {
            System.err.println("❌ Database connection failed: " + e.getMessage());
            this.conn = null;
        }
    }

    // -------------------- CREATE --------------------
    @Override
    public boolean addPattern(PatternDTO pattern) {
        if (conn == null) return false;

        String sql = "INSERT INTO pattern (base_form, description, word_count) VALUES (?, ?, 0)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pattern.getBaseForm());
            ps.setString(2, pattern.getDescription());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error adding pattern: " + e.getMessage());
            return false;
        }
    }

    // -------------------- READ ALL --------------------
    @Override
    public List<PatternDTO> getPatterns() {
        List<PatternDTO> list = new ArrayList<>();
        if (conn == null) return list;

        String sql = "SELECT p.id, p.base_form, p.description, "
                + "COUNT(w.id) AS word_count "
                + "FROM pattern p "
                + "LEFT JOIN word w ON w.pattern_id = p.id "
                + "GROUP BY p.id, p.base_form, p.description "
                + "ORDER BY p.id DESC";


        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PatternDTO dto = new PatternDTO();
                dto.setId(rs.getInt("id"));
                dto.setBaseForm(rs.getString("base_form"));
                dto.setDescription(rs.getString("description"));
                dto.setWordCount(rs.getInt("word_count"));
                list.add(dto);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error retrieving patterns: " + e.getMessage());
        }
        return list;
    }

    // -------------------- READ SINGLE --------------------
    @Override
    public PatternDTO getPatternByBaseForm(String baseForm) {
        if (conn == null) return null;

        String sql = "SELECT p.id, p.base_form, p.description, "
                + "COUNT(w.id) AS word_count "
                + "FROM pattern p "
                + "LEFT JOIN word w ON w.pattern_id = p.id "
                + "WHERE p.base_form = ? "
                + "GROUP BY p.id, p.base_form, p.description";


        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, baseForm);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PatternDTO dto = new PatternDTO();
                    dto.setId(rs.getInt("id"));
                    dto.setBaseForm(rs.getString("base_form"));
                    dto.setDescription(rs.getString("description"));
                    dto.setWordCount(rs.getInt("word_count"));
                    return dto;
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Error retrieving pattern: " + e.getMessage());
        }
        return null;
    }

    // -------------------- UPDATE --------------------
    @Override
    public boolean updatePattern(PatternDTO dto) {
        if (conn == null || dto == null || dto.getId() <= 0) return false;

        String sql = "UPDATE pattern SET base_form = ?, description = ?, word_count = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dto.getBaseForm());
            ps.setString(2, dto.getDescription());
            ps.setInt(3, dto.getWordCount());
            ps.setInt(4, dto.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error updating pattern: " + e.getMessage());
            return false;
        }
    }

    // -------------------- DELETE --------------------
    @Override
    public boolean deletePattern(String baseForm) {
        if (conn == null) return false;

        String sql = "DELETE FROM pattern WHERE base_form = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, baseForm);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error deleting pattern: " + e.getMessage());
            return false;
        }
    }
}
