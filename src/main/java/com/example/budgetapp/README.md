# Budget Tracker & Predictor

A simple Spring Boot web app for tracking daily expenses, categorizing them (e.g., Food, Rent), and providing AI-like predictions to avoid monthly overspend. Built for hackathons—real-time insights like "High food spend: Consider meal prepping!"

## Features
- **Add Expenses:** Form with amount, description, and category dropdown.
- **View List:** Recent expenses with totals and badges.
- **Smart Prediction:** Calculates projected spend; warns on overspend (e.g., by day) and category thresholds (e.g., Food > $300).
- **Responsive UI:** Bootstrap + Font Awesome for mobile-friendly design.
- **Backend:** H2 in-memory DB, JPA/Hibernate for persistence.
- **Validation:** Form errors (e.g., positive amounts).

## Tech Stack
- **Backend:** Spring Boot 3.1.5, Spring Data JPA, Thymeleaf.
- **Database:** H2 (embedded).
- **Frontend:** HTML/Thymeleaf, Bootstrap 5, Chart.js (optional).
- **Tools:** Maven, Java 17.

## Screenshots
![Home Page](screenshots/home.png)  <!-- Add your screenshot here -->
![Add Expense](screenshots/form.png)

## Quick Start
1. Clone: `git clone https://github.com/yourusername/budgetapp.git`
2. Open in VS Code/IDE.
3. Run: `./mvnw spring-boot:run` (or `mvnw.cmd` on Windows).
4. Open: http://localhost:8080
5. Add expenses > Watch predictions update!

## Demo
- Live: [Deployed URL if any]
- Video: [Link to demo GIF]

## Future Enhancements
- Charts (Pie for categories).
- User auth (Spring Security).
- Export CSV.
- Deploy to Heroku.

Built by [Your Name] for [Hackathon/Event].

<!-- Screenshots of working app -->
![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)
![
    ![alt text](image-4.png)
](image-3.png)