package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDao;
import com.tap.model.User;
import com.tap.util.Dbconnection;

public class UserDaoImpl implements UserDao {
	private static final String INSERT_QUERY =
			"INSERT INTO `user` (username, password, email, phone, address, role) VALUES (?, ?, ?, ?, ?, ?)";
	private static final String SELECT_QUERY = "SELECT * FROM `user` WHERE userId = ?";
	private static final String SELECT_BY_EMAIL_QUERY = "SELECT * FROM `user` WHERE email = ?";
	private static final String UPDATE_QUERY =
			"UPDATE `user` SET username = ?, password = ?, email = ?, phone = ?, address = ?, role = ? WHERE userId = ?";
	private static final String DELETE_QUERY = "DELETE FROM `user` WHERE userId = ?";
	private static final String SELECT_ALL_QUERY = "SELECT * FROM `user`";

	@Override
	public int addUser(User user) {
		try (Connection con = Dbconnection.getConnection()) {
			if (con == null) return 0;
			try (PreparedStatement pstmt = con.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)) {
				pstmt.setString(1, user.getUsername());
				pstmt.setString(2, user.getPassword());
				pstmt.setString(3, user.getEmail());
				pstmt.setString(4, user.getPhone());
				pstmt.setString(5, user.getAddress());
				pstmt.setString(6, user.getRole());
				if (pstmt.executeUpdate() != 1) return 0;
				try (ResultSet keys = pstmt.getGeneratedKeys()) {
					return keys.next() ? keys.getInt(1) : 0;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@Override
	public User getUserByEmail(String email) {
		try (Connection con = Dbconnection.getConnection()) {
			if (con == null) return null;
			try (PreparedStatement pstmt = con.prepareStatement(SELECT_BY_EMAIL_QUERY)) {
				pstmt.setString(1, email);
				try (ResultSet rs = pstmt.executeQuery()) {
					return rs.next() ? mapUser(rs) : null;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public User getUser(int userId) {
		try (Connection con = Dbconnection.getConnection()) {
			if (con == null) return null;
			try (PreparedStatement pstmt = con.prepareStatement(SELECT_QUERY)) {
				pstmt.setInt(1, userId);
				try (ResultSet rs = pstmt.executeQuery()) {
					return rs.next() ? mapUser(rs) : null;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public void updateUser(User user) {
		String sql = UPDATE_QUERY;
		try (Connection con = Dbconnection.getConnection()) {
			if (con == null) return;
			try (PreparedStatement pstmt = con.prepareStatement(sql)) {
				pstmt.setString(1, user.getUsername());
				pstmt.setString(2, user.getPassword());
				pstmt.setString(3, user.getEmail());
				pstmt.setString(4, user.getPhone());
				pstmt.setString(5, user.getAddress());
				pstmt.setString(6, user.getRole());
				pstmt.setInt(7, user.getUserId());
				pstmt.executeUpdate();
			}
		} catch (Exception e) { e.printStackTrace(); }
	}

	@Override
	public void deleteUser(int userId) {
		try (Connection con = Dbconnection.getConnection()) {
			if (con == null) return;
			try (PreparedStatement pstmt = con.prepareStatement(DELETE_QUERY)) {
				pstmt.setInt(1, userId);
				pstmt.executeUpdate();
			}
		} catch (Exception e) { e.printStackTrace(); }
	}

	@Override
	public List<User> getAllUsers() {
		List<User> users = new ArrayList<>();
		try (Connection con = Dbconnection.getConnection()) {
			if (con == null) return users;
			try (PreparedStatement pstmt = con.prepareStatement(SELECT_ALL_QUERY);
					ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) users.add(mapUser(rs));
			}
		} catch (Exception e) { e.printStackTrace(); }
		return users;
	}

	private User mapUser(ResultSet rs) throws java.sql.SQLException {
		User user = new User();
		user.setUserId(rs.getInt("userId"));
		user.setUsername(rs.getString("username"));
		user.setPassword(rs.getString("password"));
		user.setEmail(rs.getString("email"));
		user.setPhone(rs.getString("phone"));
		user.setAddress(rs.getString("address"));
		user.setRole(rs.getString("role"));
		return user;
	}
}
