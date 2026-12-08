package com.example.aiml3d;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class GmailSender implements SendMail{
    @Override
    public void sendMail(String to,String subject,String body) {
        System.out.println("To= "+to+"  Subject="+subject+"   Body="+body+" sent using gmail");
    }
}
