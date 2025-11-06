package blip.io.refactoring.services;

import blip.io.refactoring.model.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    public void saveMessage(Message message) {
        // Implementação para salvar a mensagem
        // Por exemplo, usando um repository
        logger.info("Salvando mensagem: conversationId={}, divisionId={}",
                message.conversationId(),
                message.divisionData() != null ? message.divisionData().id() : "null"
        );

        // Aqui você pode adicionar a lógica de persistência
        // messageRepository.save(message);
    }
}
