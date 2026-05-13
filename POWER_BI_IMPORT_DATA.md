# 📊 Practical Guide: Import Data from Different Sources

**Problem Statement:** Import Data from different Sources such as (Excel, Sql Server, Oracle, Odata etc.) and load in targeted system.

In Power BI, the "Targeted System" refers to the Power BI Data Model (the internal VertiPaq in-memory database). Here is the perfect, step-by-step procedure to perform this task for all required sources.

---

## 🟢 Step 1: Initial Setup
1. Launch **Power BI Desktop**.
2. Close the welcome splash screen.
3. On the **Home** ribbon at the top, locate the **Get Data** icon.

---

## 🟢 Step 2: Extracting from Excel (Unstructured Source)
1. Click **Get Data** and select **Excel workbook**.
2. A file explorer window will open. Navigate to your dataset (e.g., `Financial_Sample.xlsx`) and click **Open**.
3. The **Navigator** window will appear. 
4. Check the box next to the sheets or tables you want to import (e.g., `Sheet1`).
5. A preview of the data will appear on the right side.
6. Click **Load** to import it directly into the targeted system.

---

## 🟢 Step 3: Extracting from SQL Server (Relational Source)
1. Click **Get Data** and select **SQL Server**.
2. A prompt will appear asking for server details.
3. **Server:** Enter the server name (e.g., `localhost` or `SQLEXPRESS`).
4. **Database:** (Optional) Enter the database name (e.g., `AdventureWorks`).
5. **Data Connectivity Mode:** 
   - Select **Import** (This copies the data into Power BI's targeted system, which is standard for ETL).

**🎓 Viva Booster: Import vs DirectQuery**
| Feature | Import Mode | DirectQuery |
| :--- | :--- | :--- |
| **Storage** | Data is stored inside Power BI | Live connection to the database |
| **Speed** | Faster (In-memory VertiPaq) | Depends on Database performance |
| **Use Case** | Used in ETL & Data Shaping | Used in real-time systems (No ETL) |
6. Click **OK**.
7. If asked for authentication, select **Windows** (for local auth) or **Database** (enter username/password) and click **Connect**.
8. In the Navigator, select the required tables and click **Load**.

---

## 🟢 Step 4: Extracting from Oracle (Enterprise Relational Source)
*Note: This requires the **Oracle Instant Client / ODAC drivers** to be installed on the machine.*
1. Click **Get Data**, select **More...**, search for **Oracle Database**, and click **Connect**.
2. **Server:** Enter the Oracle server address or TNS name.
3. Click **OK**.
4. Enter your Oracle Database credentials (Username and Password) and click **Connect**.
5. Select the required tables from the Navigator and click **Load**.

---

## 🟢 Step 5: Extracting from OData Feed (Web Service Source)
OData (Open Data Protocol) is a standard for building and consuming RESTful APIs.
1. Click **Get Data**, select **More...**, search for **OData Feed**, and click **Connect**.
2. A prompt will ask for the URL.
3. Enter a valid OData URL (e.g., `https://services.odata.org/V3/Northwind/Northwind.svc/`).
4. Click **OK**.
5. The Navigator will display the tables available from the web service (e.g., `Customers`, `Orders`).
6. Select the tables you need and click **Load**.

---

## 🟢 Step 6: Loading into the Targeted System
Once you click **Load** for any of the above sources, Power BI executes the query.
1. A dialog box saying **"Loading data to model..."** will appear.
2. The data is now physically imported and stored in Power BI's internal columnar database (the Targeted System).
3. **Verification:** Look at the **Data pane** on the far right side of the screen. You will see all the tables and columns you imported from Excel, SQL Server, Oracle, and OData listed there, ready for use.
