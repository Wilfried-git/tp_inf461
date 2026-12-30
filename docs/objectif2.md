# Objectif 2

## Texte d'origine

> Chaque opérateur fournit un ensemble d'objets cohérents : validateurs de compte, calculateurs de taux, modules de notification, et adaptateurs vers des systèmes externes. L'ensemble d'objets d'un opérateur doit rester cohérent entre eux (par ex. un calculateur de taux X fonctionne avec le validateur X) de façon centralisée. Proposer une façon de regrouper et d'instancier ces familles d'objets pour un opérateur, et montrer comment basculer d'un opérateur A vers un opérateur B avec minimum de modifications.

## Décomposition

* Fournir, pour chaque opérateur, un **ensemble d'objets cohérents** (famille de produits) :
* `validateurs de compte` (`AccountValidator`)
* `calculateurs de taux` (`RateCalculator`)
* `modules de notification` (`NotificationModule`)
* `adaptateurs vers des systèmes externes` (`ExternalSystemAdapter`)


* Garantir que les objets d'un même opérateur restent **cohérents entre eux** de façon centralisée (impossible de mélanger le validateur d'un opérateur A avec le calculateur d'un opérateur B).
* Proposer un mécanisme pour **regrouper et instancier ces familles d'objets** par opérateur (*Abstract Factory* + *Registry*).
* Montrer comment **basculer d'un opérateur A vers un opérateur B** avec un **minimum de modifications** (sans modifier le code métier client).

---

## Résolution

### 1. Portée de l'Objectif 2

L'Objectif 2 constitue le **cœur multi-opérateurs (`operator/`)** du système. Contrairement au module `user/` (Obj. 1) où les méthodes d'authentification sont isolées (*Strategy*), chaque opérateur est ici une **famille de 4 objets interdépendants** (*Abstract Factory*) qui représentent uniquement les **points de variation** propres à l'opérateur — sans dupliquer la logique métier globale.

| Interface (Contrat dans `operator/domain/`) | Rôle (Point de variation opérateur) | Où vit la vraie logique métier ? |
| --- | --- | --- |
| **`AccountValidator`** | Règle de format/validité propre à l'opérateur (`validate(accountNumber)`). | Cycle de vie des comptes (ouverture, solde, verrouillage, plafonds Obj. 8) → futur module `account/`. |
| **`RateCalculator`** | Calcul des frais/taux propres à l'opérateur (`calculateFee(amount)`). | Orchestration des transactions (Obj. 3) → futur module `transaction/` (`TransactionBuilder`). |
| **`NotificationModule`** | Formatage des messages selon la charte de l'opérateur (`notify(dest, message)`). | Envoi technique SMS (Obj. 5) et campagnes groupées (Obj. 7) → module `notification/`. |
| **`ExternalSystemAdapter`** | Client HTTP/REST/SOAP simulé vers l'API de l'opérateur (`executeTransfer(...)`). | Confiné dans `operator/infrastructure/` pour isoler le domaine des protocoles externes. |

### Modules et cas d'utilisation concernés

* **Transactions (Obj. 3) :** Le `TransactionBuilder` sollicite l'`OperatorFactory` de l'opérateur courant pour obtenir le validateur, le calculateur de taux et l'adaptateur externe compatibles entre eux.
* **Notifications (Obj. 4 & 5) :** Le `NotificationModule` de l'opérateur formate le message puis délègue l'envoi technique au service SMS global uniformisé (`envoyerNotificationSMS`).
* **Configuration & Administration (Rôles dans une app unique) :**
* `ADMIN_SYSTEM` enregistre/active/désactive les opérateurs dans le registre global (`OperatorFactoryRegistry`).
* `ADMIN_OPERATOR` (rattaché à un `operatorId`) accède uniquement aux paramètres de **son** opérateur.


* **Clôture journalière & Contrôles (Obj. 9, 11, 12) :** Récupèrent dynamiquement les composants de l'opérateur ciblé sans couplage à une classe concrète.

---

### 2. Tableau des acteurs et cas d'utilisation (Objectif 2)

| Acteurs du système | Cas d'utilisation associés |
| --- | --- |
| **Administrateur Système (`ADMIN_SYSTEM`)** | - Enregistrer une nouvelle fabrique d'opérateur dans le registre global<br>

<br>- Activer / désactiver un opérateur<br>

<br>- Basculer l'opérateur actif par défaut |
| **Administrateur Opérateur (`ADMIN_OPERATOR`)** | - Consulter et ajuster la configuration propre à son opérateur (`operatorId`) |
| **Module Métier (`transaction/`, `account/`, etc.)** | - Demander la famille d'objets cohérents d'un opérateur à l'exécution (`getFactory(operatorId)`)<br>

