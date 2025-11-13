package blip.io.refactoring.model;

public record BlipDivision(
        Long id,
        String name,
        String description
) {

    public BlipDivisionDto toDTO() {
        return new BlipDivisionDto(this.id, this.name, this.description);
    }
}