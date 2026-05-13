# Complete Power BI Viva / Interview / Practical Question Guide

# Introduction

This guide contains the most important Power BI questions and answers that may be asked during:

* College Practical Viva
* External Viva
* Lab Exams
* Mini Projects
* ETL Practical Evaluation
* Data Analytics Viva
* Placement Interviews

The guide covers:

* Basics of Power BI
* ETL Concepts
* Power Query
* Data Modeling
* DAX
* Visualizations
* SQL Integration
* Power BI Service
* Data Warehousing Concepts
* Performance Optimization
* Real-world Scenarios

---

# SECTION 1 — BASIC POWER BI QUESTIONS

# 1. What is Power BI?

Power BI is a Business Intelligence and Data Visualization tool developed by Microsoft.

It is used to:

* analyze data
* create dashboards
* generate reports
* perform ETL operations
* build data models
* share business insights

---

# 2. What are the main components of Power BI?

| Component        | Purpose                    |
| ---------------- | -------------------------- |
| Power BI Desktop | Report creation and ETL    |
| Power BI Service | Cloud sharing platform     |
| Power BI Mobile  | Mobile dashboard access    |
| Power Query      | Data transformation engine |
| Power Pivot      | Data modeling engine       |
| Power View       | Visualization layer        |

---

# 3. What are the views available in Power BI Desktop?

| View        | Purpose                      |
| ----------- | ---------------------------- |
| Report View | Create charts and dashboards |
| Data View   | View imported data           |
| Model View  | Create relationships         |

---

# 4. What is Business Intelligence?

Business Intelligence (BI) is the process of:

* collecting
* analyzing
* visualizing
* interpreting

business data for decision making.

---

# 5. Difference between Excel and Power BI?

| Excel                 | Power BI                   |
| --------------------- | -------------------------- |
| Spreadsheet Tool      | BI Tool                    |
| Small datasets        | Large datasets             |
| Manual analysis       | Automated dashboards       |
| Limited visualization | Advanced visualization     |
| Slower with big data  | Optimized analytics engine |

---

# SECTION 2 — ETL QUESTIONS

# 6. What is ETL?

ETL stands for:

* Extract
* Transform
* Load

It is used to move and process data from source systems into analytical systems.

---

# 7. Explain ETL Process in Power BI.

| Stage     | Description                                  |
| --------- | -------------------------------------------- |
| Extract   | Import data from sources                     |
| Transform | Clean and shape data using Power Query       |
| Load      | Load processed data into Power BI Data Model |

---

# 8. What is Power Query?

Power Query is the ETL engine of Power BI.

It is used for:

* data cleaning
* filtering
* merging
* splitting columns
* removing duplicates
* changing data types

---

# 9. What transformations can be performed in Power Query?

Examples:

* Remove duplicates
* Replace null values
* Merge queries
* Append queries
* Filter rows
* Sort rows
* Split columns
* Group by
* Change data types

---

# 10. Difference between Merge and Append?

| Merge                  | Append               |
| ---------------------- | -------------------- |
| Combines columns       | Combines rows        |
| Similar to JOIN        | Similar to UNION     |
| Horizontal combination | Vertical combination |

---

# 11. What is data cleansing?

Data cleansing means:

* removing duplicates
* fixing null values
* correcting formats
* removing invalid data

---

# SECTION 3 — DATA SOURCES QUESTIONS

# 12. What data sources does Power BI support?

Power BI supports:

* Excel
* SQL Server
* Oracle
* MySQL
* PostgreSQL
* OData
* CSV
* JSON
* SharePoint
* Web APIs
* Azure
* Hadoop

---

# 13. What is OData?

OData (Open Data Protocol) is a web-based protocol used to access data over HTTP.

---

# 14. Difference between Structured and Unstructured Data?

| Structured Data           | Unstructured Data    |
| ------------------------- | -------------------- |
| Organized in rows/columns | No fixed structure   |
| SQL databases             | Images, videos, text |
| Easy querying             | Harder processing    |

---

# 15. What is a relational database?

A relational database stores data in related tables connected using keys.

Example:

* Student Table
* Course Table
* Enrollment Table

connected using IDs.

---

# SECTION 4 — DATA MODELING QUESTIONS

# 16. What is Data Modeling?

Data modeling means creating relationships between tables for analytical processing.

---

# 17. What is a relationship in Power BI?

A relationship connects tables using common columns.

Example:

ProductID in:

* Products table
* Sales table

---

# 18. Types of Relationships in Power BI

| Relationship | Meaning                        |
| ------------ | ------------------------------ |
| One-to-One   | One record matches one         |
| One-to-Many  | One parent, many children      |
| Many-to-Many | Multiple records on both sides |

---

# 19. What is a Primary Key?

A Primary Key uniquely identifies each record.

Example:

StudentID

---

# 20. What is a Foreign Key?

A Foreign Key references a Primary Key from another table.

