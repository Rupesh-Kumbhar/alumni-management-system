//package com.example.alumni_management_system;
//
//import io.mailtrap.client.MailtrapClient;
//import io.mailtrap.config.MailtrapConfig;
//import io.mailtrap.factory.MailtrapClientFactory;
//import io.mailtrap.model.request.emails.Address;
//import io.mailtrap.model.request.emails.MailtrapMail;
//
//import java.util.List;
//
//public class MailtrapJavaSDKTest {
//
//    private static final String TOKEN = "42c2913f5025746ca5db918a5c8552bc";
//
//    public static void main(String[] args) {
//        final MailtrapConfig config = new MailtrapConfig.Builder()
//                .token(TOKEN)
//                .build();
//
//        final MailtrapClient client = MailtrapClientFactory.createMailtrapClient(config);
//
//        final MailtrapMail mail = MailtrapMail.builder()
//                .from(new Address("hello@demomailtrap.co", "Mailtrap Test"))
//                .to(List.of(new Address("dexterkingstan@gmail.com")))
//                .subject("You are awesome!")
//                .text("Congrats for sending test email with Mailtrap!")
//                .category("Integration Test")
//                .build();
//
//        try {
//            System.out.println(client.send(mail));
//        } catch (Exception e) {
//            System.out.println("Caught exception : " + e);
//        }
//    }
//}
