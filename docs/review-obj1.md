### 1. Les patterns mis en place dans cette implémentation

Au-delà des 4 patrons de base prévus dans la conception initiale (**Strategy**, **Registry/Factory**, **Singleton**, **SRP/ISP**), l'implémentation réelle (ton diagramme PlantUML) introduit **5 patterns architecturaux et techniques supplémentaires** liés à DDD et Spring Boot :

1. **Hexagonal Architecture (Ports & Adapters)** :
* Les **Ports** sont les interfaces pures du domaine (`UserRepository`, `UserAuthPreference`, `AuthMethod`).
* Les **Adapters** sont dans `infrastructure/` (`JpaUserRepository`, `JpaUserAuthPreference`, `PasswordAuth`, `LoginAction`).
* *Objectif :* Isoler totalement le domaine métier et l'application du framework (Spring / JPA).


2. **Repository Pattern + Data Mapper implicite** :
* `UserRepository` manipule l'entité métier `User`, tandis que `UserEntityJpaRepository` manipule la table `UserEntity`.
* `JpaUserRepository` fait le pont (*mapping*) via `User.restore(id, role)` pour éviter de polluer `User` avec des annotations `@Entity`.


3. **Rich Domain Model (vs Transaction Script)** :
* Dans la conception de base, `AuthHandler` orchestrait tout directement (appelait `AuthMethodRegister` et `AuthMethod`).
* Ici, la responsabilité est déléguée à l'entité **`User.authenticate(methodCode, credentials)`**. `LoginHandler` se contente de charger `User`, lire la préférence et lui déléguer l'action.


4. **Single Action Controller (Vertical Slice)** :
* `LoginAction` remplace un `AuthController` générique : **1 controller = 1 cas d'utilisation (`handle`)**.
* Couplé au **Meta-Annotation Pattern** (`@UserAuthController`) pour factoriser `@RestController`, `@RequestMapping` et `@Tag`.


5. **Inversion of Control / Composition Root (`AuthMethodConfig`)** :
* Le câblage de `LoginHandler` et de `AuthMethodRegister` est sorti du code métier et centralisé dans la couche `config/` via des `@Bean`.



---

### 2. Tableau comparatif : Conception de base (Objectif 1) vs Implémentation réelle

| Aspect | Conception de base (Objectif 1) | Implémentation actuelle (Ton code) |
| --- | --- | --- |
| **Qui appelle `AuthMethodRegister` ?** | `AuthHandler` directement (modèle procédural / *Transaction Script*). | L'entité **`User`** (`user.authenticate(...)`) (*Rich Domain Model*). |
| **Signature de `AuthMethod`** | `prepare(clientId)` + `authenticate(credentials)`. | Simplifiée en **`authenticate(userId, credentials)`** (plus stateless et plus simple à tester). |
| **Emplacement des implémentations (`PasswordAuth`, etc.)** | Mélangées dans le même espace conceptuel que l'interface. | Strictement dans **`infrastructure.auth/`** car elles dépendent de la DB (`AuthCredentialEntityJpaRepository`) et de Spring (`PasswordHashingService`). |
| **Politique Opérateur** | `OperatorAuthPolicyProvider` + `ClientAuthPreferenceProvider` (2 interfaces). | Simplifié pour l'instant à **`UserAuthPreference`** (la politique opérateur sera branchée ensuite). |
| **Gestion du Singleton** | `if (instance == null)` classique (non *thread-safe*). | **Bill Pugh Singleton** (`Holder` statique, *lazy* et *thread-safe*). |
| **Découplage Persistance** | Non modélisé (on ne sait pas où vit `password_hash`). | **Séparation stricte** : `UserEntity` (identité) vs `AuthCredentialEntity` (secrets polymorphiques par `methodCode`). |
| **Couplage Framework** | `AuthHandler` dépend directement de `AuthMethodRegister`. | `domain/` et `application/` sont **100 % Java pur** ; tout Spring/JPA est confiné dans `infrastructure/` et `config/`. |

### En résumé

La **conception de base** répondait surtout au *besoin fonctionnel* (sélection dynamique par Strategy + Factory + Singleton). Ton **implémentation réelle** y ajoute la *rigueur industrielle* (Hexagonal/DDD, séparation des entités métier et JPA, isolation des secrets et *Rich Domain Model*), ce qui est exactement le genre d'évolution architecturale à mettre en avant dans ton **rapport final (compromis & évolutions)**.