<br>- Valider un compte, calculer des frais, notifier et exécuter un appel externe via les interfaces abstraites |
| **Système Externe de l'Opérateur** | - Recevoir et traiter les requêtes de transfert / vérification via `ExternalSystemAdapter` |

---

### 3. Diagramme de cas d'utilisation (Objectif 2)

```mermaid
flowchart LR
    %% Acteurs
    AdminSys["👤 ADMIN_SYSTEM"]
    AdminOp["👤 ADMIN_OPERATOR"]
    ModMetier["⚙️ Module Métier<br/>(Transactions / Comptes)"]
    SysExt["🌐 Système Externe<br/>(API Orange / MTN / BankX)"]

    subgraph Sys ["Système Multi-Opérateurs (operator/ - Objectif 2)"]
        UC1(["Enregistrer une fabrique d'opérateur"])
        UC2(["Activer / désactiver un opérateur"])
        UC3(["Configurer les paramètres<br/>de son opérateur"])
        UC4(["Obtenir la famille cohérente<br/>(OperatorFactory)"])
        UC5(["Valider un compte"])
        UC6(["Calculer les taux / frais"])
        UC7(["Formater & déclencher une notification"])
        UC8(["Exécuter une opération externe"])
    end

    %% Relations Acteurs - Cas d'utilisation
    AdminSys --> UC1
    AdminSys --> UC2
    AdminOp --> UC3

    ModMetier --> UC4
    ModMetier --> UC5
    ModMetier --> UC6
    ModMetier --> UC7
    ModMetier --> UC8

    UC8 --> SysExt

    %% Relations include
    UC5 -. "&lt;&lt;include&gt;&gt;" .-> UC4
    UC6 -. "&lt;&lt;include&gt;&gt;" .-> UC4
    UC7 -. "&lt;&lt;include&gt;&gt;" .-> UC4
    UC8 -. "&lt;&lt;include&gt;&gt;" .-> UC4

```

---

### 4. Diagramme de séquence UML (Objectif 2)

```mermaid
sequenceDiagram
    participant Client as Code Métier (ex. Transaction)
    participant Reg as OperatorFactoryRegistry
    participant Fac as OperatorFactory (Orange / MTN)
    participant Val as AccountValidator
    participant Rate as RateCalculator
    participant Ext as ExternalSystemAdapter
    participant Notif as NotificationModule

    Client->>Reg: getFactory("ORANGE")
    Reg-->>Client: instance OrangeFactory (en tant que OperatorFactory)

    Client->>Fac: createAccountValidator()
    Fac-->>Client: OrangeAccountValidator
    Client->>Fac: createRateCalculator()
    Fac-->>Client: OrangeRateCalculator
    Client->>Fac: createExternalSystemAdapter()
    Fac-->>Client: OrangeExternalAdapter
    Client->>Fac: createNotificationModule()
    Fac-->>Client: OrangeNotificationModule

    Client->>Val: validate("699001122")
    Val-->>Client: true
    Client->>Rate: calculateFee(10000)
    Rate-->>Client: 200
    Client->>Ext: executeTransfer("699001122", 10000)
    Ext-->>Client: succès (ref TX-123)
    Client->>Notif: notify("699001122", "Transfert effectué")
    Notif-->>Client: envoyé

```

---

### 5. Diagramme de classes UML (Objectif 2)

