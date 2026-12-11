package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

public class OwlScrollNotificationAdapter implements NotificationChannel {
    private final LegacyOwlScroll owlScroll;
    //stores the legacy owl scroll instance
    public OwlScrollNotificationAdapter(LegacyOwlScroll owlScroll) {
        if (owlScroll == null) {
            throw new NullPointerException("You can't have a null owl scroll");
        }
        this.owlScroll = owlScroll;
    }
    //sends a delivery plan through the legacy owl scroll
    @Override
    public String send(DeliveryPlan plan) {
        if (plan == null) {
            throw new NullPointerException("You can't have a null plan");
        }
        String recipient = plan.getRequest().getDestinationRealm().displayName();
        return owlScroll.dispatchScroll(recipient, plan.summary());
    }
}