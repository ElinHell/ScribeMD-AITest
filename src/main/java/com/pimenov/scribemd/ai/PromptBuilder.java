package com.pimenov.scribemd.ai;

//2 - building a prompt with rules and exceptions
public class PromptBuilder {

    public static String build(String transcript) {
        return """
        You are an AI clinic phone assistant.

        Extract structured information from the following call transcript.

        Transcript:
        \"%s\"

        Return ONLY valid JSON with fields:
        intent, name, dob, phone, summary, urgency.

        Rules:
        - If symptoms include chest pain, shortness of breath, bleeding, severe pain → urgency = high
        """.formatted(transcript);
    }
}
