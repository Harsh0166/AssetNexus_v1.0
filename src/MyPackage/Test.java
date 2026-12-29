package MyPackage;

import java.sql.SQLException;
import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		
		Scanner sc =  new Scanner(System.in);
		boolean menucon =true;

		try {

			while(menucon) {
				System.out.println("1.Insert Expense \n2.Delete Expense"
					+ " \n3.Delete All Expense \n4.Show All Expense \n5.Show One Expense"
					+ "\n6.Update Expense \n7.Exit");
			
				int option=sc.nextInt();
			
				switch(option){
				case 1: 	
					String Name = sc.next();
					String Category = sc.next();
					String AssetsType= sc.next();
					long SerialNo= sc.nextLong();
					int Quantity= sc.nextInt();
					String AssetsCondition= sc.next();
					String PurchaseDate= sc.next();
					Double AssetsCost= sc.nextDouble();
					String Vendor= sc.next();
					String WarrentyExpires= sc.next();
					String Department= sc.next();
					String AssetsLocation= sc.next();
					String Description= sc.next();
					
					Assets a1 = new Assets(Name,Category,AssetsType,SerialNo,Quantity,
							AssetsCondition,PurchaseDate,AssetsCost,Vendor,WarrentyExpires
							,Department,AssetsLocation,Description);
					AssetsDAO.insert(a1);
					System.out.println("Data Inserted");
					
					break;
					
				case 2:
					System.out.println("Enter sno to Delete");
					int sno = sc.nextInt();
					AssetsDAO.delete(sno);
					break;
					
				case 3:
					AssetsDAO.deleteAll();
					System.out.println("All Data Deleted");
					break;
					
				case 4:
					AssetsDAO.displayAll();
					break;
					
				case 5: 
					System.out.println("Enter sno to Get Date");
					int sno2 = sc.nextInt();
					AssetsDAO.display(sno2);
					break;
					
				case 6:
					System.out.println("Enter sno to Update Date");
					int sno3 = sc.nextInt();
					AssetsDAO.display(sno3);
					
					boolean updatecon = true;
					while(updatecon) {
						System.out.println("1.	Name;\r\n"
								+ "2.	Category;\r\n"
								+ "3.	AssetsType;\r\n"
								+ "4.	SerialNo;\r\n"
								+ "5.	Quantity;\r\n"
								+ "6.	AssetsCondition;\r\n"
								+ "7.	PurchaseDate;\r\n"
								+ "8.	AssetsCost;\r\n"
								+ "9.	Vendor;\r\n"
								+ "10.	WarrentyExpires;\r\n"
								+ "11.	Department;\r\n"
								+ "12.	AssetsLocation;\r\n"
								+ "13.	Description \r\n"
								+ "14. Exit");
						int updateOpt=sc.nextInt();
						switch(updateOpt) {
							case 1:
								String name = sc.next();
								AssetsDAO.updateName(sno3, name);
								break;
								
							case 2:
								String category = sc.next();
								AssetsDAO.updateCategory(sno3, category);
								break;
							case 3:
								String assetsType = sc.next();
								AssetsDAO.updateAssetsType(sno3, assetsType);
								break;
							case 4:
								long serialno = sc.nextLong();
								AssetsDAO.updateSerialNo(sno3, serialno);
								break;
							case 5:
								int quantity = sc.nextInt();
								AssetsDAO.updateQuantity(sno3, quantity);
								break;
							case 6:
								String assetscon = sc.next();
								AssetsDAO.updateAssetsConditon(sno3, assetscon);
								break;
							case 7:
								String purchasedate = sc.next();
								AssetsDAO.updatePurchaseDate(sno3, purchasedate);
								break;
							case 8:
								double assetscost = sc.nextDouble();
								AssetsDAO.updateAssetsCost(sno3, assetscost);
								break;
							case 9:
								String vendor = sc.next();
								AssetsDAO.updateVendor(sno3, vendor);
								break;
							case 10:
								String warrentyexp = sc.next();
								AssetsDAO.updateWarrentyExpires(sno3, warrentyexp);
								break;
							case 11:
								String dept = sc.next();
								AssetsDAO.updateDepartment(sno3, dept);
								break;
							case 12:	
								String assetsloc = sc.next();
								AssetsDAO.updateAssetsLocation(sno3, assetsloc);
								break;
							case 13:
								String desc = sc.next();
								AssetsDAO.updateDescription(sno3, desc);
								break;
							case 14:
								updatecon =false;
								break;
								
							default: System.out.println("invalid update option");
								
						}

					}
					break;
					
				case 7: 
					menucon=false;
					break;
					
				default: System.out.println("invalid input");

				}
			
			}
						
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
}
