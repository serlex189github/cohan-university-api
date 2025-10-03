package co.cohan.university.api.exception;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.List;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class ApiError {
    private OffsetDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private List<FieldValidationError> fieldErrors;

    @Data @AllArgsConstructor @NoArgsConstructor @Builder
    public static class FieldValidationError {
        private String field;
        private String message;
    }
}
