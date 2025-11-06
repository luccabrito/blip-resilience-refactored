package blip.io.refactoring.gateway;

import blip.io.refactoring.model.BlipDivision;
import blip.io.refactoring.model.BlipDivisionDto;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface BlipGateway {
    CompletableFuture<BlipDivisionDto> getDivisionById(String divisionId);
}