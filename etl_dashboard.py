import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

# ==========================================
# 1. EXTRACTION (E)
# ==========================================
print("Extracting data directly from Seaborn repository...")
# This loads the official Titanic dataset directly into a DataFrame
df = sns.load_dataset('titanic')

# ==========================================
# 2. TRANSFORMATION (T)
# ==========================================
print("Transforming data...")

# Handle missing values: Fill missing ages with the median age
df['age'] = df['age'].fillna(df['age'].median())

# Create a 'Status' column (1 -> 'Survived', 0 -> 'Died')
df['status'] = df['survived'].map({1: 'Survived', 0: 'Died'})

# Create Age Groups
def get_age_group(age):
    if age < 18: return 'Child'
    elif age < 60: return 'Adult'
    else: return 'Senior'

df['age_group'] = df['age'].apply(get_age_group)

# ==========================================
# 3. LOADING & VISUALIZATION (L)
# ==========================================
print("Generating multi-plot dashboard...")

# Set the visual style
sns.set_theme(style="whitegrid")
plt.figure(figsize=(16, 10))

# --- Plot 1: Bar Chart (Survival Count by Class) ---
plt.subplot(2, 2, 1)
sns.countplot(data=df, x='pclass', hue='status', palette='muted')
plt.title("1. Survival by Passenger Class")
plt.xlabel("Class (1=Luxury, 3=Economy)")

# --- Plot 2: Pie Chart (Gender Mix) ---
plt.subplot(2, 2, 2)
df['sex'].value_counts().plot(kind='pie', autopct='%1.1f%%', colors=['#66b3ff','#ff9999'], startangle=90)
plt.title("2. Gender Distribution")
plt.ylabel("") 

# --- Plot 3: Histogram (Age distribution with KDE) ---
plt.subplot(2, 2, 3)
sns.histplot(df['age'], kde=True, color='green', bins=20)
plt.title("3. Age Distribution of Passengers")

# --- Plot 4: Box Plot (Fare by Class - Showing Outliers) ---
plt.subplot(2, 2, 4)
sns.boxplot(data=df, x='pclass', y='fare', palette='Set3')
plt.ylim(0, 300) # Limit Y to see the boxes clearly (hiding extreme outliers)
plt.title("4. Ticket Fare Spread by Class")

# Final layout adjustment
plt.tight_layout()
plt.savefig("seaborn_etl_dashboard.png")
print("\nSuccess! Dashboard saved as 'seaborn_etl_dashboard.png'")

# Preview the transformed data
print("\nCleaned Data Sample:")
print(df[['sex', 'age', 'age_group', 'pclass', 'status']].head())
