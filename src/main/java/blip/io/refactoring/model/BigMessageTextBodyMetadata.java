package blip.io.refactoring.model;

import java.util.UUID;

public record BigMessageTextBodyMetadata(
        String conversationId,
        Long divisionId,
        String content,
        String audioUrl,
        Long duration
) {

    public Message toEntity() {
        return new Message(
                null,
                this.conversationId,
                this.content,
                null
        );
    }
}