```mermaid
classDiagram
    %% Abstract Factory (Domain)
    class OperatorFactory {
        <<interface>>
        +getOperatorCode() String
        +createAccountValidator() AccountValidator
        +createRateCalculator() RateCalculator
        +createNotificationModule() NotificationModule
        +createExternalSystemAdapter() ExternalSystemAdapter
    }

    %% Abstract Products (Domain)
    class AccountValidator {
        <<interface>>
        +validate(accountNumber: String) boolean
    }
    class RateCalculator {
        <<interface>>
        +calculateFee(amount: double) double
    }
    class NotificationModule {
        <<interface>>
        +notify(destination: String, message: String) void
    }
    class ExternalSystemAdapter {
        <<interface>>
        +executeTransfer(targetAccount: String, amount: double) String
    }

    %% Concrete Family A (Infrastructure: orange/)
    class OrangeFactory {
        +getOperatorCode() String
        +createAccountValidator() AccountValidator
        +createRateCalculator() RateCalculator
        +createNotificationModule() NotificationModule
        +createExternalSystemAdapter() ExternalSystemAdapter
    }
    class OrangeAccountValidator
    class OrangeRateCalculator
    class OrangeNotificationModule
    class OrangeExternalAdapter

    %% Concrete Family B (Infrastructure: mtn/)
    class MtnFactory {
        +getOperatorCode() String
        +createAccountValidator() AccountValidator
        +createRateCalculator() RateCalculator
        +createNotificationModule() NotificationModule
        +createExternalSystemAdapter() ExternalSystemAdapter
    }
    class MtnAccountValidator
    class MtnRateCalculator
    class MtnNotificationModule
    class MtnExternalAdapter

    %% Registry (Singleton / Factory Locator)
    class OperatorFactoryRegistry {
        -instance: OperatorFactoryRegistry$
        -factories: Map~String, OperatorFactory~
        +getInstance()$ OperatorFactoryRegistry
        +register(factory: OperatorFactory) void
        +getFactory(operatorCode: String) OperatorFactory
        +unregister(operatorCode: String) void
        +getAvailableOperators() Collection~String~
    }

    %% Realizations - Factories
    OperatorFactory <|.. OrangeFactory
    OperatorFactory <|.. MtnFactory

    %% Realizations - Products
    AccountValidator <|.. OrangeAccountValidator
    AccountValidator <|.. MtnAccountValidator
    RateCalculator <|.. OrangeRateCalculator
    RateCalculator <|.. MtnRateCalculator
    NotificationModule <|.. OrangeNotificationModule
    NotificationModule <|.. MtnNotificationModule
    ExternalSystemAdapter <|.. OrangeExternalAdapter
    ExternalSystemAdapter <|.. MtnExternalAdapter

    %% Registry & Client Dependencies
    OperatorFactoryRegistry o-- "0..*" OperatorFactory : -factories
    OrangeFactory ..> OrangeAccountValidator : «create»
    OrangeFactory ..> OrangeRateCalculator : «create»
    OrangeFactory ..> OrangeNotificationModule : «create»
    OrangeFactory ..> OrangeExternalAdapter : «create»
    MtnFactory ..> MtnAccountValidator : «create»
    MtnFactory ..> MtnRateCalculator : «create»
    MtnFactory ..> MtnNotificationModule : «create»
    MtnFactory ..> MtnExternalAdapter : «create»

```

---

### 6. Solution retenue

La solution combine trois patrons alignés avec le module `user/` :

* **Abstract Factory (`OperatorFactory`)** : Regroupe et instancie les 4 contrats cohérents (`AccountValidator`, `RateCalculator`, `NotificationModule`, `ExternalSystemAdapter`) pour chaque opérateur.
* **Registry / Factory Locator (`OperatorFactoryRegistry`)** : Stocke les fabriques enregistrées par code (`"ORANGE"`, `"MTN"`, `"BANK_X"`) et permet de basculer dynamiquement d'un opérateur à l'autre sans `if/else` ni `switch`.
* **Singleton (`OperatorFactoryRegistry.getInstance()`)** : Garantit un registre global unique et partagé dans toute l'application.

### 7. Justification architecturale

* **Cohérence de famille garantie à la construction** : Un appelant récupère une unique `OperatorFactory` ; tous les objets qu'elle crée appartiennent nécessairement au même opérateur.
* **Bascule A → B instantanée (OCP)** : Passer de *Orange* à *MTN* se résume à changer le code d'opérateur passé à `getFactory(code)` (ou la configuration active). Aucun module métier n'est modifié.
* **Séparation DDD / Hexagonale** : `operator/domain/` ne contient que les interfaces pures ; les implémentations concrètes et adaptateurs externes vivent dans `operator/infrastructure/{orange,mtn}/`.

---

### 8. Fragment d'implémentation (Java)

