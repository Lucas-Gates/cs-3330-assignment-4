package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

public interface NotificationChannel {
    //sends a notification for the delivery plan
    String send(DeliveryPlan plan);
}