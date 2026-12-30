package com.bank.multi_operator_backend.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;
import com.bank.multi_operator_backend.shared.messages.UserMessages;
import com.bank.multi_operator_backend.shared.web.ApplicationExceptionHandler;

class ApplicationExceptionHandlerTests {
    @Test
    void mapsMissingEntitiesToNotFoundResponses() {
        String message = UserMessages.userNotFound("missing-user");
        ApplicationExceptionHandler handler = new ApplicationExceptionHandler();

        ResponseEntity<ProblemDetail> response = handler.handleEntityNotFound(new EntityNotFoundException(message));

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(message, response.getBody().getDetail());
    }
}