# Objectif général

> Mise en place d'un Système de transactions bancaires multi-opérateurs

**Consignes générales pour chaque objectif :**
* Proposer une conception (diagramme UML minimal + justification)
* Expliquer pourquoi elle résout le problème
* Livrer une implémentation en Java
* Fournir des tests unitaires ou scénarios de test

---

# Objectif 1

### Texte d'origine
> Le système doit supporter plusieurs méthodes d'authentification (mot de passe, empreinte, reconnaissance faciale, OTP). Le code qui orchestre l'authentification ne doit pas connaître à la compilation la méthode choisie: la sélection se fait à l'exécution (selon la configuration d'un opérateur et les préférences du client). concevoir un mécanisme de création/instanciation flexible pour ces méthodes (facilité d'ajout d'une nouvelle méthode sans modifier le code client). Fournir exemple d'extension (ajouter une méthode « Réalité augmentée ») et tests montrant la substitution dynamique.

### Décomposition
* Supporter plusieurs méthodes d'authentification : `mot de passe`, `empreinte`, `reconnaissance faciale`, `OTP`.
* Le code qui orchestre l'authentification ne doit **pas connaître à la compilation** la méthode choisie (polymorphisme).
* Sélection **à l'exécution** selon la configuration d'un opérateur et les préférences du client.
* Concevoir un mécanisme de création/instanciation flexible (facilité d'ajout d'une nouvelle méthode **sans modifier le code client**).
* Fournir un exemple d'extension : ajouter une méthode **« Réalité augmentée »**.
* Écrire des tests montrant la **substitution dynamique**.

---

# Objectif 2

