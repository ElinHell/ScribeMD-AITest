# Clinic Phone Assistant (AI-powered)

This project is a simple AI-powered clinic phone assistant built as a technical exercise for ScribeMD.

The application processes a simulated phone call transcript, identifies the caller’s intent, extracts structured medical-related information, and outputs clean JSON.

## Features:
- Accepts a phone call transcript as text input
- Identifies caller intent (e.g. appointment booking, urgent medical issue)
- Extracts structured data:
    -- Name
    -- Date of birth
    -- Callback phone number
    -- Reason for call
    -- Flags urgency when appropriate
- Outputs formatted JSON
- Supports both real AI integration and a mock AI client (no paid API key required)

## Tech Stack:
- Java
- Jackson (JSON parsing and serialization)
- OkHttp (HTTP client)
- OpenAI Chat Completions API (optional) --> used actually the mocked one
- CLI-based interface

## How It Works:
1. The user pastes a phone call transcript into the CLI.
2. The transcript is converted into a structured prompt.
3. The AI client processes the prompt and returns structured data.
4. The result is mapped to a CallDetails DTO.
5. The DTO is printed as formatted JSON.

## AI Integration:
- The project is designed with pluggable AI clients:
- OpenAIClient — real integration with OpenAI’s Chat Completion API
- MockAIClient — a local mock that simulates AI responses

When no API key is provided via environment variables, the application automatically falls back to the mock client. This allows the project to run fully without requiring a paid API key.

This design reflects real-world product development, where external services are often mocked for local development and testing.

## Running the Application
Option 1: Mock AI (default)
No setup required.
Run ScribeMdApplication

Option 2: Real OpenAI Integration (optional)
Set an environment variable:
OPENAI_API_KEY=your_api_key_here

Then run the application normally.

## Example
Input:
Hi, this is Sarah Cohen, born 03/12/1988. I need to book an appointment because I’ve had chest pain for two days. Please call me back at 310-555-2211.

Output:
{
"intent" : "urgent_medical_issue",
"name" : "Sarah Cohen",
"dob" : "1988-03-12",
"phone" : "310-555-2211",
"summary" : "Chest pain for two days",
"urgency" : "high"
}

## What I Would Improve With More Time:
- Add unit tests (including mocked AI responses)
- Improve prompt robustness and edge-case handling
- Support multiple call transcripts in a single session
- Add basic confidence scoring for extracted fields
- Convert the CLI into a simple REST API

## AI Tools Used:
- ChatGPT was used to:
- Design the prompt structure
- Reason about JSON parsing and error handling
- Improve code structure and readability
- Validate architectural decisions (mock vs real AI)