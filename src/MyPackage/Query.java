package MyPackage;

public class Query {
	static String insert="INSERT INTO AMS.ASSETRACK (NAME,CATEGORY,ASSETSTYPE,SERIALNO,"
			+ "QUANTITY,ASSETSCONDITION,PURCHASEDATE,ASSETSCOST,VENDOR,WARRENTYEXPIRES,"
			+ "DEPARTMENT,ASSETSLOCATION,DESCRIPTION) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
	static String update = "UPDATE assetrack\r\n"
			+ "SET"
			+ "    name = ?"
			+ "    category = ?"
			+ "    assetstype = ?"
			+ "    serialno = ?"
			+ "    quantity = ?"
			+ "    assetscondition = ?"
			+ "    purchasedate = ?"
			+ "    assetscost = ?"
			+ "    vendor = ?"
			+ "    warrentyexpires = ?"
			+ "    department = ?"
			+ "    assetslocation = ?"
			+ "    description = ?"
			+ "WHERE sno = ?";
	
	static String updateName ="UPDATE AMS.ASSETRACK SET NAME = ? WHERE SNO=?" ;
	static String updateCategory ="UPDATE AMS.ASSETRACK SET CATEGORY = ? WHERE SNO=?" ;
	static String updateAssetsType ="UPDATE AMS.ASSETRACK SET ASSETSTYPE = ? WHERE SNO=?" ;
	static String updateSerialNo ="UPDATE AMS.ASSETRACK SET SERIALNO = ? WHERE SNO=?" ;
	static String updateQuantity ="UPDATE AMS.ASSETRACK SET QUANTITY = ? WHERE SNO=?" ;
	static String updateAssetsCondition ="UPDATE AMS.ASSETRACK SET ASSETSCONDITION = ? WHERE SNO=?" ;
	static String updatePurchaseDate ="UPDATE AMS.ASSETRACK SET PURCHASEDATE = ? WHERE SNO=?" ;
	static String updateAssetsCost ="UPDATE AMS.ASSETRACK SET ASSETSCOST = ? WHERE SNO=?" ;
	static String updateVendor ="UPDATE AMS.ASSETRACK SET VENDOR = ? WHERE SNO=?" ;
	static String updateWarrentyExpires ="UPDATE AMS.ASSETRACK SET WARRENTYEXPIRES = ? WHERE SNO=?" ;
	static String updateDepartment ="UPDATE AMS.ASSETRACK SET DEPARTMENT = ? WHERE SNO=?" ;
	static String updateAssetsLocation ="UPDATE AMS.ASSETRACK SET ASSETSLOCATION = ? WHERE SNO=?" ;
	static String updateDescription ="UPDATE AMS.ASSETRACK SET DESCRIPTION = ? WHERE SNO=?" ;

	static String delete ="DELETE FROM AMS.ASSETRACK WHERE SNO = ? ";
	static String deleteAll ="DELETE FROM AMS.ASSETRACK";
	static String read="SELECT * FROM AMS.ASSETRACK WHERE SNO = ? ";
	static String readAll="SELECT * FROM AMS.ASSETRACK";
	
}
