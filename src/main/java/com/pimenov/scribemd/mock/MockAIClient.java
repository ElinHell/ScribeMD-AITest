package com.pimenov.scribemd.mock;

import com.pimenov.scribemd.dto.CallDetails;

public class MockAIClient implements AIClient {
    @Override
    public CallDetails extract(String prompt) throws Exception {
        CallDetails details = new CallDetails();
        details.setIntent("urgent_medical_issue");
        details.setName("Sarah Cohen");
        details.setDob("1988-03-12");
        details.setPhone("310-555-2211");
        details.setSummary("Chest pain for two days");
        details.setUrgency("high");

        return details;
    }
}
