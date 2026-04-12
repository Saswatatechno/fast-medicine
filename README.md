# WebApp — Java + SQL + Python demo

Small starter web application that demonstrates a Java-based HTTP API, a PostgreSQL schema, and a tiny Python utility for seeding data.

Features
- Java backend (Spark Java) with simple REST endpoints
- PostgreSQL schema and Docker Compose for local development
- Python 'seed.py' script to populate sample data
- CI workflow (GitHub Actions) to build the Java backend

Getting started (Docker Compose)

1. Build and start services with Docker Compose:

```bash
docker-compose up --build
```

2. Open the demo UI at: http://localhost:4567/

3. Seed sample data (optional):

```bash
python -m venv .venv
source .venv/Scripts/activate   # Windows: .venv\\Scripts\\activate
pip install -r python/requirements.txt
python python/seed.py
```

Build locally with Maven

```bash
cd backend
mvn package
java -jar target/*-shaded.jar
```

Files created
- **Readme:** [webapp-java-python-sql/README.md](webapp-java-python-sql/README.md)
- **Backend:** [webapp-java-python-sql/backend](webapp-java-python-sql/backend)
- **Python utils:** [webapp-java-python-sql/python/seed.py](webapp-java-python-sql/python/seed.py)
- **DB schema:** [webapp-java-python-sql/db/schema.sql](webapp-java-python-sql/db/schema.sql)
- **CI:** [webapp-java-python-sql/.github/workflows/ci.yml](webapp-java-python-sql/.github/workflows/ci.yml)

License

This project is provided under the MIT license — see [webapp-java-python-sql/LICENSE](webapp-java-python-sql/LICENSE).
Aesha Roy
