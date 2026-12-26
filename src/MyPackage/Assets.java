package MyPackage;

public class Assets {
	int Sno;
	String Name;
	String Category;
	String AssetsType;
	long SerialNo;
	int Quantity;
	String AssetsCondition;
	String PurchaseDate;
	Double AssetsCost;
	String Vendor;
	String WarrentyExpires;
	String Department;
	String AssetsLocation;
	String Description;
	
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getCategory() {
		return Category;
	}
	public void setCategory(String category) {
		Category = category;
	}
	public String getAssetsType() {
		return AssetsType;
	}
	public void setAssetsType(String assetsType) {
		AssetsType = assetsType;
	}
	public long getSerialNo() {
		return SerialNo;
	}
	public void setSerialNo(long serialNo) {
		SerialNo = serialNo;
	}
	public int getQuantity() {
		return Quantity;
	}
	public void setQuantity(int quantity) {
		Quantity = quantity;
	}
	public String getAssetsCondition() {
		return AssetsCondition;
	}
	public void setAssetsCondition(String assetsCondition) {
		AssetsCondition = assetsCondition;
	}
	public String getPurchaseDate() {
		return PurchaseDate;
	}
	public void setPurchaseDate(String purchaseDate) {
		PurchaseDate = purchaseDate;
	}
	public Double getAssetsCost() {
		return AssetsCost;
	}
	public void setAssetsCost(Double assetsCost) {
		AssetsCost = assetsCost;
	}
	public String getVendor() {
		return Vendor;
	}
	public void setVendor(String vendor) {
		Vendor = vendor;
	}
	public String getWarrentyExpires() {
		return WarrentyExpires;
	}
	public void setWarrentyExpires(String warrentyExpires) {
		WarrentyExpires = warrentyExpires;
	}
	public String getDepartment() {
		return Department;
	}
	public void setDepartment(String department) {
		Department = department;
	}
	public String getAssetsLocation() {
		return AssetsLocation;
	}
	public void setAssetsLocation(String assetsLocation) {
		AssetsLocation = assetsLocation;
	}
	public String getDescription() {
		return Description;
	}
	public void setDescription(String description) {
		Description = description;
	}
	
	Assets(){
		
	}
	
	Assets(String Name, String Category,String AssetsType,long SerialNo,int Quantity,
			String AssetsCondition,String PurchaseDate,Double AssetsCost,String Vendor,
			String WarrentyExpires,String Department,String AssetsLocation,String Description){
		setName(Name);
		setCategory(Category);
		setAssetsType(AssetsType);
		setSerialNo(SerialNo);
		setQuantity(Quantity);
		setAssetsCondition(AssetsCondition);
		setPurchaseDate(PurchaseDate);
		setAssetsCost(AssetsCost);
		setVendor(Vendor);
		setWarrentyExpires(WarrentyExpires);
		setDepartment(Department);
		setAssetsLocation(AssetsLocation);
		setDescription(Description);
	}
	
}
