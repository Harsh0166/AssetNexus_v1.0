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
			
	public static void updateName(int sno ,String name) throws SQLException {
		String updateNameQuery = Query.updateName;
		PreparedStatement pstmt = con.prepareStatement(updateNameQuery);
		pstmt.setString(1,name);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("name updated");
			else
				System.out.println("not found");
	}
	
	public static void updateCategory(int sno ,String category) throws SQLException {
		String updateCategoryQuery = Query.updateCategory;
		PreparedStatement pstmt = con.prepareStatement(updateCategoryQuery);
		pstmt.setString(1,category);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("category updated");
			else
				System.out.println("not found");
	}
	public static void updateAssetsType(int sno ,String assetsType) throws SQLException {
		String updateAssetsTypeQuery = Query.updateAssetsType;
		PreparedStatement pstmt = con.prepareStatement(updateAssetsTypeQuery);
		pstmt.setString(1,assetsType);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("assetstype updated");
			else
				System.out.println("not found");
	}
	public static void updateSerialNo(int sno ,long SerialNo) throws SQLException {
		String updateSerialNoQuery = Query.updateSerialNo;
		PreparedStatement pstmt = con.prepareStatement(updateSerialNoQuery);
		pstmt.setLong(1,SerialNo);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("serialno updated");
			else
				System.out.println("not found");
	}
	public static void updateQuantity(int sno ,int quantity) throws SQLException {
		String updateQuantityQuery = Query.updateQuantity;
		PreparedStatement pstmt = con.prepareStatement(updateQuantityQuery);
		pstmt.setInt(1,quantity);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("quantity updated");
			else
				System.out.println("not found");
	}
	public static void updateAssetsConditon(int sno ,String assetscondition) throws SQLException {
		String updateAssetsConditionQuery = Query.updateAssetsCondition;
		PreparedStatement pstmt = con.prepareStatement(updateAssetsConditionQuery);
		pstmt.setString(1,assetscondition);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("assetscondition updated");
			else
				System.out.println("not found");
	}
	public static void updatePurchaseDate(int sno ,String purchasedate) throws SQLException {
		String updatePurchaseDateQuery = Query.updatePurchaseDate;
		PreparedStatement pstmt = con.prepareStatement(updatePurchaseDateQuery);
		pstmt.setString(1,purchasedate);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("purchasedate updated");
			else
				System.out.println("not found");
	}
	public static void updateAssetsCost(int sno ,double assetscost) throws SQLException {
		String updateAssetsCostQuery = Query.updateAssetsCost;
		PreparedStatement pstmt = con.prepareStatement(updateAssetsCostQuery);
		pstmt.setDouble(1,assetscost);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("assetscost updated");
			else
				System.out.println("not found");
	}
	public static void updateVendor(int sno ,String vendor) throws SQLException {
		String updateVendorQuery = Query.updateVendor;
		PreparedStatement pstmt = con.prepareStatement(updateVendorQuery);
		pstmt.setString(1,vendor);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("vendor updated");
			else
				System.out.println("not found");
	}
	public static void updateWarrentyExpires(int sno ,String warrentyexp) throws SQLException {
		String updateWarrentyExpiresQuery = Query.updateWarrentyExpires;
		PreparedStatement pstmt = con.prepareStatement(updateWarrentyExpiresQuery);
		pstmt.setString(1,warrentyexp);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("warrentyexpires updated");
			else
				System.out.println("not found");
	}
	public static void updateDepartment(int sno ,String dept) throws SQLException {
		String updateDepartmentQuery = Query.updateDepartment;
		PreparedStatement pstmt = con.prepareStatement(updateDepartmentQuery);
		pstmt.setString(1,dept);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("department updated");
			else
				System.out.println("not found");
	}
	public static void updateAssetsLocation(int sno ,String name) throws SQLException {
		String updateAssetsLocationQuery = Query.updateAssetsLocation;
		PreparedStatement pstmt = con.prepareStatement(updateAssetsLocationQuery);
		pstmt.setString(1,name);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("name updated");
			else
				System.out.println("not found");
	}
	public static void updateDescription(int sno ,String desc) throws SQLException {
		String updateDescriptionQuery = Query.updateDescription;
		PreparedStatement pstmt = con.prepareStatement(updateDescriptionQuery);
		pstmt.setString(1,desc);
		pstmt.setInt(2, sno);
		int rowAffected = pstmt.executeUpdate();
		if(rowAffected>0)
			System.out.println("description updated");
			else
				System.out.println("not found");
	}
	
	
	
	
	
	
	
	
	
}