```java
// ====== operator/domain/ ======
public interface AccountValidator {
    boolean validate(String accountNumber);
}

public interface RateCalculator {
    double calculateFee(double amount);
}

public interface NotificationModule {
    void notify(String destination, String message);
}

public interface ExternalSystemAdapter {
    String executeTransfer(String targetAccount, double amount);
}

// Abstract Factory
public interface OperatorFactory {
    String getOperatorCode();
    AccountValidator createAccountValidator();
    RateCalculator createRateCalculator();
    NotificationModule createNotificationModule();
    ExternalSystemAdapter createExternalSystemAdapter();
}

// Registre global (bascule dynamique A -> B)
public class OperatorFactoryRegistry {
    private static final OperatorFactoryRegistry INSTANCE = new OperatorFactoryRegistry();
    private final Map<String, OperatorFactory> factories = new ConcurrentHashMap<>();

    private OperatorFactoryRegistry() {}

    public static OperatorFactoryRegistry getInstance() {
        return INSTANCE;
    }

    public void register(OperatorFactory factory) {
        factories.put(factory.getOperatorCode().toUpperCase(), factory);
    }

    public OperatorFactory getFactory(String operatorCode) {
        OperatorFactory factory = factories.get(operatorCode.toUpperCase());
        if (factory == null) {
            throw new IllegalArgumentException("Opérateur inconnu : " + operatorCode);
        }
        return factory;
    }
}

// ====== operator/infrastructure/orange/ ======
public class OrangeFactory implements OperatorFactory {
    @Override public String getOperatorCode() { return "ORANGE"; }
    @Override public AccountValidator createAccountValidator() { return num -> num != null && num.startsWith("69"); }
    @Override public RateCalculator createRateCalculator() { return amount -> amount * 0.02; } // 2%
    @Override public NotificationModule createNotificationModule() { return (dest, msg) -> System.out.println("[ORANGE] -> " + dest + " : " + msg); }
    @Override public ExternalSystemAdapter createExternalSystemAdapter() { return (target, amount) -> "ORANGE_TX_" + target; }
}

// ====== operator/infrastructure/mtn/ ======
public class MtnFactory implements OperatorFactory {
    @Override public String getOperatorCode() { return "MTN"; }
    @Override public AccountValidator createAccountValidator() { return num -> num != null && num.startsWith("67"); }
    @Override public RateCalculator createRateCalculator() { return amount -> amount * 0.015; } // 1.5%
    @Override public NotificationModule createNotificationModule() { return (dest, msg) -> System.out.println("[MTN] -> " + dest + " : " + msg); }
    @Override public ExternalSystemAdapter createExternalSystemAdapter() { return (target, amount) -> "MTN_TX_" + target; }
}

// ====== Démonstration de bascule A -> B (code client inchangé) ======
public class OperatorDemoService {
    public String processSample(String operatorCode, String account, double amount) {
        OperatorFactory factory = OperatorFactoryRegistry.getInstance().getFactory(operatorCode);
        if (!factory.createAccountValidator().validate(account)) {
            throw new IllegalArgumentException("Compte invalide pour " + operatorCode);
        }
        double fee = factory.createRateCalculator().calculateFee(amount);
        String ref = factory.createExternalSystemAdapter().executeTransfer(account, amount + fee);
        factory.createNotificationModule().notify(account, "Opération " + ref + " confirmée (frais: " + fee + ")");
        return ref;
    }
}

```

---

### 9. Matrice de traçabilité et des tests (Objectif 2)

| ID Test (Nom de la méthode) | Exigence couverte | Inputs (Entrées) | Expected (Résultat attendu) | Result (Statut) |
| --- | --- | --- | --- | --- |
| `should_register_and_retrieve_operator_factory` | Enregistrement / Lookup | `register(new OrangeFactory())`, `getFactory("ORANGE")` | Retourne une instance de `OrangeFactory` avec `getOperatorCode() == "ORANGE"` | `PASS/FAIL` |
| `should_ensure_family_coherence_for_orange` | Cohérence de la famille A | `factory = getFactory("ORANGE")` | `validator.validate("699001122") == true`, `validate("677001122") == false`, `calculateFee(1000) == 20.0`, `executeTransfer` préfixé `ORANGE_TX_` | `PASS/FAIL` |
| `should_ensure_family_coherence_for_mtn` | Cohérence de la famille B | `factory = getFactory("MTN")` | `validator.validate("677001122") == true`, `validate("699001122") == false`, `calculateFee(1000) == 15.0`, `executeTransfer` préfixé `MTN_TX_` | `PASS/FAIL` |
| `should_switch_dynamically_from_orange_to_mtn` | Bascule A → B sans modifier le code client | Même instance `OperatorDemoService` appelée avec `"ORANGE"` puis `"MTN"` | 1er appel retourne `ORANGE_TX_...` (frais 2%), 2e appel retourne `MTN_TX_...` (frais 1.5%) | `PASS/FAIL` |
| `should_reject_invalid_account_for_operator` | Respect des règles par famille | `processSample("ORANGE", "677001122", 1000)` | Lève `IllegalArgumentException` car le préfixe `67` appartient à MTN, pas à Orange | `PASS/FAIL` |
| `should_throw_exception_for_unknown_operator` | Gestion d'erreur registre | `getFactory("UNKNOWN")` | Lève `IllegalArgumentException("Opérateur inconnu : UNKNOWN")` | `PASS/FAIL` |