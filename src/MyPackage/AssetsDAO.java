package MyPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class AssetsDAO {
	static Connection con = DBConnection.conection();
	static String  query = Query.insert;
	
	public static void insert(Assets asset) throws SQLException  {
		PreparedStatement pstmt = con.prepareStatement(query);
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
}
