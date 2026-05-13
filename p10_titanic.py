import pandas as pd
import seaborn as sns
import matplotlib.pyplot as plt
from sklearn.model_selection import train_test_split
from sklearn.linear_model import LogisticRegression
from sklearn.preprocessing import StandardScaler, LabelEncoder
from sklearn.metrics import classification_report, accuracy_score, confusion_matrix

# 1. DATA EXTRACTION
print("Loading Titanic dataset from Seaborn...")
df = sns.load_dataset('titanic')

# 2. DATA CLEANING & TRANSFORMATION
# Drop redundant columns
df = df.drop(['deck', 'embark_town', 'alive', 'class', 'who', 'adult_male'], axis=1)

# Fill missing values
df['age'] = df['age'].fillna(df['age'].median())
df['embarked'] = df['embarked'].fillna(df['embarked'].mode()[0])

# Encode Categorical data
le = LabelEncoder()
df['sex'] = le.fit_transform(df['sex'])
df['embarked'] = le.fit_transform(df['embarked'])

# 3. FEATURE SELECTION
X = df[['pclass', 'sex', 'age', 'sibsp', 'parch', 'fare', 'embarked']]
y = df['survived']

# 4. DATA SPLITTING & SCALING
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)
scaler = StandardScaler()
X_train = scaler.fit_transform(X_train)
X_test = scaler.transform(X_test)

# 5. MODEL TRAINING
print("Training Logistic Regression model...")
model = LogisticRegression()
model.fit(X_train, y_train)

# 6. MODEL EVALUATION & VISUALIZATION
y_pred = model.predict(X_test)

# Create Dashboard
plt.figure(figsize=(18, 6))

# Plot 1: Correlation Heatmap
plt.subplot(1, 3, 1)
sns.heatmap(df.corr(), annot=True, cmap='coolwarm', fmt=".2f")
plt.title("1. Feature Correlation")

# Plot 2: Confusion Matrix
plt.subplot(1, 3, 2)
cm = confusion_matrix(y_test, y_pred)
sns.heatmap(cm, annot=True, fmt='d', cmap='Blues')
plt.title("2. Confusion Matrix (Pred vs Actual)")
plt.xlabel("Predicted")
plt.ylabel("Actual")

# Plot 3: Feature Importance
plt.subplot(1, 3, 3)
importance = pd.Series(model.coef_[0], index=X.columns)
importance.sort_values().plot(kind='barh', color='darkgreen')
plt.title("3. Feature Importance (Weights)")

plt.tight_layout()
plt.savefig("classification_dashboard.png")
print("\nSuccess! Dashboard saved as 'classification_dashboard.png'")

# Text Report
print("\n" + "="*30)
print("   CLASSIFICATION REPORT")
print("="*30)
print(f"Overall Accuracy: {accuracy_score(y_test, y_pred)*100:.2f}%")
print("\nDetailed Metrics:")
print(classification_report(y_test, y_pred))

# Prediction Example
sample = scaler.transform([[1, 0, 38, 1, 0, 71.28, 0]]) # Pclass 1, Female, Age 38
pred = model.predict(sample)
print(f"\nPrediction for Pclass 1, Female, Age 38: {'Survived' if pred[0] == 1 else 'Died'}")
