# donations-api

A small REST API in Clojure for recording donations and reporting totals. Built as a learning project.

## Run the tests

```
clojure -X:test
```

## How changes ship

1. Open a pull request. Tests run automatically.
2. Comment `/land` to add it to the merge queue.
3. Once it lands on `main`, the deploy workflow tests it, deploys to staging, then waits for approval before production.
4. Comment `/deploy` on any pull request to redeploy `main`.

## Roadmap

- [x] Project setup, first tests, CI
- [ ] Jetty server with `GET /health`
- [ ] Reitit routes and JSON: `GET` and `POST /donations`
- [ ] PostgreSQL with next.jdbc
- [ ] `GET /summary` with totals by status
- [ ] Deploy to Azure

Shipped through the pipeline.
