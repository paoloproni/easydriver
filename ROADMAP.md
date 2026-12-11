# EasyDriver Roadmap

EasyDriver is a small, reflection-free, annotation-free query layer over JDBC for PostgreSQL.
This roadmap keeps that identity: **not an ORM**, explicit SQL shapes, generated table
structures, zero runtime magic. The goal is to turn the 0.6.0-Beta codebase into a library
that a team can adopt today with confidence.

Sizes are rough effort estimates: **S** ≈ 1–3 days, **M** ≈ 1–2 weeks, **L** ≈ 3+ weeks.

---

## Phase 0 — Licensing and housekeeping (blocker)

| Item | Size | Notes |
|---|---|---|
| ~~Align license headers with `LICENSE`~~ (done) | S | The project is now licensed under Apache 2.0. Every source file carries the Apache 2.0 notice and `SPDX-License-Identifier: Apache-2.0`. `SpringUtilities` (Sun tutorial example) and `DriverShim` keep their original origin notes. |
| `NOTICE` / `CONTRIBUTING.md` / `CODE_OF_CONDUCT.md` | S | Add a contribution policy (DCO sign-off or CLA) so future relicensing stays possible. |
| Remove IDE artifacts | S | e.g. `join/join Model.ucls`, the empty `MANIFEST.MF` under `src/main/java`. |
| Semantic versioning and `CHANGELOG.md` | S | First stable target: `1.0.0`. |

## Phase 1 — Modern build and quality baseline

| Item | Size | Notes |
|---|---|---|
| Java 17 baseline (Java 21 tested) | S | The POM targets Java 1.6 with 2010-era plugins that no longer resolve. The core compiles cleanly with `--release 17`. |
| Multi-module Maven build | M | `easydriver-core`, `easydriver-generator`, optional integrations. Today `src/generator` is not part of the build at all. |
| Fix generator compilation | S | `DriverShim` does not implement `Driver.getParentLogger()` (required since JDBC 4.1). |
| Test suite with JUnit 5 + Testcontainers (PostgreSQL) | L | There are no tests. Cover SQL string generation (unit) and execution against real PostgreSQL 14–17 (integration). |
| CI with GitHub Actions | S | Build, tests, coverage (JaCoCo), matrix on JDK 17/21 and PostgreSQL versions. |
| Static analysis | S | Error Prone or SpotBugs, plus Checkstyle/Spotless formatting. |
| Publish to Maven Central | S | Signed artifacts, sources and javadoc jars. Consider a groupId the author controls (e.g. `io.github.paoloproni`). |
| JPMS `module-info.java` | S | Export only the public API packages; keep `impl` internal. |

## Phase 2 — Core API improvements

### Resource management and safety
- **`AutoCloseable` queries** (S): `Query` already has `close()`; implementing `AutoCloseable` enables try-with-resources.
- **Clearer statefulness contract** (M): queries hold a `PreparedStatement` and are guarded by `synchronized`. Document them as not shareable across threads, or split into an immutable *query definition* and a per-execution *bound statement*. The latter is the cleaner design and works well with virtual threads.
- **Unchecked exception option** (S): wrap `SQLException` into a runtime `DataLayerException` subtype for lambda-friendly APIs.
- **SQL logging level** (S): `SelectQuery` logs every generated query at `INFO`; move it to `FINE`/`DEBUG` and support SLF4J through `System.Logger`.

### Missing SQL features
| Feature | Size |
|---|---|
| Comparison operators `<`, `>`, `<=`, `>=` in `Where.WhereBuilder` | S |
| `IS NULL` / `IS NOT NULL`, `EXISTS`, `NOT IN` | S |
| `LIMIT` / `OFFSET`, keyset pagination helper | S |
| `SUM`, `COUNT(DISTINCT …)`, `COALESCE` | S |
| `INSERT … RETURNING` (generated keys) | M |
| `INSERT … ON CONFLICT DO UPDATE` (upsert) | M |
| Batch insert/update (`addBatch` / `executeBatch`) | M |
| Subqueries in `WHERE` and `FROM` | M |
| Generic CTEs (`WITH`), generalizing `RecursiveQuery` (see its TODO) | M |
| `SELECT … FOR UPDATE [SKIP LOCKED]` | S |
| Window functions (`ROW_NUMBER() OVER …`) | M |

### Type support
Currently: int, double, BigDecimal, boolean, char/varchar, bytea, UUID, `java.util.Date` for date/timestamp.

| Type | Size |
|---|---|
| `bigint`/`Long`, `smallint`/`Short`, `real`/`Float` | S |
| `java.time`: `LocalDate`, `LocalDateTime`, `OffsetDateTime`, `Instant` (replacing `java.util.Date` APIs, old ones deprecated) | M |
| `jsonb` / `json` (as `String`, with a pluggable mapper for Jackson/Gson) | M |
| PostgreSQL arrays (`int[]`, `text[]`, `uuid[]`) and `= ANY(?)` | M |
| PostgreSQL enums, `interval`, `inet` | M |
| Resolve the generator TODO on `Types.OTHER` (not always UUID) | S |

### Results API
- `Optional<T>` single result (S)
- `Stream<T>` results with `fetchSize` for large result sets (M)
- Java `record` support in generated object factories (S)

## Phase 3 — Code generator

The generator is today a Swing desktop application. Code generation is the key to the
library's "no reflection, no annotations" promise, so it deserves first-class tooling.

| Item | Size | Notes |
|---|---|---|
| Headless CLI | M | Reads the schema through JDBC metadata, writes sources. |
| Maven plugin (`easydriver-maven-plugin`) | M | Generates sources in `generate-sources`, ideally against a Testcontainers database migrated by Flyway/Liquibase. |
| Gradle plugin | M | Same as above. |
| Template-based output | M | Configurable naming, packages, records vs classes, nullability annotations. |
| Foreign keys → typed join helpers | M | Generate `ManyToOne`/`OneToOne` relations from `getImportedKeys`. |
| Keep Swing UI as optional module or retire it | S | Decision for the maintainer. |

## Phase 4 — Ecosystem integration (optional)

| Item | Size |
|---|---|
| `DataSource`-based entry points and transaction helper (`inTransaction(con -> …)`) | M |
| Spring Boot starter (auto-configuration, `@Transactional` compatibility) | M |
| Quarkus extension (Agroal datasource, native-image friendly: no reflection already helps) | L |
| Observability: Micrometer timers and OpenTelemetry spans per query | M |
| Dialect abstraction for other databases (see `LikeCIFactory` TODO) | L — only if there is real demand; PostgreSQL-first remains the focus |

## Phase 5 — Documentation and adoption

| Item | Size |
|---|---|
| Rewrite README: quick start, comparison with plain JDBC / jOOQ / MyBatis / JPA | S |
| Documentation site (MkDocs or Antora) with recipes per SQL feature | M |
| Example project (generator + Spring Boot or Quarkus) | M |
| Migration guide 0.6 → 1.0 | S |
| Benchmarks vs plain JDBC and jOOQ (JMH) to back the "no reflection" claim | M |

---

## Proposed milestones

| Release | Content |
|---|---|
| **0.7.0** | Phase 0 + Phase 1 (license, build, tests, CI, Maven Central) |
| **0.8.0** | Phase 2 safety + missing operators + `java.time` + bigint |
| **0.9.0** | Phase 3 generator (CLI + Maven plugin), upsert/returning/batch |
| **1.0.0** | API freeze, docs, examples, benchmarks |
| **1.x** | Phase 4 integrations, JSON/arrays, streaming, CTEs, window functions |
