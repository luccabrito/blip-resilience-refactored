package blip.io.refactoring.services;

import blip.io.refactoring.gateway.BlipGateway;
import blip.io.refactoring.model.BlipDivisionDto;
import io.github.resilience4j.ratelimiter.RateLimiterRegistry;
import io.github.resilience4j.ratelimiter.RateLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

@Service
public class CachedBlipGatewayProxy implements BlipGateway {

    @Autowired
    private RateLimiterRegistry rateLimiterRegistry;

    private final BlipGateway realGateway;
    private static final AtomicInteger proxyCounter = new AtomicInteger(0);

    public CachedBlipGatewayProxy(BlipGateway realGateway) {
        this.realGateway = realGateway;
    }

    @Override
    @Cacheable(value = "divisionsCache", key = "#divisionId")
    public CompletableFuture<BlipDivisionDto> getDivisionById(Long divisionId) {

        RateLimiter rateLimiter = rateLimiterRegistry.rateLimiter("blipRateLimiter");

        int current = proxyCounter.incrementAndGet();
        System.out.println("[Proxy] Método chamado " + current + " vezes");

        Supplier<CompletionStage<BlipDivisionDto>> decorated =
                RateLimiter.decorateCompletionStage(rateLimiter, () -> realGateway.getDivisionById(divisionId));

        return decorated.get()
                .toCompletableFuture()
                .exceptionally(ex -> {
                    System.out.println("RateLimiter Fallback ativado para divisionId: " + divisionId + ". Causa: " + ex.getMessage());
                    return new BlipDivisionDto(1L, "Unknown Division (Fallback)", "N/A");
                });
    }

    public CompletableFuture<BlipDivisionDto> fallbackDivision(String divisionId, Throwable ex) {

        System.out.println("RateLimiter Fallback ativado para divisionId: " + divisionId + ". Causa: " + ex.getMessage());

        return CompletableFuture.completedFuture(
                new BlipDivisionDto(1L, "Unknown Division (Fallback)", "N/A")
        );
    }
}