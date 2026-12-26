package MyPackage;

import java.sql.SQLException;

public class Test {
	public static void main(String[] args) {
		Assets a1 = new Assets("a","a","a",1,1,
				"a","a",1.1,"a","a","a","a","a");
		try {
			AssetsDAO.insert(a1);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
