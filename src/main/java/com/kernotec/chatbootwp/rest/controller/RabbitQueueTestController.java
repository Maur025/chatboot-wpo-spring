package com.kernotec.chatbootwp.rest.controller;

import com.kernotec.chatbootwp.queue.QueueTaskPublisher;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.rest.ApiSpec.RabbitQueueTestSpec;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = RabbitQueueTestSpec.BASE_PATH)
@RequiredArgsConstructor
@RestController
@Profile({"dev"})
public class RabbitQueueTestController {

    private final QueueTaskPublisher queueTaskPublisher;

    @PostMapping("test-add")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> testQueue(@Valid @RequestBody TaskQueueDto payload) {
        queueTaskPublisher.publish(payload);

        return ResponseEntity.ok("Message sent to queue");
    }
}
