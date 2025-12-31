package com.mcp.service;

import com.mcp.model.CaseDetails;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class CaseMgntService {

    Map<Integer, CaseDetails> caseDetailsMap = new HashMap<>();

    @Tool(name = "createCase", description = "This tool is for just create new case")
    public CaseDetails createCase(String caseDescription) {
        CaseDetails caseDetail = new CaseDetails();
        caseDetail.setDescription(caseDescription);
        int caseId = ThreadLocalRandom.current().nextInt(10000, 100000);
        caseDetail.setId(caseId);
        caseDetailsMap.put(caseId, caseDetail);
        return caseDetail;

    }

    @Tool(name = "getCaseDetail", description = "This tool is for get particular case by id")
    public CaseDetails getCaseDetail(int caseId) {
        return caseDetailsMap.getOrDefault(caseId, new CaseDetails());
    }

    @Tool(name = "updateCaseDetail", description = "This tool is for update particular case by id")
    public CaseDetails updateCaseDetail(int caseId, String caseStatus) {
        CaseDetails caseDetail = caseDetailsMap.get(caseId);
        if (null != caseDetail) {
            caseDetail.setStatus(caseStatus);
        }
        return caseDetailsMap.get(caseId);
    }

    @Tool(name = "getAllCases", description = "This tool is for get all cases")
    public List<CaseDetails> getAllCases() {
        return new ArrayList<>(caseDetailsMap.values());
    }


}
