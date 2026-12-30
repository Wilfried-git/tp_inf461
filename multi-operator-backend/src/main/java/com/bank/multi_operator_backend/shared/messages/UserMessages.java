package com.bank.multi_operator_backend.shared.messages;

public final class UserMessages {
    public static final String INVALID_CREDENTIALS = "Identifiants invalides";
    public static final String INVALID_OTP_CODE = "Code OTP invalide";
    public static final String EMPTY_AUTH_METHOD_CODE = "Le code de méthode ne peut pas être vide";

    private UserMessages() {
    }

    public static String userNotFound(String userId) {
        return "Utilisateur introuvable : " + userId;
    }

    public static String authPreferenceNotFound(String userId) {
        return "Préférence introuvable pour : " + userId;
    }

    public static String authMethodAlreadyRegistered(String code) {
        return "Une méthode est déjà enregistrée sous le code : " + code;
    }

    public static String authMethodNotRegistered(String code) {
        return "Méthode d'authentification non enregistrée : " + code;
    }
}