package MyPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AssetsDAO {
	static Connection con = DBConnection.conection();
	static ResultSet rs = null;
	static String  insertQuery = Query.insert;
	
	
	public static void insert(Assets asset) throws SQLException  {
		PreparedStatement pstmt = con.prepareStatement(insertQuery);
		pstmt.setString(1, asset.getName());
		pstmt.setString(2, asset.getCategory());
		pstmt.setString(3, asset.getAssetsType());
		pstmt.setLong(4, asset.getSerialNo());
		pstmt.setInt(5, asset.getQuantity());
		pstmt.setString(6, asset.getAssetsCondition());
		pstmt.setString(7, asset.getPurchaseDate());
		pstmt.setDouble(8, asset.getAssetsCost());
		pstmt.setString(9, asset.getVendor());
		pstmt.setString(10, asset.getWarrentyExpires());
		pstmt.setString(11, asset.getDepartment());
		pstmt.setString(12, asset.getAssetsLocation());
		pstmt.setString(13, asset.getDescription());
		
		pstmt.executeUpdate();
		pstmt.close();
		
	}
	
	public static void displayAll() throws SQLException {
		String displayAllQuery = Query.readAll;
		PreparedStatement pstmt = con.prepareStatement(displayAllQuery);
		rs = pstmt.executeQuery();
		while(rs.next()) {
			int Sno = rs.getInt("sno");
			String Name = rs.getString("name");
			String Category = rs.getString("category");
			String AssetsType = rs.getString("assetstype");
			long SerialNo = rs.getLong("serialno");
			int Quantity = rs.getInt("quantity");
			String AssetsCondition = rs.getString("assetscondition");
			String PurchaseDate = rs.getString("purchasedate");
			Double AssetsCost = rs.getDouble("assetscost");
			String Vendor = rs.getString("vendor");
			String WarrentyExpires = rs.getString("warrentyexpires");
			String Department = rs.getString("department");
			String AssetsLocation = rs.getString("assetslocation");
			String Description = rs.getString("description");
			
			System.out.println(Sno +" "+Name +" "+ Category+" "+ AssetsType+" "+ SerialNo +" "+
			Quantity+" "+ AssetsCondition+" "+ PurchaseDate +" "+AssetsCost+" "+Vendor+" "+ WarrentyExpires+" "+ Department+" "+
					AssetsLocation +" "+ Description);
		}
			
	}
			
			public static void display(int sno) throws SQLException {
				String displayQuery = Query.read;
				PreparedStatement pstmt = con.prepareStatement(displayQuery);
				pstmt.setInt(1, sno);
				rs = pstmt.executeQuery();
				if(rs.next()) {
					int Sno = rs.getInt("sno");
					String Name = rs.getString("name");
					String Category = rs.getString("category");
					String AssetsType = rs.getString("assetstype");
					long SerialNo = rs.getLong("serialno");
					int Quantity = rs.getInt("quantity");
					String AssetsCondition = rs.getString("assetscondition");
					String PurchaseDate = rs.getString("purchasedate");
					Double AssetsCost = rs.getDouble("assetscost");
					String Vendor = rs.getString("vendor");
					String WarrentyExpires = rs.getString("warrentyexpires");
					String Department = rs.getString("department");
					String AssetsLocation = rs.getString("assetslocation");
					String Description = rs.getString("description");
					
					System.out.println(Sno +" "+Name +" "+ Category+" "+ AssetsType+" "+ SerialNo +" "+
					Quantity+" "+ AssetsCondition+" "+ PurchaseDate +" "+AssetsCost+" "+Vendor+" "+ WarrentyExpires+" "+ Department+" "+
							AssetsLocation +" "+ Description);
				}
				else {
					System.out.println("no data");
				}
	}
			public static void delete(int sno) throws SQLException {
				String deleteQuery = Query.delete;
				PreparedStatement pstmt = con.prepareStatement(deleteQuery);
				pstmt.setInt(1, sno);
				int rowAffected = pstmt.executeUpdate();
				if(rowAffected>0)
				System.out.println("deleted");
				else
					System.out.println("not found");
				
		}
			public static void deleteAll() throws SQLException {
				String deleteAllQuery = Query.deleteAll;
				PreparedStatement pstmt = con.prepareStatement(deleteAllQuery);
				int rowAffected = pstmt.executeUpdate();
				if(rowAffected>0)
				System.out.println("deleted");
				else
					System.out.println("not found");
				
		}
}
