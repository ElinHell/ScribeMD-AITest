package com.pimenov.scribemd;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.pimenov.scribemd.ai.OpenAIClient;
import com.pimenov.scribemd.ai.PromptBuilder;
import com.pimenov.scribemd.dto.CallDetails;
import com.pimenov.scribemd.mock.AIClient;
import com.pimenov.scribemd.mock.MockAIClient;

import java.util.Scanner;

public class ScribeMdApplication {

	public static void main(String[] args) throws Exception {

		//specifying the choice of mockAIClient because we surely don't have the key
		AIClient client;

		//we are connecting to AI client
		if (System.getenv("OPENAI_API_KEY") == null) {
			System.out.println("⚠️ No API key found. Using mock AI client.");
			client = new MockAIClient();
		} else {
			client = new OpenAIClient();
		}


		System.out.println(System.getenv("OPENAI_API_KEY"));
		Scanner scanner = new Scanner(System.in);
		System.out.println("Paste call transcript:");
		String transcript = scanner.nextLine(); //we are inserting our call mock

		String prompt = PromptBuilder.build(transcript); //using prompt building method

		CallDetails info = client.extract(prompt); //using AI to receive data we need

		ObjectMapper mapper = new ObjectMapper();
		System.out.println(
				mapper.writerWithDefaultPrettyPrinter().writeValueAsString(info) //making the answer looking prettier and easy-to-read, makes it JSON-formatted
		);
	}

}
