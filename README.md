# Mentor-Mentee Allocation System 🧑‍🏫👥

[![Python](https://img.shields.io/badge/Python-3.8%2B-blue?logo=python)](https://www.python.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Issues](https://img.shields.io/github/issues/vishnupriyanpr/Mentor-Mentee-Allocation-System)](https://github.com/vishnupriyanpr/Mentor-Mentee-Allocation-System/issues)

A smart, automated system to pair mentors with mentees based on skills, interests, and availability. Perfect for educational programs, corporate training, or community initiatives. Uses optimization algorithms for fair, efficient matches—reducing manual effort by 80%+!

## ✨ Features
- **User Registration**: Easy onboarding for mentors & mentees with profile validation.
- **Smart Matching**: AI-driven algorithm (cosine similarity + linear optimization) for optimal pairs.
- **Role-Based Access**: Admins manage users; users view their allocations.
- **Reporting**: Export matches to CSV/PDF; handle waitlists & re-allocations.
- **Scalable**: Handles 100+ users; extensible to web UI.

## 🛠 Tech Stack
- **Backend**: Python 3.8+
- **Database**: MySQL/SQLite (via pandas & SQLAlchemy)
- **Algorithms**: scikit-learn (similarity scoring), PuLP (optimization)
- **Other**: NumPy, Flask (optional web server)

## 🚀 Quick Start
### Prerequisites
- Python 3.8+
- Git
- MySQL (optional; SQLite works out-of-box)

### Installation
1. Clone the repo:
   ```bash
   git clone https://github.com/vishnupriyanpr/Mentor-Mentee-Allocation-System.git
   cd Mentor-Mentee-Allocation-System
