package dao;

import db.DatabaseConnection;
import model.Member;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    private Connection connection;

    public MemberDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // CREATE - Register new member
    public boolean addMember(Member member) {
        String query = "INSERT INTO members (name, email, phone, membership_date) VALUES (?, ?, ?, CURDATE())";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, member.getName());
            ps.setString(2, member.getEmail());
            ps.setString(3, member.getPhone());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error adding member: " + e.getMessage());
            return false;
        }
    }

    // READ - Get all members
    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        String query = "SELECT * FROM members";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                members.add(new Member(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("membership_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error fetching members: " + e.getMessage());
        }
        return members;
    }

    // DELETE - Remove member
    public boolean deleteMember(int memberId) {
        String query = "DELETE FROM members WHERE member_id=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, memberId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error deleting member: " + e.getMessage());
            return false;
        }
    }

    // READ - Search member by name
    public List<Member> searchMemberByName(String name) {
        List<Member> members = new ArrayList<>();
        String query = "SELECT * FROM members WHERE name LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                members.add(new Member(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("membership_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error searching member: " + e.getMessage());
        }
        return members;
    }
}
