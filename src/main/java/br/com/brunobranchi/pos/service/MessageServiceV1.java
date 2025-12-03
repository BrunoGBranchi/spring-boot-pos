package br.com.brunobranchi.pos.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("v1")
public class MessageServiceV1 implements IMessageService {
    @Override
    public String sayCustomMessage(String message) {
        return message.toUpperCase();
    }
}
