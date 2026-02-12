package fpt.ntu.vuatrovn.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // =========================
    // HÀM GỬI EMAIL CHUNG
    // =========================
    public void sendEmail(String to, String subject, String content) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(content);

        mailSender.send(message);
    }

    // =========================
    // VERIFY EMAIL
    // =========================
    public void sendVerificationEmail(String toEmail, String token) {

        String verifyLink =
                "http://localhost:8080/api/auth/verify?token=" + token;

        String subject = "Verify your account";

        String content = "Click the link to verify your account:\n" + verifyLink;

        sendEmail(toEmail, subject, content);
    }

    // =========================
    // RESET PASSWORD
    // =========================
    public void sendResetPasswordEmail(String toEmail, String token) {

        String resetLink =
                "http://localhost:8080/api/auth/reset-password?token=" + token;

        String subject = "Reset your password";

        String content = "Click the link to reset password:\n" + resetLink;

        sendEmail(toEmail, subject, content);
    }
}
