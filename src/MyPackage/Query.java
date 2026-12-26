package MyPackage;

public class Query {
	static String insert="INSERT INTO AMS.ASSETRACK (NAME,CATEGORY,ASSETSTYPE,SERIALNO,"
			+ "QUANTITY,ASSETSCONDITION,PURCHASEDATE,ASSETSCOST,VENDOR,WARRENTYEXPIRES,"
			+ "DEPARTMENT,ASSETSLOCATION,DESCRIPTION) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
	static String update = "";
	static String delete ="SELECT * FROM ASSETRACK WHERE SNO = ? ";
	static String read="";
	static String readAll="SELECT * FROM ASSETRACK";
}
