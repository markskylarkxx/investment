package com.neptune.cba.Investment.Requests;


import com.neptune.cba.Investment.Pojo.SMSNotification;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import notification_service.NotificationOuterClass;
import notification_service.NotificationServiceGrpc;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class NotificationServiceRequest {
    @Value("${grpc.client.NotificationService.uri}")
    private String uri;

    @Value("${grpc.client.NotificationService.port}")
    private int port;

    public void  sendSMSNotification(SMSNotification smsNotification){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        NotificationOuterClass.NotificationRequest notificationRequest = NotificationOuterClass.NotificationRequest.newBuilder()
                .setNotificationType("sms")
                .setSendtext(true)
                .setSendmail(true)
                .setReceiverEmail("akintundeakinwunmi@gmail.com")
                .setMessage(smsNotification.getMessage())
                .setReceiverPhoneNumber(smsNotification.getReciever_phone_number())
                .setTitle("ALERT")
                .setMessagePriority(smsNotification.getMessage_priority())
                .build();
        NotificationOuterClass.NotificationResponse notificationResponse;

        try {
            notificationResponse = NotificationServiceGrpc.newBlockingStub(channel).notify(notificationRequest);
            System.out.println("==============================");
            System.out.println(notificationResponse.getCode());
            System.out.println(notificationResponse.getMessage());
            System.out.println("==============================");
        }catch (Exception e){
            System.out.println(e);
        }
    }
    public void  sendEMAILNotification(){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        NotificationOuterClass.NotificationRequest notificationRequest = NotificationOuterClass.NotificationRequest.newBuilder()
                .setNotificationType("email")
                .setMessage("this is just a test")
                .setReceiverEmail("akintundeakinwunmi@gmail.com")
                .setTitle("testing from transaction")
                .setMessagePriority("1")
                .build();
        NotificationOuterClass.NotificationResponse notificationResponse;

        try {
            notificationResponse = NotificationServiceGrpc.newBlockingStub(channel).notify(notificationRequest);
            System.out.println("==============================");
            System.out.println(notificationResponse.getCode());
            System.out.println(notificationResponse.getMessage());
            System.out.println("==============================");

        }catch (Exception e){
            System.out.println(e);
        }
    }
    public void sendCustomNotification(
            String title,
            String sid,
            String eid,
            String message,
            String ActionID,
            String sEmail
    ){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();

        NotificationOuterClass.CustomNotificationRequest customNotificationRequest = NotificationOuterClass.CustomNotificationRequest.newBuilder()
                .setAction(title)
                .setActionId(ActionID)
                .setEmployeeId(eid)
                .setSuperiorId(sid)
                .setMessage(message)
                .setSuperiorEmail(sEmail)
                .build();

        NotificationOuterClass.CustomNotificationResponse customNotificationResponse;
        try {
            customNotificationResponse = NotificationServiceGrpc.newBlockingStub(channel).customNotification(customNotificationRequest);
            System.out.println("==============================");
            System.out.println(customNotificationResponse.getMessage());
            System.out.println("==============================");
        }catch (Exception e){
            System.out.println(e);
        }

    }
}
