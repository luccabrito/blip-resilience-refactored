package blip.io.refactoring.services;

import blip.io.refactoring.model.BigMessageTextBodyMetadata;
import blip.io.refactoring.model.BlipDivisionDto;
import blip.io.refactoring.model.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicInteger;

@Service
public class BlipService {

    private static final Logger logger = LoggerFactory.getLogger(BlipService.class);

    private final DivisionService divisionService;
    private final MessageService messageService;

    public BlipService(DivisionService divisionService, MessageService messageService) {
        this.divisionService = divisionService;
        this.messageService = messageService;
    }

    public void processMessage(String messageId, BigMessageTextBodyMetadata messageAudioMetadata) {
        logger.debug("Processando mensagem: id={}, conversationId={}",
                messageId, messageAudioMetadata.conversationId());

        String conversationId = messageAudioMetadata.conversationId();
        Long divisionId = messageAudioMetadata.divisionId();

        BlipDivisionDto division = divisionService.getDivisionDataById(divisionId);

        Message message = messageAudioMetadata.toEntity()
                .withDivisionData(division);

        messageService.saveMessage(message);

        logger.info("Mensagem processada com sucesso: id={}", messageId);
    }
}