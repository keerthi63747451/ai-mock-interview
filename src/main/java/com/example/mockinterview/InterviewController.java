package com.example.mockinterview;

import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
public class InterviewController {

    private final ChatClient chat;
    private final AttemptRepository repo;

    public InterviewController(ChatClient.Builder builder,
                               AttemptRepository repo) {
        this.chat = builder.build();
        this.repo = repo;
    }

    @GetMapping("/question")
    public String question(@RequestParam(defaultValue = "Java") String role) {
        return chat.prompt()
                .user("Ask one basic interview question for a fresher "
                        + role + " developer. Only the question.")
                .call()
                .content();
    }

    record Answer(String question, String answer) {}

    @PostMapping("/feedback")
    public String feedback(@RequestBody Answer a) {
        String result = chat.prompt()
                .user("Question: " + a.question()
                        + " Answer: " + a.answer()
                        + " Give score out of 10, short feedback and a better answer.")
                .call()
                .content();

        Attempt attempt = new Attempt();
        attempt.question = a.question();
        attempt.answer = a.answer();
        attempt.feedback = result;
        repo.save(attempt);

        return result;
    }

    @GetMapping("/history")
    public List<Attempt> history() {
        return repo.findAll();
    }
}