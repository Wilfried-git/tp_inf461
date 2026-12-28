
# Objectif 1

## Texte d'origine
> Le système doit supporter plusieurs méthodes d'authentification (mot de passe, empreinte, reconnaissance faciale, OTP). Le code qui orchestre l'authentification ne doit pas connaître à la compilation la méthode choisie: la sélection se fait à l'exécution (selon la configuration d'un opérateur et les préférences du client). concevoir un mécanisme de création/instanciation flexible pour ces méthodes (facilité d'ajout d'une nouvelle méthode sans modifier le code client). Fournir exemple d'extension (ajouter une méthode « Réalité augmentée ») et tests montrant la substitution dynamique.

## Décomposition
* Supporter plusieurs méthodes d'authentification : `mot de passe`, `empreinte`, `reconnaissance faciale`, `OTP`.
* Le code qui orchestre l'authentification ne doit **pas connaître à la compilation** la méthode choisie (polymorphisme).
* Sélection **à l'exécution** selon la configuration d'un opérateur et les préférences du client.
* Concevoir un mécanisme de création/instanciation flexible (facilité d'ajout d'une nouvelle méthode **sans modifier le code client**).
* Fournir un exemple d'extension : ajouter une méthode **« Réalité augmentée »**.
* Écrire des tests montrant la **substitution dynamique**.


---

## il faut:

1. Diagramme de classes UML
2. Tableau à deux colonnes des UC
3. Diagramme de cas d'utilisation
4. Diagrammes de séquence UML