### Texte d'origine
> Chaque opérateur fournit un ensemble d'objets cohérents validateurs de compte, calculateurs de taux, modules de notification, et adaptateurs vers des systèmes externes. L'ensemble d'objets d'un opérateur doit rester cohérent entre eux (par ex. un calculateur de taux X fonctionne avec le de façon centralisée. proposer une façon de regrouper et d'instancier ces familles d'objets pour un opérateur, et montrer comment basculer d'un opérateur A vers un opérateur B avec minimum de modifications.

### Décomposition
* Fournir, pour chaque opérateur, un **ensemble d'objets cohérents** :
  * `validateurs de compte`
  * `calculateurs de taux`
  * `modules de notification`
  * `adaptateurs vers des systèmes externes`
* Garantir que les objets d'un même opérateur restent **cohérents entre eux** (de façon centralisée).
* Proposer une façon de **regrouper et d'instancier ces familles d'objets** pour un opérateur (ex. patron *Abstract Factory*).
* Montrer comment **basculer d'un opérateur A vers un opérateur B** avec un **minimum de modifications**.

---

# Objectif 3

### Texte d'origine
> Une transaction (p.ex. transfert inter-opérateurs) est composée de plusieurs étapes optionnelles et paramétrables (vérifications, conversion de devise, application de commissions multiples, journalisation, notifications). Pour un certain type de transactions, l'ordre et la présence des étapes peuvent varier. Il faut un moyen propre de construire ces transactions pas à pas, et de produire variantes (par exemple << transaction courte >> vs << transaction complète >>) sans dupliquer le code. concevoir une API fluide / explicite pour construire ces traitements transactionnels et montrer deux variantes de transactions construites avec ton API.

### Décomposition
* Gérer des **transactions** (ex. `transfert inter-opérateurs`) composées de plusieurs **étapes optionnelles et paramétrables** :
  * `vérifications`
  * `conversion de devise`
  * `application de commissions multiples`
  * `journalisation`
  * `notifications`
* Permettre de faire varier l'**ordre** et la **présence** des étapes selon le type de transaction.
* Construire ces transactions **pas à pas** de manière propre, en produisant des **variantes** (ex. `<< transaction courte >>` vs `<< transaction complète >>`) **sans dupliquer le code**.
* Concevoir une **API fluide / explicite** pour construire ces traitements transactionnels (ex. patron *Builder*).
* Montrer **deux variantes** de transactions construites avec cette API.

---

# Objectif 4

### Texte d'origine
> Certaines informations doivent être accessibles globalement instance de service de notifications (client du prestataire SMS), configuration d'authentification par défaut, et le gestionnaire d'événements système. Il faut garantir qu'il n'y ait qu'une seule instance de ces gestionnaires partagés pendant l'exécution et que l'accès soit thread-safe. concevoir une stratégie d'accès à ces ressources globales, montrant création, accès concurrent et nettoyage en fin d'exécution (test de concurrence minimal).

### Décomposition
* Rendre accessibles **globalement** certaines ressources partagées :
  * `instance de service de notifications` (client du prestataire SMS)
  * `configuration d'authentification par défaut`
  * `gestionnaire d'événements système`
* Garantir qu'il n'y ait qu'**une seule instance** de ces gestionnaires partagés pendant l'exécution (ex. patron *Singleton*).
* Garantir un accès **thread-safe** (sécurisé en environnement multi-thread).
* Concevoir une **stratégie d'accès** à ces ressources globales couvrant :
  * la `création`
  * l'`accès concurrent`
  * le `nettoyage en fin d'exécution`
* Fournir un **test de concurrence minimal** validant ce comportement.

---

# Objectif 5

### Texte d'origine
> Le prestataire SMS fournit une API REST différente selon le fournisseur (fournisseur A attend JSON X, fournisseur B SOAP, fournisseur C une URL particulière). Le reste de l'application veut appeler un service << envoyerNotificationSMS(dest, message) >> de façon uniforme. On doit pouvoir changer de prestataire sans modifier le code métier. proposer une couche d'abstraction qui homogénéise l'usage du service SMS et montrer comment ajouter un nouveau fournisseur sans toucher le reste du système.

### Décomposition
* Gérer plusieurs **fournisseurs SMS** ayant des API différentes :
  * `fournisseur A` (attend `JSON X`)
  * `fournisseur B` (`SOAP`)
  * `fournisseur C` (une `URL particulière`)
* Exposer un service uniforme au reste de l'application : **`envoyerNotificationSMS(dest, message)`**.
* Permettre de **changer de prestataire** sans modifier le **code métier**.
* Proposer une **couche d'abstraction** qui homogénéise l'usage du service SMS (ex. patron *Adapter*).
* Montrer comment **ajouter un nouveau fournisseur** sans toucher le reste du système.

# Objectif 6

### Texte d'origine
> Certains opérateurs partagent beaucoup de comportements communs (ex: gestion des comptes), tandis que d'autres diffèrent fortement pour un sous-ensemble d'opérations (ex: validation des transferts internationaux). L'architecture doit permettre de réutiliser un maximum de code commun modéliser la relation entre comportement commun et spécialisations d'opérateurs, et illustrer par 3 opérateurs différents (au moins un qui sur-définit une logique).

### Décomposition
* Identifier et factoriser les **comportements communs** partagés par les opérateurs (ex. `gestion des comptes`).
* Gérer les opérateurs qui **diffèrent fortement** sur un sous-ensemble d'opérations (ex. `validation des transferts internationaux`).
* Concevoir une architecture permettant de **réutiliser un maximum de code commun** (ex. héritage, classe abstraite, polymorphisme).
* **Modéliser la relation** entre le `comportement commun` et les `spécialisations d'opérateurs`.
* Illustrer la solution par **3 opérateurs différents** (dont **au moins un** qui **sur-définit** une logique).

# Objectif 7

### Texte d'origine
> Un administrateur peut envoyer une notification à un compte précis, à un groupe de comptes (par opérateur) ou à tous les clients du système (campagne globale). Les notifications peuvent être composées (texte + pièce jointe + priorité). L'interface et le moteur d'envoi doivent pouvoir traiter une collection d'éléments simples et composés de façon identique (ex. envoyer une notification à un <<< ensemble >> d'utilisateurs). proposer une structure de données pour représenter et parcourir ces cibles de notification (individuelles et groupées) et montrer l'algorithme d'envoi qui fonctionne quel que soit le niveau de composition.

### Décomposition
* Permettre à un administrateur d'envoyer une notification à différents niveaux de cibles :
  * un `compte précis`
  * un `groupe de comptes` (par opérateur)
  * `tous les clients du système` (campagne globale)
* Gérer des **notifications composées** : `texte` + `pièce jointe` + `priorité`.
* Concevoir l'interface et le moteur d'envoi pour qu'ils traitent de façon **identique** une collection d'**éléments simples et composés** (ex. envoyer une notification à un `<< ensemble >> d'utilisateurs`).
* Proposer une **structure de données** permettant de représenter et parcourir ces cibles (individuelles et groupées) (ex. patron *Composite*).
* Montrer l'**algorithme d'envoi** qui fonctionne quel que soit le niveau de composition.

# Objectif 8

### Texte d'origine
> On souhaite permettre d'ajouter des comportements optionnels à un compte sans modifier la classe de compte de base (exemples: journalisation détaillée, verrouillage temporaire, plafonnement temporaire des retraits). Ces comportements doivent pouvoir être activés ou empilés à l'exécution pour un compte donné. implémenter au moins deux comportements << décoratifs >> activables dynamiquement pour un compte et montrer leur empilement et retrait.

### Décomposition
* Permettre d'ajouter des **comportements optionnels** à un compte **sans modifier la classe de compte de base**.
* Exemples de comportements à prévoir :
  * `journalisation détaillée`
  * `verrouillage temporaire`
  * `plafonnement temporaire des retraits`
