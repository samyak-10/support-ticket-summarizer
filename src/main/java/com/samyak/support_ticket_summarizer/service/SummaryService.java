
package com.samyak.support_ticket_summarizer.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {

    private final ChatClient chatClient;

    public SummaryService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }


    public String summarize(String complaint) {

        return chatClient.prompt()
                .user("""
                    Summarize the following customer complaint.

                    Rules:
                    1. Write exactly 2-3 short sentences.
                    2. Keep the entire summary under 40 words.
                    3. Mention only the main problem and the customer's requested resolution.
                    4. Remove unnecessary details, dates, order numbers, and repeated information.
                    5. Use simple and clear English.
                    6. Do not add any introduction or extra explanation.

                    Customer complaint:
                    """ + complaint)
                .call()//Send this request to the AI and get its response
                .content();//extract content from result
    }

}
