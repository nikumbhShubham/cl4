# ⚙️ Practical Guide: Power BI ETL Process & Database Construction

**Problem Statement:** Perform the Extraction Transformation and Loading (ETL) process to construct the database in the Sql server / Power BI.

This guide provides the exact steps to perform a complete ETL lifecycle using **Power Query** and how to construct the final **semantic data model / relational analytical model** (database schema) inside Power BI.

---

## 🛠️ Phase 1: Extraction (E)
*Goal: Pull data from external sources into the staging area (Power Query).*

1. Open Power BI Desktop.
2. Click **Get Data** on the Home ribbon.
3. Select your source (e.g., **Excel workbook** or **SQL Server**).
4. Select the tables you need from the Navigator window.
5. **CRITICAL STEP:** Instead of clicking "Load", click **Transform Data**.
6. This opens the **Power Query Editor**, which is the dedicated ETL tool inside Power BI.

---

## 🧹 Phase 2: Transformation (T)
*Goal: Clean, shape, and combine the data.*

Once in the Power Query Editor, perform the following standard transformations to prove ETL competency:

**A. Data Cleaning (Handling Nulls & Errors):**
1. Find a column that contains missing data.
2. **Safer Method:** Select the column -> Go to the **Transform** tab -> Select **Replace Values** (OR right-click the column and select **Replace Errors** depending on how the data is corrupted).
3. Replace the missing value with `0` or `Unknown` as needed. Click **OK**.

**B. Data Shaping (Changing Data Types):**
1. Look at the icon next to the column name (e.g., `ABC` for text, `123` for numbers).
2. Click the icon to change the Data Type. 
3. *Example:* Change a "Sales Date" column from Text to **Date**.

**C. Column Manipulation (Splitting Data):**
1. Select a column that contains combined data (e.g., "FirstName LastName").
2. On the Home tab, click **Split Column** -> **By Delimiter**.
3. Select **Space** as the delimiter and click OK. Now you have two separate columns.

**D. Combining Data (Merging Tables):**
*(This simulates joining data from different sources)*
1. Select your main table (e.g., `Sales`).   
2. On the Home tab, click **Merge Queries**.
3. Select the secondary table (e.g., `Products`) from the dropdown.
4. Click on the common column in both tables (e.g., `ProductID`) to create the relationship.
5. Click **OK**. Expand the new merged column to show the desired data (like `ProductName`).

---

## 📥 Phase 3: Loading (L)
*Goal: Push the cleaned data into the targeted database.*

1. Once all transformations are complete, look at the top-left corner of Power Query.
2. Click **Close & Apply**.
3. Power BI will now execute all your Power Query **M language** transformations and load the clean data into the internal VertiPaq engine. *(Excellent Viva Point: Emphasize that Power Query uses the M language!)*

---

## 🏗️ Phase 4: Constructing the Database (Data Modeling)
*Goal: Fulfill the "construct the database" requirement by building a Star/Snowflake Schema.*

1. On the far-left side of Power BI Desktop, click on the **Model view** (the icon with three interconnected boxes).
2. You will see your loaded tables represented as graphical boxes.
3. **Identify Fact and Dimension tables:**
   - *Fact Table:* Contains numbers/transactions (e.g., `Sales`).
   - *Dimension Tables:* Contains descriptive data (e.g., `Products`, `Customers`).
4. **Create Relationships (Primary Key to Foreign Key):**
   - Click and drag the `ProductID` column from the `Products` table.
   - Drop it onto the `ProductID` column in the `Sales` table.
5. Power BI will create a line connecting them. Double-click the line to ensure it is a **1-to-Many (1:*)** relationship (where the Dimension table is the '1' side, and the Fact table is the '*' side).
6. Repeat this for all dimension tables to construct a complete **Star Schema Database**.

**Final Viva Note:** By extracting data, cleaning it in Power Query, loading it, and linking the tables in Model View, you have successfully performed an ETL process and constructed a relational database schema within Power BI.

---

## 📊 Phase 5: Verification & Visualization (Crucial Proof)
*Goal: Prove to the examiner that the ETL and Model are working.*

1. Go to the **Report View** (Canvas icon on the far left).
2. Drag a **Bar Chart** visual onto the canvas.
3. Drag a descriptive column (like `ProductName`) from a Dimension table to the X-axis.
4. Drag a numerical column (like `SalesAmount`) from the Fact table to the Y-axis.
5. **Success:** If the chart generates accurately, it proves your ETL process was successful and your relational data model is working perfectly!
