# Documentation technique - Commandes rapides

Les fichiers générés sont placés dans `docs/`.

## Lancer le backend

```bash
./mvnw spring-boot:run
```

## Diagrammes PlantUML

```bash
./scripts/generate-diagrams.sh
```

Le script détecte les packages directs sous `src/main/java/com/bank/multi_operator_backend/` et génère `docs/<module>-architecture.puml` pour chacun.

Pour générer un seul module :

```bash
./mvnw compile -Puml -Duml.module=operator
```

Le profil retire les noms de paramètres synthétiques du générateur.

## OpenAPI / Swagger

L'application doit être démarrée sur le port `8080`.

```bash
mkdir -p docs && curl -sf http://localhost:8080/v3/api-docs.yaml -o docs/openapi.yaml
```

Pour récupérer le format JSON :

```bash
mkdir -p docs && curl -sf http://localhost:8080/v3/api-docs -o docs/openapi.json
```

## Générer les diagrammes et OpenAPI

Avec le serveur déjà démarré :

```bash
./scripts/generate-diagrams.sh && mkdir -p docs && curl -sf http://localhost:8080/v3/api-docs.yaml -o docs/openapi.yaml
```