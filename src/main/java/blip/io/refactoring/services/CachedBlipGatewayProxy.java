package blip.io.refactoring.services;

import blip.io.refactoring.gateway.BlipGateway;
import blip.io.refactoring.model.BlipDivisionDto;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class CachedBlipGatewayProxy implements BlipGateway {

    private final BlipGateway realGateway;

    public CachedBlipGatewayProxy(BlipGateway realGateway) {
        this.realGateway = realGateway;
    }

    @Override
    @Cacheable(value = "divisionsCache", key = "#divisionId")
    @RateLimiter(name = "blipRateLimiter", fallbackMethod = "fallbackDivision")
    @Bulkhead(name = "blipBulkhead", type = Bulkhead.Type.THREADPOOL)
    @TimeLimiter(name = "blipTimeLimiter")
    public CompletableFuture<BlipDivisionDto> getDivisionById(String divisionId) {

        return realGateway.getDivisionById(divisionId)
                .exceptionally(ex -> {
                    throw new RuntimeException("Erro ao buscar a divisão na Blip", ex);
                });
    }

    public CompletableFuture<BlipDivisionDto> fallbackDivision(String divisionId, Throwable ex) {

        System.out.println("RateLimiter Fallback ativado para divisionId: " + divisionId + ". Causa: " + ex.getMessage());

        return CompletableFuture.completedFuture(
                new BlipDivisionDto("N/A", "Unknown Division (Fallback)", "N/A")
        );
    }
}