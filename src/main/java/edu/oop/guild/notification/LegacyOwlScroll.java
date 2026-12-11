package edu.oop.guild.notification;

public class LegacyOwlScroll {
    //formats owl scroll dispatch message
    public String dispatchScroll(String recipient, String inscription) {
        if (recipient == null || recipient.isBlank() || inscription == null || inscription.isBlank()) {
            throw new IllegalArgumentException("You can't have a null or blank recipient and/or inscription");
        }
        return "Owl scroll sent to " + recipient + ": " + inscription;
    }
}