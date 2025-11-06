package blip.io.refactoring.services;

import blip.io.refactoring.model.BlipDivisionDto;
import org.springframework.stereotype.Service;

@Service
public class DivisionService {

    private final CachedBlipGatewayProxy cachedBlipGatewayProxy;

    public DivisionService(CachedBlipGatewayProxy cachedBlipGatewayProxy) {
        this.cachedBlipGatewayProxy = cachedBlipGatewayProxy;
    }

    public BlipDivisionDto getDivisionDataById(String divisionId) {
        try {
            return cachedBlipGatewayProxy.getDivisionById(divisionId).get();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar divisão: " + divisionId, e);
        }
    }
}
