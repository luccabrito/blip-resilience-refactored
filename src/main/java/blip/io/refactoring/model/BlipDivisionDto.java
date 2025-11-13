package blip.io.refactoring.model;

import org.springframework.data.annotation.Id;

public record BlipDivisionDto(@Id Long id, String name, String description) {}