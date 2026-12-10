
package com.samyak.support_ticket_summarizer.controller;

import com.samyak.support_ticket_summarizer.dto.request.SummaryRequest;
import com.samyak.support_ticket_summarizer.dto.response.SummaryResponse;
import com.samyak.support_ticket_summarizer.service.SummaryService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SummaryController {

    private final SummaryService summaryService;

    @PostMapping("/summarize")
    public SummaryResponse summarize(@RequestBody SummaryRequest request) {

        String summary = summaryService.summarize(request.getComplaint());

        SummaryResponse response = new SummaryResponse();
        response.setSummary(summary);

        return response;
    }
}