---

# 21. What is Star Schema?

Star Schema contains:

* One Fact Table
* Multiple Dimension Tables

connected using relationships.

---

# 22. What is Snowflake Schema?

Snowflake Schema is a normalized version of Star Schema.

Dimension tables are further divided.

---

# 23. Difference between Star and Snowflake Schema?

| Star Schema    | Snowflake Schema |
| -------------- | ---------------- |
| Simpler        | Complex          |
| Faster queries | More joins       |
| Denormalized   | Normalized       |

---

# SECTION 5 — DAX QUESTIONS

# 24. What is DAX?

DAX stands for:

Data Analysis Expressions.

It is the formula language used in Power BI.

---

# 25. Difference between Calculated Column and Measure?

| Calculated Column     | Measure                |
| --------------------- | ---------------------- |
| Stored in table       | Calculated dynamically |
| Row-level calculation | Aggregate calculation  |
| Uses more memory      | More efficient         |

---

# 26. Example of DAX Measure

```DAX
Total Sales = SUM(Sales[Amount])
```

---

# 27. Example of Calculated Column

```DAX
Grade = IF(Student[Marks] >= 80, "A", "B")
```

---

# 28. What is CALCULATE() in DAX?

CALCULATE modifies filter context.

Example:

```DAX
HighSales = CALCULATE(SUM(Sales[Amount]), Sales[Amount] > 1000)
```

---

# 29. What is Filter Context?

Filter context means the active filters affecting calculations.

---

# 30. What is Row Context?

Row context means calculations performed row-by-row.

---

# SECTION 6 — VISUALIZATION QUESTIONS

# 31. What visualizations are available in Power BI?

Examples:

* Bar Chart
* Pie Chart
* Line Chart
* Table
* Matrix
* Map
* KPI
* Card
* Slicer
* Gauge

---

# 32. What is a Dashboard?

A dashboard is a single-page visualization showing important business metrics.

---

# 33. Difference between Report and Dashboard?

| Report             | Dashboard          |
| ------------------ | ------------------ |
| Multiple pages     | Single page        |
| Detailed analysis  | Summary view       |
| Created in Desktop | Usually in Service |

---

# 34. What is a Slicer?

A slicer is a visual filter used for interactive filtering.

---

# 35. What is Drill Down?

Drill Down allows viewing detailed hierarchical data.

Example:

Year → Month → Day

---

# 36. What is Conditional Formatting?

Conditional formatting changes visual appearance based on values.

Example:

* High sales → Green
* Low sales → Red

---

# SECTION 7 — SQL & DATABASE QUESTIONS

# 37. Difference between SQL Server and Power BI?

| SQL Server      | Power BI              |
| --------------- | --------------------- |
| Database system | Visualization/BI tool |
| Stores data     | Analyzes data         |
| Query execution | Reporting             |

---

# 38. What is SQL?

SQL stands for Structured Query Language.

Used for:

* storing
* retrieving
* updating
* deleting data

---

# 39. Difference between WHERE and HAVING?

| WHERE                | HAVING              |
| -------------------- | ------------------- |
| Filters rows         | Filters groups      |
| Used before GROUP BY | Used after GROUP BY |

---

# 40. What is JOIN?

JOIN combines rows from multiple tables.

Types:

* INNER JOIN
* LEFT JOIN
* RIGHT JOIN
* FULL JOIN

---

# SECTION 8 — POWER BI SERVICE QUESTIONS

# 41. What is Power BI Service?

Power BI Service is the cloud platform used to:

* publish reports
* share dashboards
* collaborate
* schedule refreshes

---

# 42. What is Gateway in Power BI?

Gateway connects on-premise data sources to Power BI Service.

---

# 43. What is Scheduled Refresh?

Scheduled Refresh automatically updates Power BI datasets.

---

# 44. Difference between Import and DirectQuery?

| Import                  | DirectQuery             |
| ----------------------- | ----------------------- |
| Data stored in Power BI | Live connection         |
| Faster performance      | Real-time data          |
| Better for ETL          | Better for live systems |

---

# SECTION 9 — PERFORMANCE QUESTIONS

# 45. How to improve Power BI performance?

Methods:

* Remove unused columns
* Use star schema
* Reduce data size
* Use measures instead of calculated columns
* Optimize DAX
* Avoid unnecessary visuals

---

# 46. Why is Star Schema preferred?

Because:

* faster queries
* simpler relationships
* optimized analytics

---

# 47. Why avoid too many calculated columns?

Calculated columns consume memory because values are stored physically.

Measures are more efficient.

---

# SECTION 10 — PRACTICAL/VIVA SCENARIO QUESTIONS

# 48. Explain your ETL practical.

Sample Answer:

“We extracted data from Excel, SQL Server, Oracle, and OData sources using Get Data. We performed transformations like removing nulls, changing datatypes, splitting columns, and merging tables using Power Query Editor. Finally, we loaded the processed data into Power BI Data Model and created relationships and dashboards.”

