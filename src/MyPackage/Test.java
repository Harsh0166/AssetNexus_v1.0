package MyPackage;

import java.sql.SQLException;

public class Test {
	public static void main(String[] args) {
		Assets a1 = new Assets("a","a","a",1,1,
				"a","a",1.1,"a","a","a","a","a");
		try {
//			AssetsDAO.insert(a1);
//			System.out.println("inserted");
			
			AssetsDAO.displayAll();
			
//			AssetsDAO.display(4);
			
//			AssetsDAO.delete(4);
			
//			AssetsDAO.deleteAll();
			
//			AssetsDAO.displayAll();

			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
