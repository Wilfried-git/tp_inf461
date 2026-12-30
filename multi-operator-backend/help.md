# Documentation technique - Commandes rapides

Les fichiers générés sont placés dans `docs/`.

## Diagrammes PlantUML

```bash
./mvnw compile -Puml
```

Génère un diagramme pour chacun des modules présents (`user` et `operator`) :

- `docs/user-architecture.puml`
- `docs/operator-architecture.puml`

Le profil retire aussi les noms de paramètres synthétiques du générateur.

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
./mvnw compile -Puml && mkdir -p docs && curl -sf http://localhost:8080/v3/api-docs.yaml -o docs/openapi.yaml
```