---

# 49. Why did you use Transform Data instead of Load?

Because ETL requires preprocessing and cleaning before loading into the target system.

---

# 50. What is the Targeted System in Power BI?

The targeted system is:

Power BI Data Model (VertiPaq in-memory engine).

---

# 51. What happens when you click Close & Apply?

Power BI executes all Power Query transformations and loads transformed data into the data model.

---

# 52. Why are relationships important?

Relationships allow:

* cross-table analysis
* filtering
* aggregations
* dashboard analytics

---

# 53. Why use Power BI instead of Excel?

Power BI handles:

* large datasets
* interactive dashboards
* advanced ETL
* data modeling
* cloud sharing

better than Excel.

---

# SECTION 11 — ADVANCED QUESTIONS

# 54. What is VertiPaq?

VertiPaq is Power BI’s in-memory columnar storage engine.

It compresses and stores imported datasets efficiently.

---

# 55. What is Query Folding?

Query Folding pushes transformations back to the source database to improve performance.

---

# 56. What is Incremental Refresh?

Incremental Refresh updates only new/changed data instead of reloading entire dataset.

---

# 57. What is Data Warehouse?

A Data Warehouse is a centralized repository for analytical data.

---

# 58. Difference between OLTP and OLAP?

| OLTP                   | OLAP                  |
| ---------------------- | --------------------- |
| Transaction processing | Analytical processing |
| Fast inserts/updates   | Complex analysis      |
| Operational systems    | BI systems            |

---

# 59. What is normalization?

Normalization reduces data redundancy by dividing tables.

---

# 60. What is denormalization?

Denormalization combines tables for faster analytics.

---

# SECTION 12 — VERY IMPORTANT PRACTICAL QUESTIONS

# 61. Which step represents Loading in ETL?

Clicking:

Close & Apply

represents Loading.

---

# 62. Which component performs ETL in Power BI?

Power Query Editor.

---

# 63. Which language is used in Power Query?

M Language.

---

# 64. Which language is used for calculations in Power BI?

DAX.

---

# 65. Difference between M Language and DAX?

| M Language          | DAX                     |
| ------------------- | ----------------------- |
| ETL transformations | Analytical calculations |
| Used in Power Query | Used in Data Model      |

---

# 66. What are Fact Tables?

Fact tables contain measurable business data.

Example:

Sales Amount

---

# 67. What are Dimension Tables?

Dimension tables contain descriptive attributes.

Example:

Product, Customer, Department

---

# SECTION 13 — COMMON ERRORS

# 68. SQL Server Connection Failed

Possible reasons:

* SQL Server service stopped
* Wrong server name
* Authentication issue

---

# 69. Why are relationships not forming?

Possible reasons:

* datatype mismatch
* duplicate primary keys
* null values

---

# 70. Why is data refresh failing?

Possible reasons:

* source unavailable
* gateway issue
* authentication expired

---

# SECTION 14 — SHORT ONE-LINE QUESTIONS

# 71. What is KPI?

Key Performance Indicator.

---

# 72. What is Data Analytics?

Process of analyzing data for insights.

---

# 73. What is Self-Service BI?

Users creating reports without coding.

---

# 74. What is a Dataset?

Collection of imported data tables.

---

# 75. What is a Workspace?

Collaboration area in Power BI Service.

---

# 76. What is a Report?

Collection of interactive visualizations.

---

# 77. What is a Card Visual?

Displays a single important metric.

---

# 78. What is a Matrix Visual?

Advanced tabular visualization with grouping.

---

# 79. What is Drill Through?

Navigate from summary to detailed report.

---

# 80. What is Bookmark?

Saves report state and navigation.

---

# FINAL VIVA TIPS

# Tip 1

Always explain ETL in sequence:

Extract → Transform → Load

---

# Tip 2

Remember:

* Power Query → ETL
* DAX → Calculations
* Model View → Relationships

---

# Tip 3

For practical viva, always mention:

“Power BI internally stores imported data in VertiPaq engine.”

---

# Tip 4

If asked:

“Why use Power BI?”

Answer:

“Power BI provides powerful ETL, data modeling, interactive dashboards, cloud integration, and high-performance analytics.”

---

# Tip 5

Always differentiate:

| Feature       | Tool        |
| ------------- | ----------- |
| ETL           | Power Query |
| Visualization | Report View |
| Relationships | Model View  |
| Calculations  | DAX         |

---

# CONCLUSION

This guide covers the most important Power BI questions from:

* ETL
* Data Modeling
* DAX
* SQL
* Dashboards
* Visualizations
* Power Query
* Data Warehousing
* Performance Optimization
* Power BI Service

These questions are sufficient for:

* practical exams
* external viva
* mini projects
* interviews
* lab evaluations
* Power BI fundamentals preparation.
