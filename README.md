**🛸 Alien Grade Analysis: Predictive Modeling for Extraterrestrial Academics**



**📋 Project Context**

This project was developed as part of Project 1-1 (Bachelor in Data Science and Artificial Intelligence) at the Department of Advanced Computing Sciences (DACS), Maastricht University.

While this repository contains the finalized core logic and architectural implementation, it was originally part of a larger collaborative effort involving data exploratory analysis and visualization dashboards.

**My Role: Team Leader**

Architected the primary Random Forest engine and the dual-pass prediction system.

Managed the integration between the data processing pipelines and the machine learning models.

Led the strategic decision to implement a hybrid fallback system to solve the "sparse data" problem.


**💡 The Core Idea: The "NG" Paradox**
The project centers on a dataset of 1,500 students (aliens) enrolled in advanced sci-fi subjects like Cryogenic Physics, Stellar Chemistry, and Sublight Propulsion.

The primary challenge wasn't just predicting grades—it was handling "NG" (No Grade) entries. In this dataset, an "NG" could mean two things:

Identity Signal: The student simply didn't take the course.

Academic Potential: If the student did take the course, what grade would they likely receive?

The "Identity Trap"

Most standard models fall into the "Identity Trap." They achieve 99% accuracy (R 
2
 ≈0.99) by simply recognizing that if a student looks like a "skipper," they get an NG. This is technically accurate but academically useless.

Our solution was to build a Dual-Forest System to separate these two realities.

**🛠️ The Architecture**

1. The Dual-Pass System

We developed two distinct modes of prediction:

Pass 1 (Identity-Aware): Includes "NG" signals to predict participation and course completion.

Pass 2 (Latent Grade): Filters out the noise of non-participation to predict the student's latent academic ability. This is the "honest" model that evaluates a student's potential in subjects they haven't even touched yet.

2. Random Forest from Scratch

To maximize control over the learning bias, we implemented a Random Forest Regressor without external machine learning libraries.

Recursive Decision Trees: Nodes split based on Weighted Variance Reduction (MSE).

Regularization: Controlled via Pre-pruning (Max Depth and Min Samples Split) to prevent the model from memorizing individual student IDs.

Ensemble Averaging: Using 100 bootstrapped trees to cancel out the variance of individual student "outliers."

3. The Hybrid Fallback (The "Educated Guess")

For students with extremely sparse profiles, even a Random Forest can fail. We implemented a secondary Similarity-based Imputation Model:

Uses Cosine Similarity to find the student's "most similar" subject based on historical Graduate data.

Applies a Signed Difference Offset to estimate a grade when the Forest yields no result.

**📈 Key Insights & Results**
Cross-Subject Correlation: We discovered that performance in Astro-Temporal Drift Resistance is a high-impact "gatekeeper" feature for almost all propulsion-based subjects.

Generalization vs. Overfitting: By enforcing a minSamplesSplit of 15, we successfully lowered our R^2 from the "cheating" 0.99 to a robust, generalized 0.82, proving that our model learned academic trends rather than student names.

**🚀 Technical Highlights**
Pure Java: Built with zero external dependencies (Weka, Scikit-learn, etc.), requiring manual implementation of linear algebra and recursive data structures.

Memory Efficiency: Optimized for large datasets using efficient 2D array matrix handling and defensive copying of object lists.

Modular Design: Separates the DataLoader (Data), DatasetConverter (Transformation), and RandomForest (Logic) for clean scalability.

**Disclaimer: This project uses a synthetic dataset provided by Maastricht University for educational purposes. All "alien" subjects and attributes are fictional.**

**Some results visualised:**

<img width="600" height="371" alt="R^2  and RMSE" src="https://github.com/user-attachments/assets/3f9dab92-6173-4216-8a2b-7dac16581dc7" />
<img width="600" height="371" alt="R^2 and RMSE" src="https://github.com/user-attachments/assets/937967b7-57af-4a5d-9536-ede8b5db40cb" />