6. Pour chaque problème (1 à 12) :
   * Description brève de la solution retenue + justification architecturale (pourquoi c'est adapté).
   * Un fragment d'implémentation (code réel ou pseudo-code) montrant l'essentiel.
   * Tests ou scénarios de démonstration (unitaires/minitests).

8. Cahier de charges ET un document de conception

9. Code source de l'application sur GitHub.

9. Une interface graphique (`React js`, `Angular` ou `Flutter`) est fortement recommandée.

7. Rapport (max 1 page)expliquant les compromis, difficultés rencontrées et possibilités d'évolution.


**Jour de la présentation finale :** `09 Janvier 2026`

---
## resolution

### Portée de l'Objectif 1

L'Objectif 1 constitue la **couche d'accès et de sécurité (IAM)** du système : point d'entrée obligatoire pour la connexion et mécanisme transversal de validation des opérations sensibles.

### Modules et cas d'utilisation concernés
* **Connexion / Session (Front-end & API Gateway) :** Sélection dynamique de la méthode d'authentification à l'ouverture de session selon la configuration de l'opérateur et les préférences du client.
* **Transactions (Obj. 3) :** Ré-authentification forte (*Step-up authentication*) avant la validation d'opérations sensibles (ex. virement important, ajout de bénéficiaire), via un appel découplé à l'orchestrateur.
* **Gestion des Comptes (Obj. 8) :** Vérification d'identité lors de la modification de paramètres sensibles (activation/retrait de verrouillage, changement de plafond).
* **Configuration Multi-Opérateurs (Obj. 2) :** Application de politiques de sécurité propres à chaque opérateur (ex. mot de passe simple vs reconnaissance faciale ou OTP via le service SMS de l'Obj. 5).
* **Évolution système (Obj. 4) :** Ajout de nouvelles méthodes (ex. *Réalité augmentée*, Passkey) par simple extension et enregistrement en configuration globale, **sans modifier ni recompiler** les autres modules.

### Tableau des acteurs et cas d'utilisation (Objectif 1)

| Acteurs du système | Cas d'utilisation associés |
| :--- | :--- |
| **Client** | - S'authentifier (mot de passe, empreinte, reconnaissance faciale, OTP, réalité augmentée)<br>- Définir / modifier ses préférences d'authentification<br>- Valider une opération sensible (ré-authentification forte) |
| **Administrateur Opérateur** | - Configurer les méthodes d'authentification autorisées pour son opérateur<br>- Définir la méthode d'authentification par défaut de l'opérateur |
| **Administrateur Système** | - Enregistrer une nouvelle méthode d'authentification (extension dynamique, ex. *Réalité augmentée*)<br>- Activer / désactiver une méthode d'authentification dans le registre global |
| **Module Métier (ex. Transactions, Comptes)** | - Solliciter l'orchestrateur pour vérifier l'identité d'un client à l'exécution |
| **Service de Notification (ex. SMS)** | - Transmettre le code de vérification (cas de l'authentification par OTP) |

### 3. Diagramme de cas d'utilisation (Objectif 1)

```mermaid
flowchart LR
    %% Acteurs
    Client["👤 Client"]
    AdminOp["👤 Administrateur Opérateur"]
    AdminSys["👤 Administrateur Système"]
    ModMetier["⚙️ Module Métier<br/>(Transactions / Comptes)"]
    ServiceSMS["📩 Service de Notification<br/>(SMS)"]

    subgraph Sys ["Système d'Authentification (IAM - Objectif 1)"]
        UC1(["S'authentifier"])
        UC2(["Définir / modifier ses préférences d'authentification"])
        UC3(["Valider une opération sensible<br/>(Step-up auth)"])
        UC4(["Sélectionner dynamiquement la méthode"])
        UC5(["Envoyer un code OTP"])
        UC6(["Configurer les méthodes autorisées<br/>et par défaut de l'opérateur"])
        UC7(["Enregistrer une nouvelle méthode<br/>(ex. Réalité augmentée)"])
        UC8(["Activer / désactiver une méthode<br/>dans le registre global"])
    end

    %% Relations Acteurs - Cas d'utilisation
    Client --> UC1
    Client --> UC2
    Client --> UC3

    AdminOp --> UC6

    AdminSys --> UC7
    AdminSys --> UC8

    ModMetier --> UC3
    UC5 --> ServiceSMS

    %% Relations include / extend
    UC1 -. "&lt;&lt;include&gt;&gt;" .-> UC4
    UC3 -. "&lt;&lt;include&gt;&gt;" .-> UC1
    UC5 -. "&lt;&lt;extend&gt;&gt;<br/>[si méthode = OTP]" .-> UC1
```

### 4. Diagrammes de séquence UML (Objectif 1)
```mermaid
sequenceDiagram
    actor C as Client
    participant UI as Interface (Front-end)
    participant Orch as OrchestrateurAuth
    participant Reg as RegistreAuth (Factory)
    participant M as AuthStrategy (ex. OTP / Empreinte)
    participant SMS as ServiceSMS (Obj. 5)

    C->>UI: Demande de connexion (idClient, idOperateur)
    UI->>Orch: authentifier(idClient, idOperateur, credentials)
    Orch->>Orch: Déterminer la méthode (config opérateur + préférences client)
    Orch->>Reg: getMethode(nomMethode)
    Reg-->>Orch: instance AuthStrategy (ex. OtpAuth)

    alt Méthode == OTP
        Orch->>M: preparer(idClient)
        M->>SMS: envoyerNotificationSMS(dest, codeOTP)
        SMS-->>M: accusé d'envoi
    end

    Orch->>M: authentifier(credentials)
    M-->>Orch: résultat (succès / échec)
    Orch-->>UI: AuthResult (token / erreur)
    UI-->>C: Accès autorisé ou refusé

```

### 5. Diagramme de classes UML (Objectif 1)


```mermaid
classDiagram
    %% Common Interface (Strategy)
    class AuthMethod {
        <<interface>>
        +getCode() String
        +prepare(clientId: String) void
        +authenticate(credentials: AuthCredentials) AuthResult
    }

    %% Concrete Implementations
    class PasswordAuth {
        +getCode() String
        +prepare(clientId: String) void
        +authenticate(credentials: AuthCredentials) AuthResult
    }

    class FingerprintAuth {
        +getCode() String
        +prepare(clientId: String) void
        +authenticate(credentials: AuthCredentials) AuthResult
    }

    class FacialRecognitionAuth {
        +getCode() String
        +prepare(clientId: String) void
        +authenticate(credentials: AuthCredentials) AuthResult
    }

    class OtpAuth {
        +getCode() String
        +prepare(clientId: String) void
        +authenticate(credentials: AuthCredentials) AuthResult
    }

    %% Dynamic Extension
    class AugmentedRealityAuth {
        +getCode() String
        +prepare(clientId: String) void
        +authenticate(credentials: AuthCredentials) AuthResult
    }

    %% Singleton + Factory / Register Pattern
    class AuthMethodRegister {
        -instance: AuthMethodRegister$
        -AuthMethodRegister()
        +getInstance()$ AuthMethodRegister
        +register(method: AuthMethod) void
        +getMethod(code: String) AuthMethod
        +unregister(code: String) void
        +getAvailableCodes() List~String~
    }

    %% Segregated SRP Interfaces (ISP)
    class OperatorAuthPolicyProvider {
        <<interface>>
        +getAllowedMethods(operatorId: String) List~String~
        +getDefaultMethod(operatorId: String) String
    }

    class ClientAuthPreferenceProvider {
        <<interface>>
        +getPreferredMethod(clientId: String) String
    }

    %% Handler (Decoupled Client Code)
    class AuthHandler {
        +handle(clientId: String, operatorId: String, credentials: AuthCredentials) AuthResult
    }

    %% Result Object
    class AuthResult {
        -success: boolean
        -methodUsed: String
        -token: String
        -errorMessage: String
        +isSuccess() boolean
        +getToken() String
    }

    %% Placeholder Classes
    class AuthCredentials
    class SmsNotificationService

    %% Realization (Interface Implementation)
    AuthMethod <|.. PasswordAuth
    AuthMethod <|.. FingerprintAuth
    AuthMethod <|.. FacialRecognitionAuth
    AuthMethod <|.. OtpAuth
    AuthMethod <|.. AugmentedRealityAuth

    %% Aggregation Relations
    AuthHandler o-- AuthMethodRegister
    AuthHandler o-- OperatorAuthPolicyProvider
    AuthHandler o-- ClientAuthPreferenceProvider
    AuthMethodRegister o-- "0..*" AuthMethod : -methods
    OtpAuth o-- SmsNotificationService

    %% Standard UML Dependency Stereotypes
    AuthHandler ..> AuthMethod : «use»
    AuthHandler ..> AuthCredentials : «use»
    AuthHandler ..> AuthResult : «use»
    AuthMethodRegister ..> AuthMethod : «instantiate»
    AuthMethod ..> AuthCredentials : «use»
    AuthMethod ..> AuthResult : «create»

```

### 6. Solution retenue
La solution combine quatre patrons de conception pour découpler totalement l'orchestration de l'authentification des implémentations concrètes :
* **Strategy (`AuthMethod`)** : Définit un contrat commun (`getCode`, `prepare`, `authenticate`) implémenté par chaque méthode (mot de passe, empreinte, reconnaissance faciale, OTP, et l'extension *Réalité augmentée*).
* **Registry / Factory (`AuthMethodRegister`)** : Stocke et fournit dynamiquement les instances `AuthMethod` à partir de leur code, évitant tout `new` ou `switch/case` dans le code client.
* **Singleton (`AuthMethodRegister.getInstance()`)** : Garantit un point d'enregistrement unique et partagé dans toute l'application (en cohérence avec l'Objectif 4).
* **SRP / ISP (`OperatorAuthPolicyProvider` & `ClientAuthPreferenceProvider`)** : Ségrègue les responsabilités en deux interfaces spécialisées chargées uniquement de fournir les méthodes autorisées/par défaut de l'opérateur et la préférence du client.

### 7. Justification architecturale
* **Ouvert à l'extension, fermé à la modification (OCP)** : Ajouter une nouvelle méthode (ex. `AugmentedRealityAuth`) consiste uniquement à créer une classe implémentant `AuthMethod` et à l'enregistrer dans `AuthMethodRegister`. `AuthHandler` n'est jamais modifié ni recompilé.
* **Sélection dynamique à l'exécution (Polymorphisme)** : `AuthHandler` manipule uniquement l'interface `AuthMethod`. Il ignore à la compilation quelle méthode sera exécutée.
* **Testabilité et modularité** : Les interfaces ségrégées facilitent le *mocking* lors des tests unitaires et isolent la logique métier de la couche IAM.

---

### 8. Fragment d'implémentation (Pseudo-code mettant en évidence `AuthHandler`)

```java
// Contrat commun (Strategy)
public interface AuthMethod {
    String getCode();
    void prepare(String clientId);
    AuthResult authenticate(AuthCredentials credentials);
}

// Registre global extensible (Singleton + Registry/Factory)
public class AuthMethodRegister {
    private static AuthMethodRegister instance;
    private final List<AuthMethod> methods = new ArrayList<>();

    private AuthMethodRegister() {}

    public static AuthMethodRegister getInstance() {
        if (instance == null) {
            instance = new AuthMethodRegister();
        }
        return instance;
    }

    public void register(AuthMethod method) {
        methods.add(method);
    }

    public AuthMethod getMethod(String code) {
        return methods.stream()
                .filter(m -> m.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Méthode non trouvée : " + code));
    }

    public void unregister(String code) {
        methods.removeIf(m -> m.getCode().equalsIgnoreCase(code));
    }
}

// Orchestrateur découplé (Code client)
public class AuthHandler {
    private final AuthMethodRegister register;
    private final OperatorAuthPolicyProvider operatorPolicy;
    private final ClientAuthPreferenceProvider clientPreference;

    public AuthHandler(
            AuthMethodRegister register,
            OperatorAuthPolicyProvider operatorPolicy,
            ClientAuthPreferenceProvider clientPreference) {
        this.register = register;
        this.operatorPolicy = operatorPolicy;
        this.clientPreference = clientPreference;
    }

    /**
     * Point d'entrée unique : ne connaît aucune implémentation concrète à la compilation.
     */
    public AuthResult handle(String clientId, String operatorId, AuthCredentials credentials) {
        // 1. Récupérer la politique de l'opérateur et la préférence du client
        List<String> allowedMethods = operatorPolicy.getAllowedMethods(operatorId);
        String preferredMethod = clientPreference.getPreferredMethod(clientId);
        String defaultMethod = operatorPolicy.getDefaultMethod(operatorId);

        // 2. Sélectionner dynamiquement le code de la méthode à exécuter
        String selectedCode = allowedMethods.contains(preferredMethod)
                ? preferredMethod
                : defaultMethod;

        // 3. Récupérer l'instance via le registre (polymorphisme)
        AuthMethod method = register.getMethod(selectedCode);

        // 4. Préparer (ex. envoi OTP si nécessaire) et authentifier
        method.prepare(clientId);
        return method.authenticate(credentials);
    }
}

// Exemple d'extension ajoutée sans modifier AuthHandler
public class AugmentedRealityAuth implements AuthMethod {
    @Override
    public String getCode() { return "AR"; }

    @Override
    public void prepare(String clientId) { /* Initialiser la session AR */ }

    @Override
    public AuthResult authenticate(AuthCredentials credentials) {
        // Logique de validation par réalité augmentée
        return new AuthResult(true, "AR", "token_ar_123", null);
    }
}
```

### 9. Matrice de traçabilité et des tests (Objectif 1)

| ID Test (Nom de la méthode) | Exigence couverte | Inputs (Entrées) | Expected (Résultat attendu) | Result (Statut) |
| :--- | :--- | :--- | :--- | :--- |
| `should_register_and_retrieve_auth_method` | Enregistrement / Factory dynamique | `register.register(new PasswordAuth())`, appel `getMethod("PASSWORD")` | Retourne une instance non nulle de `PasswordAuth` avec `getCode() == "PASSWORD"` | `PASS/FAIL` |
| `should_select_client_preferred_method_when_allowed` | Sélection à l'exécution selon préférences + opérateur | `allowed=["PASSWORD", "FINGERPRINT"]`, `preferred="FINGERPRINT"`, `default="PASSWORD"` | `AuthHandler.handle(...)` exécute `FingerprintAuth` et retourne `AuthResult(success=true, methodUsed="FINGERPRINT")` | `PASS/FAIL` |
| `should_fallback_to_operator_default_when_preferred_disallowed` | Respect de la politique opérateur | `allowed=["PASSWORD", "OTP"]`, `preferred="FINGERPRINT"`, `default="OTP"` | `AuthHandler.handle(...)` ignore la préférence et exécute `OtpAuth` (`methodUsed="OTP"`) | `PASS/FAIL` |
| `should_prepare_and_send_otp_before_authentication` | Étape de préparation (intégration Service SMS Obj. 5) | `operatorId="OP_A"` imposant `"OTP"`, `clientId="C01"` | La méthode `prepare("C01")` est appelée (envoi SMS) avant `authenticate(credentials)` | `PASS/FAIL` |
| `should_extend_with_augmented_reality_without_modifying_handler` | Extensibilité (OCP) : ajout de « Réalité augmentée » | `register.register(new AugmentedRealityAuth())`, `allowed=["AR"]`, `preferred="AR"` | `AuthHandler.handle(...)` exécute `AugmentedRealityAuth` et retourne `AuthResult(success=true, methodUsed="AR")` sans modification de `AuthHandler` | `PASS/FAIL` |
| `should_substitute_method_dynamically_at_runtime` | Substitution dynamique | 1er appel : `preferred="PASSWORD"`. 2e appel (même instance `AuthHandler`) : `preferred="AR"` | 1er appel retourne `methodUsed="PASSWORD"`, 2e appel retourne `methodUsed="AR"` | `PASS/FAIL` |
| `should_throw_exception_for_unregistered_method` | Gestion d'erreur (registre) | `preferred="UNKNOWN"`, `default="UNKNOWN"`, `allowed=["UNKNOWN"]` | `AuthMethodRegister.getMethod("UNKNOWN")` lève `IllegalArgumentException` | `PASS/FAIL` |
| `should_unregister_auth_method_dynamically` | Désactivation dans le registre global | `register.register(ar)`, puis `register.unregister("AR")`, puis `getMethod("AR")` | Après désenregistrement, `getMethod("AR")` lève `IllegalArgumentException` | `PASS/FAIL` |