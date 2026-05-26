package com.ecommerce.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public void sendOtpEmail(String toEmail, String otp, String userName) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(senderEmail);
            helper.setTo(toEmail);
            helper.setSubject("Verify Your E-Shop Account");

            String htmlContent = "<div style=\"font-family: Arial, sans-serif; max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #e0e0e0; border-radius: 10px;\">"
                    + "<h2 style=\"color: #4f46e5; text-align: center;\">Welcome to E-Shop!</h2>"
                    + "<p>Hi " + userName + ",</p>"
                    + "<p>Thank you for registering. Please use the following One-Time Password (OTP) to verify your email address and complete your registration:</p>"
                    + "<div style=\"text-align: center; margin: 30px 0;\">"
                    + "<span style=\"font-size: 32px; font-weight: bold; letter-spacing: 5px; color: #111827; background-color: #f3f4f6; padding: 15px 25px; border-radius: 8px;\">" + otp + "</span>"
                    + "</div>"
                    + "<p style=\"color: #6b7280; font-size: 14px;\">This OTP is valid for exactly 10 minutes. Do not share this code with anyone.</p>"
                    + "<hr style=\"border: none; border-top: 1px solid #e0e0e0; margin: 30px 0;\" />"
                    + "<p style=\"font-size: 12px; color: #9ca3af; text-align: center;\">If you didn't request this, you can safely ignore this email.</p>"
                    + "</div>";

            helper.setText(htmlContent, true);

            javaMailSender.send(message);
            System.out.println("Real email successfully sent to " + toEmail);
        } catch (Exception e) {
            System.err.println("Failed to send OTP email: " + e.getMessage());
            System.out.println("=================================================");
            System.out.println("FALLBACK OTP FOR " + toEmail + " IS: " + otp);
            System.out.println("=================================================");
        }
    }
}
