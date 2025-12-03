package br.com.brunobranchi.pos.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("v2")
public class MessageServiceV2 implements IMessageService {
    @Override
    public String sayCustomMessage(String message) {
        return message.replaceAll(" ", "_");
    }
}
