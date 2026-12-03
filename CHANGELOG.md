# Changelog

## [0.14.0.x] - UNRELEASED

### Overview

#### Changes

- Security: a destination secret received with a transfer request is stored under a key chosen by the provider instead of the `keyName` sent by the consumer, backported from Eclipse EDC ([sovity/edc-ee#2214](https://github.com/sovity/edc-ee/issues/2214))
- Security: the provider drops a destination `keyName` sent without a secret, so data plane sinks no longer look up a vault entry named by the consumer ([sovity/edc-ee#2214](https://github.com/sovity/edc-ee/issues/2214))
- Security: HTTP sinks no longer resolve `secretName` from the vault, a transfer destination with `authKey` has to carry a literal `authCode` ([sovity/edc-ee#2214](https://github.com/sovity/edc-ee/issues/2214))

#### Details

#### Compatibility

Should be compatible without any modification with a `0.14.0` version, except:

- A destination `keyName` sent without a secret is dropped by the provider. Sinks that resolve `keyName`, such as Azure Storage or AWS S3, then fail instead of using a provider vault entry.
- An `HttpData` destination with `authKey` must carry its `authCode` directly, `secretName` is rejected on destinations.
- On the provider, a destination secret is stored under `transfer-process-<id>-destination-secret` instead of the `keyName` sent by the consumer. Provider transfers still in `INITIAL` while the connector is upgraded lose their destination secret.

#### Resolution plan

---

## [0.14.0.8] - 2026-11-16

### Overview

Security fixes for the validation of credentials, presentations and JSON-LD documents, backported from Eclipse EDC `0.18.2`.

#### Changes

- Security: stricter validation of credentials, presentations and JSON-LD documents ([#123](https://github.com/sovity/core-edc/issues/123))
- Remove the empty `@Path("/")` from the version API endpoint, so Jersey no longer warns about an empty path annotation at startup ([#117](https://github.com/sovity/core-edc/issues/117))
- The build resolves dependencies without `mavenLocal()` unless `-PuseMavenLocal` is set, so that the artifacts of a build including local core-edc do not differ between machines for dependency verification ([#116](https://github.com/sovity/core-edc/issues/116))

#### Compatibility

Credentials, presentations and JSON-LD documents that fail the stricter validation are now rejected, see [#123](https://github.com/sovity/core-edc/issues/123).

---

## [0.14.0.7] - 2026-09-17

### Overview

Reduce database load caused by the policy monitor.

#### Changes

- Policy monitor evaluates each `STARTED` entry at most once per `edc.policy.monitor.period` instead of on every state machine iteration ([#118](https://github.com/sovity/core-edc/issues/118))

#### Compatibility

New optional setting `edc.policy.monitor.period`  (ISO-8601 duration, default `PT1H`). A policy violation on a running transfer is now detected within the configured period instead of within about one second.

---

## [0.14.0.6] - 2026-08-28

### Overview

Improve observability of HTTP data plane transfers.

#### Changes

- Log Non-2xx responses from HTTP data source to data plane ([#100](https://github.com/sovity/core-edc/issues/100))

#### Compatibility

Should be compatible without any modification with a `0.14.0` version.

---

## [0.14.0.5] - 2026-08-10

### Overview

Remove endpoint for reading Vault secrets.

#### Changes

- Remove GET secrets endpoint from the Secrets API ([#98](https://github.com/sovity/core-edc/issues/98))

#### Compatibility

Should be compatible without any modification with a `0.14.0` version.

---

## [0.14.0.4] - 2026-05-08

### Overview

Performance improvements in the data flow state machine.

#### Changes

- Remove unnecessary data flow updates in the state machine ([#97](https://github.com/sovity/core-edc/issues/97))

#### Compatibility

Should be compatible without any modification with a `0.14.0` version.

---

## [0.14.0.3] - 2026-02-04

### Overview

Fix further compatibility issues with Jupiter EDCs.

#### Changes

- Support legacy fields in PresentationResponseMessage JSON-LD ([#104](https://github.com/sovity/core-edc/issues/104))

#### Compatibility

Should be compatible without any modification with a `0.14.0` version.

---

## [0.14.0.2] - 2026-01-29

### Overview

Fix compatibility issues with Jupiter EDCs.

#### Changes

- Omit JSON-LD compaction for remote messages ([#68](https://github.com/sovity/core-edc/issues/68))
- Conditionally add Bearer prefix to authorization header in DSP requests ([#66](https://github.com/sovity/core-edc/issues/66))

#### Compatibility

Should be compatible without any modification with a `0.14.0` version.

---

## [0.14.0.1] - 2025-09-29

### Overview

Initial migration of changes from `0.11.1.3` into `0.14.0`.

#### Changes

- Port the previous changes
    - Replacement of java.util.UUID with UUIDv7 ([#92](https://github.com/sovity/core-edc/issues/92))
    - Catalog performance ([#93](https://github.com/sovity/core-edc/issues/93))
    - Add caching for data plane OAuth requests (`8df1baceb`) ([#94](https://github.com/sovity/core-edc/issues/94))
    - Add nullability correctness ([#95](https://github.com/sovity/core-edc/issues/95))

- Changes that were not ported
  - Force `/` in IdentityTrustTransformExtension
    - The mistake is not present anymore

#### Details

#### Compatibility

Should be compatible without any modification with a `0.14.0` version.

#### Resolution plan

---

## [0.11.1.3] - 2025-08-12

### Overview

Code safety improvements.

#### Changes

- Correctly mark nullable elements

#### Details

- Any element that is comment as `or null` now has the appropriate `@Nullable` annotation.

#### Compatibility

- May add compiler warnings (Java) or errors (Kotlin), for the developer's sake.

---

## [0.11.1.2] - UNRELEASED

### Overview

Add OAuth tokens caching.

#### Changes

- Add caching for data plane OAuth requests

#### Details

- Add `TokenCache`ing in `Oauth2HttpRequestParamsDecorator`.
    - The minimum time to live for the token (how long before it expires it should be renewed) can be configured with `sovity.edc.dataplane.oauth2.cache.minimum.time.to.live`.

#### Compatibility

No breaking expected.

#### Resolution plan

None.

---

## [0.11.1.1] - 2025-04-25

### Overview

Initial migration of changes from `0.7.2.2` into `0.11.1`.

#### Changes

- Port the previous changes
    - Force `/` in IdentityTrustTransformExtension
    - Replacement of java.util.UUID with UUIDv7
    - Catalog performance (commit `f7e46c618b276664b579cc884d5c94dc87a9f6b0`)

#### Compatibility

Compatible with core EDC `0.11.1`.

---
