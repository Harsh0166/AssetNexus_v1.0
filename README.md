# AssetNexus_v1.0 ( Asset Management System (Java + JDBC + MySQL))

Console-based Asset Management System using Java, JDBC, DAO pattern, and MySQL (MariaDB via XAMPP) in Eclipse, built as the backend foundation before adding a Swing GUI.

## Features & Structure
- `DBConnection.java` — JDBC connection to `ams` schema (`localhost:3306`)
- `Query.java` — SQL query constants
- `Assets.java` — Model class for the 14-column `assetrack` record
- `AssetsDAO.java` — Insert, read all (with empty check), read by `sno`, delete/delete all, and per-field updates
- `Test.java` — Menu-driven CLI (`1`–`7` + `14`-option update submenu)

## Database Setup
```sql
CREATE DATABASE IF NOT EXISTS ams;
USE ams;

CREATE TABLE IF NOT EXISTS assetrack (
    sno INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100), category VARCHAR(100), assetstype VARCHAR(100),
    serialno BIGINT, quantity INT, assetscondition VARCHAR(50),
    purchasedate VARCHAR(50), assetscost DOUBLE, vendor VARCHAR(100),
    warrentyexpires VARCHAR(50), department VARCHAR(100),
    assetslocation VARCHAR(100), description TEXT
);


```
## Run
1. Start MySQL in XAMPP (`3306`), open the project in Eclipse, and attach **MySQL Connector/J** to the Build Path.
2. Check credentials in `DBConnection.java`, then run `Test.java`.
