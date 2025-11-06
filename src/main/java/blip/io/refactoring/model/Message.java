package blip.io.refactoring.model;

public record Message(
        String id,
        String conversationId,
        String content,
        BlipDivisionDto divisionData
) {

    public Message withDivisionData(BlipDivisionDto divisionData) {
        return new Message(this.id, this.conversationId, this.content, divisionData);
    }
}
