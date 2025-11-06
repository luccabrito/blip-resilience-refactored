package blip.io.refactoring.gateway;

import blip.io.refactoring.model.BlipDivisionDto;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class BlipGatewayImpl implements BlipGateway {

    @Override
    public CompletableFuture<BlipDivisionDto> getDivisionById(String divisionId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                System.out.println("🔹 Chamando API da Blip para divisionId=" + divisionId);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return new BlipDivisionDto(divisionId, "Atendimento XPTO", "João Silva");
        });
    }
}
