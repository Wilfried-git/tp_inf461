# Objectif 5

## Texte d'origine
> Le prestataire SMS fournit une API REST différente selon le fournisseur (fournisseur A attend JSON X, fournisseur B SOAP, fournisseur C une URL particulière). Le reste de l'application veut appeler un service << envoyerNotificationSMS(dest, message) >> de façon uniforme. On doit pouvoir changer de prestataire sans modifier le code métier. proposer une couche d'abstraction qui homogénéise l'usage du service SMS et montrer comment ajouter un nouveau fournisseur sans toucher le reste du système.

## Décomposition
* Gérer plusieurs **fournisseurs SMS** ayant des API différentes :
  * `fournisseur A` (attend `JSON X`)
  * `fournisseur B` (`SOAP`)
  * `fournisseur C` (une `URL particulière`)
* Exposer un service uniforme au reste de l'application : **`envoyerNotificationSMS(dest, message)`** (généralisé via `NotificationMessage` et `NotificationChannel` pour anticiper l'Obj. 7).
* Permettre de **changer de prestataire** sans modifier le **code métier**.
* Proposer une **couche d'abstraction** qui homogénéise l'usage du service de notification (patron *Adapter*).
* Montrer comment **ajouter un nouveau fournisseur** sans toucher le reste du système.

---

## résolution

### Portée de l'Objectif 5

L'Objectif 5 constitue la **passerelle technique unique de notification** du système : il isole le domaine métier des formats HTTP hétérogènes des prestataires externes (JSON, SOAP, URL spécifique) tout en préparant la généralisation multi-canaux (`SMS`, `EMAIL`, `PUSH`, `APP`) requise pour l'Objectif 7.

### Modules et cas d'utilisation concernés
* **Authentification (Obj. 1) :** `OtpAuth` déclenche l'envoi d'un code de vérification sur le canal `SMS` sans connaître le prestataire actif ni son protocole.
* **Opérateurs (Obj. 2) :** `OrangeNotifier` et `MtnNotifier` formatent le message selon les règles de l'opérateur puis délèguent l'expédition technique à `SendNotificationHandler`.
* **Ressources globales (Obj. 4) :** `NotificationSenderRegistry` centralise les adaptateurs actifs dans un registre unique, partagé et *thread-safe*.
* **Notifications administrateur (Obj. 7) :** L'objet-valeur `NotificationMessage` intègre déjà `channel`, `subject`, `body`, `priority` et `attachmentUrl` pour permettre l'envoi futur de notifications composées (texte + pièce jointe + priorité) sur différents canaux (`SMS`, `EMAIL`, `PUSH`, `APP`).
* **Évolution système (OCP) :** Remplacer un prestataire SMS ou ajouter un nouveau fournisseur (ex. Twilio, Infobip, ou un adaptateur Email/Push) se fait par simple ajout d'une nouvelle classe implémentant `NotificationSender` et son enregistrement dans le registre, **sans modifier ni recompiler** le code métier.

### Tableau des acteurs et cas d'utilisation (Objectif 5)