* Permettre d'**activer ou d'empiler** ces comportements **à l'exécution** pour un compte donné.
* Implémenter **au moins deux comportements « décoratifs »** activables dynamiquement (ex. patron *Decorator*).
* Montrer concrètement leur **empilement** et leur **retrait**.

---
# Objectif 9

### Texte d'origine
> Certains traitements suivent la même séquence générale (ex. validation d'ouverture de compte: vérifier documents, vérifier antécédents, finaliser + notifier), mais certaines étapes sont différentes selon l'opérateur. Il faut factoriser le squelette du processus tout en laissant des points d'extensions pour des détails spécifiques. modéliser au moins deux << squelettes >> de workflow avec variantes opérateur-spécifiques (montrer où le comportement diffère).

### Décomposition
* Identifier les traitements qui suivent une **même séquence générale** (ex. `validation d'ouverture de compte` : `vérifier documents`, `vérifier antécédents`, `finaliser + notifier`).
* Gérer les **étapes différentes selon l'opérateur** au sein de cette séquence.
* **Factoriser le squelette du processus** tout en laissant des **points d'extensions** pour les détails spécifiques (ex. patron *Template Method*).
* Modéliser **au moins deux « squelettes » de workflow** avec des **variantes opérateur-spécifiques**.
* Montrer clairement **où le comportement diffère** selon l'opérateur.

---
# Objectif 10

### Texte d'origine
> Il faut produire plusieurs types d'analyses/reportings sur les comptes et transactions : calculer le total des commissions perçues, vérifier fraudes potentielles, générer un rapport d'activité. Vous devez pouvoir ajouter de nouvelles opérations analytiques sans modifier les classes de comptes/transactions existantes, et pouvoir exécuter plusieurs analyses différentes en un seul parcours des données (pour performance). concevoir une façon d'ajouter des opérations analytiques externes et d'appliquer une ou plusieurs d'entre elles sur les objets existants (compte / transaction) sans modifier leur implémentation.

### Décomposition
* Produire plusieurs types d'**analyses/reportings** sur les `comptes` et `transactions` :
  * `calculer le total des commissions perçues`
  * `vérifier fraudes potentielles`
  * `générer un rapport d'activité`
* Permettre d'**ajouter de nouvelles opérations analytiques** **sans modifier les classes de comptes/transactions existantes**.
* Exécuter **plusieurs analyses différentes en un seul parcours des données** (pour la **performance**).
* Concevoir un mécanisme permettant de définir des **opérations analytiques externes** (ex. patron *Visitor*).
* Appliquer une ou plusieurs de ces opérations sur les objets existants (`compte` / `transaction`) **sans modifier leur implémentation**.

---

# Objectif 11

### Texte d'origine
> À la fin de chaque journée, le système doit effectuer la clôture des opérations pour chaque opérateur financier. Cette clôture comprend plusieurs étapes communes: suspendre temporairement la prise en compte des nouvelles opérations, récupérer les transactions de la période, contrôler leur cohérence, calculer les soldes et les commissions, produire un état de clôture et archiver les résultats. Toutefois, certaines règles de contrôle, certains calculs complémentaires et certaines actions finales varient selon l'opérateur. Par exemple, un opérateur peut exiger une vérification supplémentaire des transferts internationaux, un autre peut produire un relevé réglementaire spécifique, tandis qu'un troisième doit transmettre les résultats à un système externe. Il faut factoriser le déroulement général de cette clôture tout en permettant aux opérateurs de personnaliser certaines étapes. concevoir une solution adaptée et l'illustrer avec au moins trois opérateurs présentant des variantes.

### Décomposition
* Effectuer à la fin de chaque journée la **clôture des opérations** pour chaque opérateur financier.
* Inclure les **étapes communes** suivantes :
  * `suspendre temporairement la prise en compte des nouvelles opérations`
  * `récupérer les transactions de la période`
  * `contrôler leur cohérence`
  * `calculer les soldes et les commissions`
  * `produire un état de clôture`
  * `archiver les résultats`
* Permettre de varier selon l'opérateur :
  * certaines `règles de contrôle` (ex. `vérification supplémentaire des transferts internationaux`)
  * certains `calculs complémentaires`
  * certaines `actions finales` (ex. `produire un relevé réglementaire spécifique`, `transmettre les résultats à un système externe`)
* **Factoriser le déroulement général** de cette clôture tout en permettant aux opérateurs de **personnaliser certaines étapes** (ex. patron *Template Method*).
* Concevoir une solution adaptée et l'illustrer avec **au moins trois opérateurs** présentant des **variantes**.

---

# Objectif 12

### Texte d'origine
> Le système doit périodiquement soumettre ses données à plusieurs opérations de contrôle et d'analyse: contrôle anti-blanchiment, détection de transactions suspectes, calcul des frais dus par opérateur, vérification de conformité des comptes et production de rapports destinés aux auditeurs. Ces opérations concernent plusieurs types d'objets du domaine, notamment les clients, les comptes, les transactions et les opérateurs. Les équipes métier souhaitent pouvoir ajouter de nouveaux contrôles ou rapports sans modifier les classes qui représentent ces objets. En outre, un même parcours des données doit permettre d'exécuter successivement plusieurs contrôles. proposer une solution permettant de définir séparément les opérations d'analyse et les objets examinés, puis l'illustrer avec au moins trois opérations distinctes appliquées aux différents types d'objets.

### Décomposition
* Soumettre périodiquement les données du système à plusieurs **opérations de contrôle et d'analyse** :
  * `contrôle anti-blanchiment`
  * `détection de transactions suspectes`
  * `calcul des frais dus par opérateur`
  * `vérification de conformité des comptes`
  * `production de rapports destinés aux auditeurs`
* Appliquer ces opérations à plusieurs **types d'objets du domaine** :
  * `clients`
  * `comptes`
  * `transactions`
  * `opérateurs`
* Permettre d'**ajouter de nouveaux contrôles ou rapports** **sans modifier les classes** qui représentent ces objets.
* Permettre d'**exécuter successivement plusieurs contrôles** lors d'un **même parcours des données**.
* Définir **séparément** les `opérations d'analyse` et les `objets examinés` (ex. patron *Visitor*).
* Illustrer la solution avec **au moins trois opérations distinctes** appliquées aux différents types d'objets.

---
# Analyse préalable et modélisation

### Texte d'origine
> Avant de concevoir les solutions aux différents problèmes, vous devez analyser le système et identifier ses acteurs ainsi que leurs interactions avec celui-ci.
> Établir un tableau à deux colonnes présentant les acteurs du système et les cas d'utilisation associés à chacun d'eux. Les acteurs doivent être identifiés à partir du contexte et des fonctionnalités attendues.
>
> | Acteurs du système | Cas d'utilisation associés |
> | :--- | :--- |
>
> À partir de ce tableau, réaliser le diagramme de cas d'utilisation global du système. Le diagramme doit représenter les acteurs, les cas d'utilisation et les relations pertinentes entre eux.
> Décrire les principaux cas d'utilisation à l'aide de diagrammes de séquence UML. Ces diagrammes doivent montrer les échanges entre les acteurs, le système et les modules concernés, ainsi que l'ordre des interactions nécessaires à la réalisation de chaque scénario.

### Décomposition
* Identifier les **acteurs du système** et leurs interactions à partir du contexte et des fonctionnalités attendues.
* Établir un **tableau à deux colonnes** : `Acteurs du système` | `Cas d'utilisation associés`.
* Réaliser le **diagramme de cas d'utilisation global** du système (acteurs, cas d'utilisation, relations pertinentes).
* Décrire les principaux cas d'utilisation à l'aide de **diagrammes de séquence UML** (échanges entre acteurs, système et modules concernés, ordre des interactions).

