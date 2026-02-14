package com.pimenov.scribemd.mock;

import com.pimenov.scribemd.dto.CallDetails;

//we are mocking AIClient because we don't have a real paid key
public interface AIClient {
    CallDetails extract(String prompt) throws Exception;
}
