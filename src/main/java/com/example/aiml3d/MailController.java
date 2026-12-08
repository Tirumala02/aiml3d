package com.example.aiml3d;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.security.auth.Subject;

@RestController
@RequestMapping("/mail")
public class MailController {
    SendMail s;
    MailController(SendMail s){
        this.s=s;
    }
    @PostMapping("/send")
    public String send(@RequestParam String to, @RequestParam String subject, @RequestParam String body){

        s.sendMail(to,subject,body);
        return "To= "+to+"  Subject="+subject+"   Body="+body;
    }
}
