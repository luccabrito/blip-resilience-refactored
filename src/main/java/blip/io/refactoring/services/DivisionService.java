package blip.io.refactoring.services;

import blip.io.refactoring.model.BlipDivisionDto;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class DivisionService {


    private static final AtomicInteger realGatewayCounter = new AtomicInteger(0);

    private final CachedBlipGatewayProxy cachedBlipGatewayProxy;

    public DivisionService(CachedBlipGatewayProxy cachedBlipGatewayProxy) {
        this.cachedBlipGatewayProxy = cachedBlipGatewayProxy;
    }

    public BlipDivisionDto getDivisionDataById(Long divisionId) {
        try {
            int current = realGatewayCounter.incrementAndGet();
            System.out.println("📈 [Service] Método chamado " + current + " vezes");
            return cachedBlipGatewayProxy.getDivisionById(divisionId).join();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar divisão: " + divisionId, e);
        }
    }
}