| Acteurs du système | Cas d'utilisation associés |
| :--- | :--- |
| **Administrateur Système** | - Enregistrer un nouveau prestataire / adaptateur de notification<br>- Remplacer dynamiquement le prestataire actif pour un canal donné (`SMS`, `EMAIL`, `PUSH`, `APP`) |
| **Module Métier (`user/`, `operator/`, `transaction/`)** | - Envoyer une notification de manière uniforme via `SendNotificationHandler.handle(NotificationMessage)` sans connaître le protocole technique |
| **Administrateur (`ADMIN_OPERATOR` / `ADMIN_SYSTEM`)** | - Préparer et envoyer une notification composée (texte, priorité, pièce jointe optionnelle) sur le canal choisi *(pont vers l'Obj. 7)* |
| **Prestataire Externe (Fournisseur A : JSON, B : SOAP, C : URL)** | - Recevoir une requête HTTP adaptée à son format propriétaire (`POST JSON`, `POST XML SOAP`, `GET URL`)<br>- Retourner un accusé d'envoi traduit en `NotificationResult` |

### 3. Diagramme de cas d'utilisation (Objectif 5)

```mermaid
flowchart LR
    %% Acteurs
    AdminSys["👤 Administrateur Système"]
    Admin["👤 Administrateur"]
    ModMetier["⚙️ Module Métier<br/>(user / operator / transaction)"]
    ExtA["🌐 Prestataire A<br/>(HTTP POST JSON)"]
    ExtB["🌐 Prestataire B<br/>(HTTP POST SOAP)"]
    ExtC["🌐 Prestataire C<br/>(HTTP GET URL)"]

    subgraph Sys ["Système de Notification Unifié (Objectif 5)"]
        UC1(["Envoyer une notification<br/>(SendNotificationHandler)"])
        UC2(["Résoudre l'adaptateur actif<br/>selon le canal"])
        UC3(["Adapter la requête au protocole<br/>du prestataire"])
        UC4(["Enregistrer un nouveau fournisseur"])
        UC5(["Remplacer dynamiquement<br/>le fournisseur actif"])
    end

    %% Relations Acteurs - Cas d'utilisation
    ModMetier --> UC1
    Admin --> UC1
    AdminSys --> UC4
    AdminSys --> UC5

    UC3 --> ExtA
    UC3 --> ExtB
    UC3 --> ExtC

    %% Relations include
    UC1 -. "&lt;&lt;include&gt;&gt;" .-> UC2
    UC1 -. "&lt;&lt;include&gt;&gt;" .-> UC3

```

### 4. Diagrammes de séquence UML (Objectif 5)

```mermaid
sequenceDiagram
    participant Caller as Module Métier / Admin
    participant Handler as SendNotificationHandler
    participant Reg as NotificationSenderRegistry
    participant Adapter as NotificationSender (ex. JsonSmsAdapter)
    participant API as Prestataire Externe (HTTP)

    Caller->>Handler: handle(NotificationMessage)
    Handler->>Reg: getSender(message.channel())
    Reg-->>Handler: instance NotificationSender (ex. JsonSmsAdapter)
    Handler->>Adapter: send(message)
    Adapter->>Adapter: Traduire NotificationMessage en requête HTTP (JSON / SOAP / URL)
    Adapter->>API: Requête HTTP (POST / GET)
    API-->>Adapter: Réponse HTTP (200 OK / Erreur)
    Adapter-->>Handler: NotificationResult (success / failure)
    Handler-->>Caller: NotificationResult

```

### 5. Diagramme de classes UML (Objectif 5)

```mermaid
classDiagram
    %% Enumerations & Value Objects
    class NotificationChannel {
        <<enumeration>>
        SMS
        EMAIL
        PUSH
        APP
    }

    class NotificationPriority {
        <<enumeration>>
        LOW
        NORMAL
        HIGH
    }

    class NotificationMessage {
        <<record>>
        +channel: NotificationChannel
        +destination: String
        +subject: String
        +body: String
        +priority: NotificationPriority
        +attachmentUrl: String
        +sms(phoneNumber, body)$ NotificationMessage
        +email(email, subject, body)$ NotificationMessage
        +inApp(userId, body)$ NotificationMessage
        +push(deviceToken, title, body)$ NotificationMessage
    }

    class NotificationResult {
        <<record>>
        +success: boolean
        +channel: NotificationChannel
        +destination: String
        +errorMessage: String
        +success(channel, destination)$ NotificationResult
        +failure(channel, destination, errorMessage)$ NotificationResult
    }

    %% Target Interface (Adapter Pattern)
    class NotificationSender {
        <<interface>>
        +getChannel() NotificationChannel
        +send(message: NotificationMessage) NotificationResult
    }

    %% Concrete Adapters
    class ProviderAJsonAdapter {
        +getChannel() NotificationChannel
        +send(message: NotificationMessage) NotificationResult
    }

    class ProviderBSoapAdapter {
        +getChannel() NotificationChannel
        +send(message: NotificationMessage) NotificationResult
    }

    class ProviderCUrlAdapter {
        +getChannel() NotificationChannel
        +send(message: NotificationMessage) NotificationResult
    }

    %% Singleton Registry
    class NotificationSenderRegistry {
        -INSTANCE: NotificationSenderRegistry$
        -senders: Map~NotificationChannel, NotificationSender~
        -NotificationSenderRegistry()
        +getInstance()$ NotificationSenderRegistry
        +register(sender: NotificationSender) void
        +replace(sender: NotificationSender) void
        +getSender(channel: NotificationChannel) NotificationSender
        +getAvailableChannels() Collection~NotificationChannel~
        +clear() void
    }

    %% Application Handler (Decoupled Client)
    class SendNotificationHandler {
        +handle(message: NotificationMessage) NotificationResult
    }

    %% Realizations
    NotificationSender <|.. ProviderAJsonAdapter
    NotificationSender <|.. ProviderBSoapAdapter
    NotificationSender <|.. ProviderCUrlAdapter

    %% Aggregations & Dependencies
    NotificationSenderRegistry o-- "0..*" NotificationSender : -senders
    SendNotificationHandler ..> NotificationSenderRegistry : «use»
    SendNotificationHandler ..> NotificationSender : «use»
    SendNotificationHandler ..> NotificationMessage : «use»
    SendNotificationHandler ..> NotificationResult : «use»
    NotificationSender ..> NotificationMessage : «use»
    NotificationSender ..> NotificationResult : «create»
    NotificationMessage --> NotificationChannel
    NotificationMessage --> NotificationPriority

```

### 6. Solution retenue

La solution combine trois patrons pour découpler totalement le domaine métier des API HTTP externes et préparer l'Objectif 7 :

* **Adapter (`NotificationSender`)** : Définit un contrat cible unique (`getChannel`, `send(NotificationMessage)`) implémenté par chaque adaptateur technique (`ProviderAJsonAdapter`, `ProviderBSoapAdapter`, `ProviderCUrlAdapter`). Chaque adaptateur traduit `NotificationMessage` dans le format HTTP attendu par son fournisseur (`POST JSON`, `POST SOAP`, `GET URL`).
* **Registry (`NotificationSenderRegistry`)** : Stocke et résout dynamiquement l'adaptateur actif en fonction du `NotificationChannel` (`SMS`, `EMAIL`, `PUSH`, `APP`), sans aucun `if/else` ou `switch` dans le code métier.
* **Singleton (`NotificationSenderRegistry.getInstance()`)** : Garantit un point d'enregistrement unique, partagé et *thread-safe* (`ConcurrentHashMap`), aligné avec l'Objectif 4.

### 7. Justification architecturale

* **Ouvert à l'extension, fermé à la modification (OCP)** : Ajouter un nouveau prestataire SMS (ou un nouveau canal Email/Push) consiste uniquement à créer une classe implémentant `NotificationSender` et à l'enregistrer via `register(...)` ou `replace(...)`. `SendNotificationHandler` n'est jamais modifié.
* **Découplage total de l'infrastructure** : Le cœur métier (`notification/domain/` et `notification/application/`) reste 100 % Java pur, indépendant de Spring et des bibliothèques HTTP.
* **Évolutivité vers l'Objectif 7** : L'utilisation de `NotificationMessage` (avec `channel`, `subject`, `priority`, `attachmentUrl`) évite une future réécriture lorsqu'il faudra envoyer des notifications composées à des groupes de comptes.

---

### 8. Fragment d'implémentation (Code métier Java pur)

```java
// Contrat cible (Adapter)
public interface NotificationSender {
    NotificationChannel getChannel();
    NotificationResult send(NotificationMessage message);
}

// Registre global thread-safe (Singleton + Registry)
public class NotificationSenderRegistry {
    private static final NotificationSenderRegistry INSTANCE = new NotificationSenderRegistry();
    private final Map<NotificationChannel, NotificationSender> senders = new ConcurrentHashMap<>();

    private NotificationSenderRegistry() {}

    public static NotificationSenderRegistry getInstance() {
        return INSTANCE;
    }

    public void register(NotificationSender sender) {
        NotificationChannel channel = sender.getChannel();
        if (senders.containsKey(channel)) {
            throw new IllegalStateException(NotificationMessages.senderAlreadyRegistered(channel.name()));
        }
        senders.put(channel, sender);
    }

    public void replace(NotificationSender sender) {
        senders.put(sender.getChannel(), sender);
    }

    public NotificationSender getSender(NotificationChannel channel) {
        NotificationSender sender = senders.get(channel);
        if (sender == null) {
            throw new EntityNotFoundException(NotificationMessages.senderNotRegistered(channel.name()));
        }
        return sender;
    }
}

// Point d'entrée unique découplé (Application Handler)
public class SendNotificationHandler {

    public NotificationResult handle(NotificationMessage message) {
        if (message == null) {
            throw new IllegalArgumentException(NotificationMessages.NULL_MESSAGE);
        }
        NotificationSender sender = NotificationSenderRegistry.getInstance().getSender(message.channel());
        return sender.send(message);
    }
}

// Exemple d'utilisation uniforme depuis n'importe quel module
NotificationMessage sms = NotificationMessage.sms("691234567", "Votre code OTP est 4829");
NotificationResult result = new SendNotificationHandler().handle(sms);

```

### 9. Matrice de traçabilité et des tests (Objectif 5)

| ID Test (Nom de la méthode) | Exigence couverte | Inputs (Entrées) | Expected (Résultat attendu) | Result (Statut) |
| --- | --- | --- | --- | --- |
| `should_register_and_retrieve_sender_by_channel` | Enregistrement / résolution par canal | `registry.register(jsonSmsAdapter)`, appel `getSender(SMS)` | Retourne l'instance `jsonSmsAdapter` | `PASS/FAIL` |
| `should_send_sms_uniformly_via_json_adapter` | Envoi uniforme (Fournisseur A : JSON) | `handler.handle(NotificationMessage.sms("691234567", "OTP 1234"))` | `NotificationResult(success=true, channel=SMS)`, payload traduit en JSON | `PASS/FAIL` |
| `should_replace_provider_dynamically_without_modifying_handler` | Substitution dynamique (OCP) | `registry.replace(soapSmsAdapter)`, même appel `handler.handle(sms)` | `NotificationResult(success=true, channel=SMS)`, envoi effectué via SOAP sans modifier `SendNotificationHandler` | `PASS/FAIL` |
| `should_add_custom_url_provider_without_modifying_domain` | Ajout d'un 3e fournisseur (Fournisseur C : URL) | `registry.replace(urlSmsAdapter)`, appel `handler.handle(sms)` | `NotificationResult(success=true, channel=SMS)`, requête formatée en paramètres d'URL | `PASS/FAIL` |
| `should_route_notification_to_correct_channel` | Généralisation multi-canaux (Obj. 7) | Enregistrement d'un sender `SMS` et d'un sender `APP`, appel `handle(inApp(...))` | Seul l'adaptateur `APP` est appelé, pas l'adaptateur `SMS` | `PASS/FAIL` |
| `should_throw_exception_when_message_is_null` | Validation d'entrée dans le handler | `handler.handle(null)` | Lève `IllegalArgumentException` | `PASS/FAIL` |
| `should_throw_exception_for_unregistered_channel` | Gestion d'erreur (canal manquant) | `registry.clear()`, appel `handler.handle(NotificationMessage.email(...))` | Lève `EntityNotFoundException` | `PASS/FAIL` |
| `should_prevent_duplicate_registration_for_same_channel` | Intégrité du registre | Double appel `registry.register(...)` sur `SMS` | Le second appel lève `IllegalStateException` | `PASS/FAIL` |
