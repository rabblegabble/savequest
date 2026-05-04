# SaveQuest

SaveQuest is a gamified savings application built using a microservices architecture. Users can deposit money, earn reward points, and compete on a leaderboard.

## Architecture

The system consists of three backend services:

- **User Service (Port 8081)**: Manages user accounts
- **Savings Service (Port 8082)**: Handles deposits
- **Rewards Service (Port 8083)**: Calculates and tracks points

A frontend UI interacts with these services using REST APIs.

## Technologies

- Java + Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker + Docker Compose
- HTML + JavaScript

## How to Run

```bash
docker compose up --build