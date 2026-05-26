package com.campus.hiring.service;

import com.campus.hiring.dto.request.BfhlRequest;
import com.campus.hiring.dto.response.BfhlResponse;

public interface BfhlService {
    BfhlResponse processInput(BfhlRequest request);
}
