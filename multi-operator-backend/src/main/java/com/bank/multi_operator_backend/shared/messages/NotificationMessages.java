package com.bank.multi_operator_backend.shared.messages;

public final class NotificationMessages {
    public static final String EMPTY_DESTINATION = "La destination ne peut pas être vide";
    public static final String EMPTY_BODY = "Le contenu du message ne peut pas être vide";
    public static final String NULL_CHANNEL = "Le canal de notification est obligatoire";
    public static final String NULL_MESSAGE = "Le message de notification ne peut pas être nul";

    private NotificationMessages() {
    }

    public static String senderNotRegistered(String channel) {
        return "Aucun service d'envoi enregistré pour le canal : " + channel;
    }

    public static String senderAlreadyRegistered(String channel) {
        return "Un service d'envoi est déjà enregistré pour le canal : " + channel;
    }
}