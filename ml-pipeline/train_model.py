import pandas as pd
import numpy as np
import lightgbm as lgb
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from scalers import MyScaler # Dummy import to signify custom logic if needed, but we'll use standard
import onnxmltools
from onnxmltools.convert.common.data_types import FloatTensorType
import os

"""
Script to train a Credit Risk Model using LightGBM and export it to ONNX format.
"""

def load_data(path):
    """
    Loads dataset from CSV.
    """
    print(f"Loading data from {path}...")
    try:
        df = pd.read_csv(path)
        return df
    except FileNotFoundError:
        print("Dataset not found. Creating dummy data for demonstration.")
        # Create dummy data if file missing
        data = {
            'annual_income': np.random.randint(20000, 150000, 1000),
            'employment_length': np.random.randint(0, 20, 1000),
            'debt_to_income': np.random.uniform(0.1, 0.6, 1000),
            'default': np.random.randint(0, 2, 1000)
        }
        return pd.DataFrame(data)

def train_model():
    """
    Main training pipeline:
    1. Load Data
    2. Preprocess
    3. Train LightGBM
    4. Export ONNX
    """
    # 1. Load Data
    df = load_data('credit_risk_dataset.csv')
    
    # Feature Selection
    features = ['annual_income', 'employment_length', 'debt_to_income']
    target = 'default'
    
    X = df[features]
    y = df[target]

    # 2. Split Data
    X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)

    # 3. Train Model
    print("Training LightGBM model...")
    clf = lgb.LGBMClassifier(n_estimators=100, learning_rate=0.05)
    clf.fit(X_train, y_train)

    # Evaluate
    score = clf.score(X_test, y_test)
    print(f"Model Accuracy: {score:.4f}")

    # 4. Export to ONNX
    print("Exporting to ONNX...")
    initial_types = [('input', FloatTensorType([None, len(features)]))]
    onnx_model = onnxmltools.convert_lightgbm(clf, initial_types=initial_types)

    output_path = 'credit_score_model.onnx'
    onnxmltools.utils.save_model(onnx_model, output_path)
    print(f"Model saved to {output_path}")

if __name__ == "__main__":
    train_model()
