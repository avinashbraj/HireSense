# 🚀 HireSense – Smart Recruitment Platform

**HireSense** is a Java-based recruitment platform designed to bridge the gap between students and recruiters. It provides a common platform where students can explore job opportunities, showcase their skills, and apply for suitable positions, while recruiters can post job openings, review candidate profiles, and manage applications.

## 🎯 Project Objective

The main objective of HireSense is to simplify the recruitment process by connecting talented students with recruiters and making job searching and candidate selection more accessible and organized.

## ✨ Key Features

### 👨‍🎓 Student Module
- Student registration and login.
- Create and manage student profiles.
- Add educational qualifications and technical skills.
- Upload and manage resumes.
- Browse available job opportunities.
- Apply for suitable job openings.
- View job application information.

### 🏢 Recruiter Module
- Recruiter registration and login.
- Create and manage recruiter profiles.
- Post new job opportunities.
- Specify job eligibility criteria and required skills.
- Review student profiles and applications.
- Identify suitable candidates for job openings.

## 🛠️ Technology Stack

- **Programming Language:** Java
- **Backend:** [Add your backend technology]
- **Frontend:** [Add your frontend technology]
- **Database:** [Add your database]
- **Development Tools:** [Add your IDE and other tools]

## ⚙️ Project Workflow

1. Students and recruiters register on the platform.
2. Students create profiles with their educational details, skills, and resumes.
3. Recruiters publish job openings with eligibility requirements.
4. Students explore opportunities and apply for suitable positions.
5. Recruiters review applications and evaluate candidate profiles.

## 📂 Project Structure

```text
HireSense/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │
│   └── test/
│
├── README.md
└── [Other project files]
```

*Update this structure according to the actual project folders.*

## 🚀 Run with Docker

Docker is the fastest way to run the complete application:

```bash
cp .env.example .env
mvn clean package
docker compose up --build
```

Open <http://localhost:8080>. The first startup creates the MySQL schema automatically.

Optional integrations:

- Set `AFFINDA_API_KEY` to enable resume parsing.
- Set `MAIL_USERNAME` and `MAIL_PASSWORD` to enable email features.
- Change `APP_PORT`, `DB_PASSWORD`, or the mail settings in `.env`.

## Run locally

The project is a Maven WAR application targeting Java 21 and Jakarta Servlet 6.

```bash

```cp .env.example .env
mvn clean package
docker compose up --build

Deploy `target/hiresense.war` to Tomcat 10.1 or run it from a compatible Jakarta EE container.

## 🔮 Future Enhancements

- AI-based resume screening.
- Smart job recommendations based on student skills.
- Automated candidate-job matching.
- Real-time application status notifications.
- Advanced recruiter analytics and dashboards.

## 👨‍💻 Developer

**Avinash Kumar**

B.Tech – Computer Science and Engineering

GitHub: [https://github.com/avinashbraj/]

LinkedIn: [https://www.linkedin.com/in/avinash-kumar-997a79235/]

---

⭐ **HireSense – Connecting Talent with Opportunities!**
