package com.pimenov.scribemd.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pimenov.scribemd.dto.CallDetails;
import com.pimenov.scribemd.mock.AIClient;
import okhttp3.*;

//3 - connecting to AI and working with info
public class OpenAIClient implements AIClient {

    //API-endpoint to connection (AI is working on server-side)
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";

    //mapper to map JavaObject to JSON - and reverse
    private static final ObjectMapper mapper = new ObjectMapper();

    //connection throw http-request with the AI-server (up-to-date library for Android and Java)
    private final OkHttpClient client = new OkHttpClient();

    //it's a token key which can be generated on https://platform.openai.com
    private final String apiKey = System.getenv("HospitalAIApp");

    //method which transfers plain text from the call into the JSON
    @Override
    public CallDetails extract(String prompt) throws Exception,RuntimeException {

        //model: version to use
        //temperature: 0 for predictable answers, >0 for creativity
        //messages: it's always array [] because AI can save info. AI only understands the conversation format:
        //role: who is speaking; content: what does he/she speaks. it's always the same blueprint
        //user is for request. assistant is the long conversation. system is for instruction to use
        //we are sending 'messages' to AI-client. model creates the answer ('choices') and sends it back.
        String body = """
                {
                  "model": "gpt-4o-mini",
                  "temperature": 0,
                  "messages": [
                    { "role": "user", "content": "%s" }
                  ]
                }
                """.formatted(prompt.replace("\"", "\\\"")); //specify it because "" can cause errors

        //building request to sending throw HTTP...
        Request request = new Request.Builder()
                .url(API_URL) //to where we send request
                .post(RequestBody.create(body, MediaType.parse("application/json"))) //parsing request to JSON
                .addHeader("Authorization", "Bearer " + apiKey) //for the security reasons adding the authorisation key
                .build(); //we have sent our prompt to AI-client

        Response response = client.newCall(request).execute(); //we make a new call...

        String json = response.body().string(); //we have the answer from AI client in JSON and transferring it into string
        System.out.println("RAW OpenAI response:");
        System.out.println(json); //print the answer

        JsonNode root = mapper.readTree(json);


        String content;
        try {
            content = root
                    .path("choices")
                    .get(0) //because 'choices' it's always an array, so we need to pick up the 1st element whose index is 0
                    .path("message") //path because if there's no data it returns an empty JSON without any problems for app
                    .path("content") //the result that we received from AI client
                    .asText();
        } catch (RuntimeException e) {
            throw new RuntimeException("No choices returned from OpenAI. Raw response: " + json, e);
        }

        return mapper.readValue(content, CallDetails.class); //mapper converts what we received into dto model (that's why the fields have to be named the same!
    }

}
