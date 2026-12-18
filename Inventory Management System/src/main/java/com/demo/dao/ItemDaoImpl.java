package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Item;
import com.demo.util.DBConnection;

public class ItemDaoImpl implements ItemDao {

	@Override
	public boolean addItem(Item item) throws Exception {
		String sql = "INSERT INTO items(item_name,quantity,price) VALUES(?,?,?)";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, item.getItemName());
			ps.setInt(2, item.getQuantity());
			ps.setDouble(3, item.getPrice());

			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public List<Item> getAllItems() throws Exception {
		List<Item> list = new ArrayList<>();
		String sql = "SELECT * FROM items ORDER BY id DESC";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(mapItem(rs));
			}
		}
		return list;
	}

	@Override
	public Item getItemById(int id) throws Exception {
		String sql = "SELECT * FROM items WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapItem(rs);
				}
			}
		}
		return null;
	}

	@Override
	public boolean updateItem(Item item) throws Exception {
		String sql = "UPDATE items SET item_name=?, quantity=?, price=? WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, item.getItemName());
			ps.setInt(2, item.getQuantity());
			ps.setDouble(3, item.getPrice());
			ps.setInt(4, item.getId());

			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public boolean deleteItem(int id) throws Exception {
		String sql = "DELETE FROM items WHERE id=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, id);

			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public boolean isNameExists(String name, int excludeId) throws Exception {
		String sql = "SELECT id FROM items WHERE item_name=? AND id<>?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, name);
			ps.setInt(2, excludeId);

			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	// converts one ResultSet row into an Item object
	private Item mapItem(ResultSet rs) throws SQLException {
		Item i = new Item();
		i.setId(rs.getInt("id"));
		i.setItemName(rs.getString("item_name"));
		i.setQuantity(rs.getInt("quantity"));
		i.setPrice(rs.getDouble("price"));
		return i;
	}
}