---

# Livrables demandés (pour chaque groupe de 5 Étudiants)

1. **Diagramme de classes UML** global et détaillé représentant l'ensemble du système : classes principales, interfaces, relations, multiplicités et dépendances entre les modules.
2. **Tableau à deux colonnes** recensant les acteurs du système et les cas d'utilisation associés à chacun d'eux.
3. **Diagramme de cas d'utilisation global** du système, construit à partir du tableau des acteurs et de leurs cas d'utilisation.
4. **Diagrammes de séquence UML** décrivant les principaux cas d'utilisation et les interactions entre les acteurs et les différents modules.
5. **Au moins cinq diagrammes de séquence** illustrant des scénarios transversaux complets faisant intervenir plusieurs modules (ex. un transfert inter-opérateurs et une clôture journalière).
6. **Pour chaque problème (1 à 12)** :
   * Description brève de la solution retenue + justification architecturale (pourquoi c'est adapté).
   * Un fragment d'implémentation (code réel ou pseudo-code) montrant l'essentiel.
   * Tests ou scénarios de démonstration (unitaires/minitests).
7. **Rapport (max 10 pages)** expliquant les compromis, difficultés rencontrées et possibilités d'évolution.
8. **Cahier de charges**, un **document de conception** et le **code source de l'application sur GitHub**.
9. **Une interface graphique** (`React js`, `Angular` ou `Flutter`) est fortement recommandée.

---

**Jour de la présentation finale :** `09 Janvier 2026`