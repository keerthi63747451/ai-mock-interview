# AI Mock Interview

A Gen AI app that asks interview questions, scores your answers and gives feedback.

## Features
- AI-generated Java interview questions
- Score and feedback for each answer
- History saved in MySQL

## Tech Stack
Java 17, Spring Boot, Spring AI, Ollama (llama3.2), MySQL, HTML, CSS, JavaScript, Git

## How to Run
1. Install Ollama and run `ollama pull llama3.2`
2. Create a MySQL database named `mockinterview`
3. Set the `DB_PASSWORD` environment variable
4. Run `MockinterviewApplication.java`
5. Open http://localhost:8081
