# Changelog

## [0.14.0.x] - UNRELEASED

### Overview

#### Changes

- Security: vault secrets referenced through the Management API must be named `user-*`: callback `authCodeId`, `HttpData` source `secretName`, OAuth2 `clientSecretKey` and `privateKeyName`, and the consumer transfer destination `keyName`. Their values are sent to addresses the Management API user chooses ([sovity/edc-ee#2214](https://github.com/sovity/edc-ee/issues/2214))

#### Details

#### Compatibility

Should be compatible without any modification with a `0.14.0` version, except:

- Callbacks, assets and transfer requests that reference a vault secret not named `user-*` stop working. Store the secret under a `user-*` name via `/v3/secrets` and reference that name.
  - `POST /v3/transferprocesses` rejects a `dataDestination.keyName` or a callback `authCodeId` without the prefix with `400`.
  - Callbacks without the prefix, including callbacks of existing processes and static callbacks configured via `edc.callback.<id>.auth-code-id`, fail to dispatch.
  - `HttpData` sources with such a `secretName`, `oauth2:clientSecretKey` or `oauth2:privateKeyName` fail the transfer.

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
