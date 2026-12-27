package MyPackage;

public class Query {
	static String insert="INSERT INTO AMS.ASSETRACK (NAME,CATEGORY,ASSETSTYPE,SERIALNO,"
			+ "QUANTITY,ASSETSCONDITION,PURCHASEDATE,ASSETSCOST,VENDOR,WARRENTYEXPIRES,"
			+ "DEPARTMENT,ASSETSLOCATION,DESCRIPTION) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
	static String update = "";
	static String delete ="DELETE FROM AMS.ASSETRACK WHERE SNO = ? ";
	static String deleteAll ="DELETE FROM AMS.ASSETRACK";
	static String read="SELECT * FROM AMS.ASSETRACK WHERE SNO = ? ";
	static String readAll="SELECT * FROM AMS.ASSETRACK";
}
