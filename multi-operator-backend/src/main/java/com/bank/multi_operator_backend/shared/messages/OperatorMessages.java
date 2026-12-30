package com.bank.multi_operator_backend.shared.messages;

public final class OperatorMessages {
    public static final String EMPTY_OPERATOR_CODE = "Le code opérateur ne peut pas être vide";

    private OperatorMessages() {
    }

    public static String operatorNotRegistered(String code) {
        return "Boîte à outils opérateur non enregistrée : " + code;
    }

    public static String operatorAlreadyRegistered(String code) {
        return "Une boîte à outils opérateur est déjà enregistrée sous le code : " + code;
    }

    public static String invalidAccountForOperator(String accountNumber, String operatorCode) {
        return "Le numéro de compte " + accountNumber + " est invalide pour l'opérateur " + operatorCode;
    }

    public static String subscriptionConfirmed(String userId) {
        return "Abonnement confirmé pour l'utilisateur " + userId;
    }
}