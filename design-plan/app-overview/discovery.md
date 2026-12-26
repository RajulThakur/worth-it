# Worth It App — Overview Requirements Discovery

Status: Draft (high-level feature map; individual features to be discovered one by one)

## Actual need and context

- **Actors and situation:** Primary user is the requester (personal offline Android app for self first; possibly shared later if it proves useful to others), encountering potential purchases and wanting to pause and evaluate whether an item is worth buying before spending money.
- **Trigger or recent real incident:** Not yet shared (pending confirmation).
- **Desired user outcome:** Stop buying unnecessary things by making a clearer "skip or buy" decision grounded in expected lifespan and usage frequency, and track outcomes over time.
- **Current behavior, workarounds, and cost:** Not yet shared (e.g., mental math, notes/spreadsheets, ignoring impulse urges, or buying and regretting).
- **Proposed solution, distinguished from the problem:** The user proposed six app areas/features:
  1. **Calculator** — takes lifespan and frequency (and likely cost/price; other inputs unconfirmed) to give a skip-or-buy output and explain how/why.
  2. **Comparison** — compares different products.
  3. **Saved / Decision Log section** — logs items as bought, skipped, or "think twice" (including skipped after think-twice), calculates savings, and shows a graph of how it has held up.
  4. **Savings section** — listed separately as "saving sections" (unclear whether distinct from Saved/Log or the same area/sub-view).
  5. **Benchmarks** — reference presets by category and subcategory (example given: Clothing → T-shirt, Jeans; weekly frequency; 24 months lifespan).
  6. **Settings** — manages app-level preferences and other supporting items (exact scope unconfirmed).
- **Constraints and non-goals:**
  - User explicitly requested scoping at the **feature-list level first**, then planning each feature in detail one by one.
  - Existing repository is a baseline Android (Kotlin / Jetpack Compose / Navigation 3) scaffold with no domain features implemented yet ([ARCHITECTURE.md](../../docs/ARCHITECTURE.md), [APP_SCAFFOLD.md](../../docs/features/APP_SCAFFOLD.md)).
  - Offline/local-only personal Android app initially; no accounts, cloud sync, or multi-user scope for now.
  - Currency/region and backup/export preferences are not yet confirmed.

## Evidence and unknowns

| ID | Statement | Kind | Evidence/source | Limitations |
|---|---|---|---|---|
| E-1 | Worth It is currently an empty Android Compose + Navigation 3 scaffold (`com.example.worthit`) with `DataRepository` emitting placeholder data. | Observed project evidence | [ARCHITECTURE.md](../../docs/ARCHITECTURE.md), [APP_SCAFFOLD.md](../../docs/features/APP_SCAFFOLD.md) | No domain logic, persistence, or real usage data exist yet. |
| E-2 | Core goal is to stop buying unnecessary things via a "skip or buy" decision flow using lifespan and frequency. | User-stated | User prompt (2026-12-26) | Requester preference only; no real incident or end-user observations yet. |
| E-3 | Proposed feature areas are Calculator, Comparison, Saved/Log, Savings section, Benchmarks, and Settings. | User-stated | User prompt (2026-12-26) | Exact boundaries (especially Saved vs Savings, and "how it's held up") are ambiguous. |
| E-4 | "Calculator ... tell me how" was cut off / underspecified; likely means explaining the verdict or calculating a metric such as cost-per-use. | Hypothesis | Ambiguity in user prompt | Must confirm before designing Calculator. |
| E-5 | "Graph of how it's held up" means **both** (a) savings trend over time and (b) whether bought items lasted their expected lifespan. | User-stated (confirmed) | User reply (2026-12-26) | Exact metrics, check-in cadence, and UI layout deferred to Saved/Savings discovery. |
| E-6 | Overly optimistic usage/lifespan estimates in a calculator can justify unnecessary purchases instead of preventing them. | Hypothesis (informed by unverified research lead B-2) | See Behavioral research | Needs validation on real purchases for this app. |

## Real-world scenarios (high-level hypotheses)

Detailed per-feature scenarios will be written as each feature is discovered. These cross-feature episodes capture the main end-to-end flow:

| ID | Actor/context/trigger | Actions and complication | Expected behavior and recovery | Evidence and priority rationale |
|---|---|---|---|---|
| S-1 | Buyer sees an item (in-store or online) and feels tempted to buy now. | Opens Calculator, picks a benchmark preset (e.g., Clothing → T-shirt) or enters custom price/lifespan/frequency; gets distracted or closes app midway. | Quick path from entry to verdict + explanation without overwhelming inputs; resuming/saving draft state to be decided in Calculator discovery. | Hypothetical; high frequency and core to the app's stated goal. |
| S-2 | Buyer is torn between two or more similar items (e.g., cheaper vs longer-lasting T-shirt). | Opens Comparison (possibly from Calculator) to compare options side by side. | Clear difference in durability/usage value and skip/buy outcome without re-entering identical inputs if coming from Calculator. | Hypothetical; high value if users compare alternatives before deciding. |
| S-3 | Buyer finishes evaluating an item and chooses "Think twice" (pause) instead of immediate Buy or Skip. | Logs item in Saved/Log; returns days later with changed intent (or forgets about it). | Clear distinction between pending "think twice" items and final Bought/Skipped decisions; easy way to resolve later without losing history. | Hypothetical; directly affects trust in logs and savings totals. |
| S-4 | Buyer logs a Skipped item they were never actually going to buy, or skips an item but spends the money elsewhere. | Checks Savings total / graph expecting real money saved. | Clear labeling so "avoided spend" is not mistaken for verified bank balance savings; confirm whether user wants both or a simpler metric. | Hypothetical; affects truthfulness and potential backfire (spending saved total). |
| S-5 | Buyer wants to evaluate a product category not in Benchmarks, or disagrees with a default (e.g., wears T-shirts less often than weekly or they last 12 months, not 24). | Looks for matching subcategory, finds none or wrong preset. | Can override defaults for one calculation or adjust/add personal benchmarks (scope TBD in Benchmarks & Settings discovery). | Hypothetical; prevents inaccurate defaults from skewing every verdict. |

## Necessity and alternatives (app-level)

| Need/scenario | Existing behavior or doing nothing | Simple default | Richer alternative | Recommendation and trade-offs |
|---|---|---|---|---|
| Feature set size (6 areas) | No app; mental math or notes app | 4–5 focused areas: Calculator (+ optional Compare), Saved/Log (including Savings summary/graph), Benchmarks, Settings | 6 separate top-level sections with standalone Savings hub, goals, and analytics | **Confirm first** whether Saved/Log and Savings are distinct user workflows or one combined area. Provisional until confirmed. |
| Benchmark presets (S-5) | User types lifespan and frequency manually every time | Small editable preset list (Category → Subcategory → default frequency & lifespan) | Large curated catalog + community/cloud updates | **Simple default** (small local preset list) likely fits faster and avoids stale external claims; detail in Benchmarks discovery. |
| "Think twice" tracking (S-3) | Binary Skip / Buy log | Statuses: Bought, Skipped, Think Twice (with later resolution to Bought/Skipped) | Automated cooling-off timers, notifications, streak rewards | **Investigate/confirm first** in Saved/Log discovery; reminders may help or annoy depending on user context. |
| Savings calculation & graph (S-4) | No tracking | Simple sum & trend of logged Skipped vs Bought (clearly labeled as estimated avoided spend) | Separate savings goals, actual transfers, and post-purchase durability check-ins | **Confirm first** what "how it's held up" means before committing to extra tracking burden. |

What would cause us to simplify or remove a feature: if the user doesn't actually revisit logs, compare multiple products, or trust benchmark defaults in practice, those flows should be merged or deferred.

## Behavioral research

Applicability: Relevant to three core app-level assumptions—(1) delays/cooling-off reduce impulse buys, (2) cost-per-use framing reduces spending, and (3) "money saved" totals support restraint.

> **Verification limitation:** Retrieval in this environment returned web search summaries only; original full-text papers were **not** directly inspected. All entries below are therefore marked **unverified leads** pending primary-source inspection and must not be treated as confirmed citations or product validation.

| Claim ID | Claim and decision affected | Source lead (uninspected) | Evidence summary / status | Limitations and contradictory angle | Relevance to Worth It |
|---|---|---|---|---|---|
| B-1 | Adding a delay ("think twice") between impulse trigger and purchase reduces unnecessary buying. | Various review/article leads via web search (no primary RCT directly inspected) | **Unverified.** Theoretical rationale references temporal construal and reflective vs affective processing; direct empirical effect sizes not inspected. | Users can bypass self-imposed friction in a separate app when checkout is one tap away elsewhere. | Core hypothesis behind "think twice"; needs real-use observation, not assumed success. |
| B-2 | Consumers overestimate future usage frequency, which can make per-use pricing look artificially cheap and encourage buying. | DellaVigna & Malmendier (2006), *American Economic Review*, "Paying Not to Go to the Gym" (abstract referenced via search summaries; **discrepancy noted** between summary text saying 7,552 and quoted abstract text saying 7,752 — **unverified** until PDF inspected) | **Unverified** (primary text not inspected). Reportedly observational dataset of U.S. health club memberships and attendance over 3 years. | Gym memberships differ from retail goods (apparel/gadgets); transfer limits apply. Cost-per-use framing can *lower* perceived cost and backfire if inputs are optimistic. | Directly challenges Calculator & Benchmark assumptions: grounding estimates in realistic defaults/history may matter more than showing a low per-use number alone. |
| B-3 | Highlighting "money saved" or prior frugal choices can trigger mental accounting ("windfall") or moral licensing, encouraging later spending. | Thaler (1999) mental accounting; Blanken, van de Ven, & Zeelenberg (2015) moral licensing meta-analysis (named in search summaries; primary texts **not** inspected) | **Unverified** (no inspected effect sizes, uncertainty intervals, or replication details). | Moral licensing literature has debated replication/effect-size limits; not conclusive for personal budgeting apps. | Caution for Savings section: avoid inflating "saved" totals with hypothetical items the user wouldn't have bought. |

## Proposed validation

Execution status: **Not executed** (discovery only; no app exists yet).

| Hypothesis and evidence gap | Method/population/task | Baseline and outcome metric | Guardrails and data needed | Decision rule and limitations |
|---|---|---|---|---|
| Using the Calculator before impulse purchases reduces regretted purchases rather than rationalizing them (E-6, B-2). | Self-pilot / small diary study with the requester (or 3–5 target users) logging real purchase urges over a chosen period (even via a simple note before building). | Compare urges with/without the check: count of skipped vs bought items and post-purchase regret after an agreed follow-up window. | No personal/financial records stored in discovery docs; track actual use vs hypothetical entries. | Agree on threshold before running. Personal pilot reveals workflow friction only; cannot generalize to all users. |
| Users actually need separate Saved/Log vs Savings views and Comparison in v1. | Brief walkthrough of real recent purchases/non-purchases (5–10 items). | How many real items involve multi-product comparison, deferred "think twice", or benchmark reuse. | Capture items skipped *and* items bought, not just successes. | If a flow isn't used across real examples, simplify or defer it from v1. |

## Requirements and expected behavior (feature-level map)

| ID | Feature / area (linked evidence) | High-level expected behavior | Observable acceptance criterion | Decision status |
|---|---|---|---|---|
| R-1 | Calculator (E-2, E-3, E-4, S-1) | Accept lifespan and frequency (plus price/other inputs TBD) to return a skip-or-buy verdict with an explanation ("how"). | To be defined in Calculator discovery. | Proposed (detail pending) |
| R-2 | Comparison (E-3, S-2) | Allow comparing multiple products against each other to support a skip/buy or choice decision. | To be defined in Comparison discovery. | Proposed (detail pending) |
| R-3 | Saved / Log section (E-3, E-5, S-3) | Record evaluated items with status (Bought, Skipped, Think Twice, resolved skips), compute savings, and display a graph of how it has held up. | To be defined in Saved/Log discovery. | Proposed (detail pending) |
| R-4 | Savings section (E-3, S-4) | Dedicated savings view — pending confirmation whether separate from R-3 or merged into it. | To be defined once boundary with R-3 is confirmed. | Proposed (boundary unconfirmed) |
| R-5 | Benchmarks (E-3, S-5) | Store category → subcategory reference values (e.g., Clothing → T-shirt, Jeans; weekly; 24 months) usable to ground evaluations. | To be defined in Benchmarks discovery. | Proposed (detail pending) |
| R-6 | Settings (E-3) | Manage app-level configuration and supporting options (exact scope TBD). | To be defined in Settings discovery. | Proposed (detail pending) |

## Decisions and open questions

- **Confirmed user decisions and rationale:**
  - Feature-level map first; each feature will be planned in detail one by one afterward.
  - Personal, offline-only Android app for the requester first (sharing/public release deferred unless later warranted).
  - "Graph of how it's held up" covers **both** savings trend over time and whether bought items lasted their expected lifespan.
  - First feature to discover in detail: **Calculator**.
- **Recommended defaults still requiring confirmation:**
  - Cross-feature low-friction logging & habit-forming UX framework drafted in [logging-and-ux-framework/discovery.md](../logging-and-ux-framework/discovery.md) (awaiting confirmation).
  - Keep discovery organized as this umbrella file (`design-plan/app-overview/discovery.md`) plus one `design-plan/<feature>/discovery.md` per feature.
  - Treat Benchmarks as a small local editable preset list initially rather than a large cloud catalog.
  - Label avoided spend carefully so skipped items aren't presented as verified bank savings.
- **Low-impact assumptions:**
  - None locked yet.
- **Blocking questions and evidence gaps:**
  1. **Saved section vs. Savings section:** Deferred — decide later whether separate or combined.
  2. **Calculator "tell me how" (formula/explanation):** Deferred into Calculator discovery (user message cut off at `"lets think it's like i"`).
  3. **Most recent real purchase (or avoided purchase)** that triggered wanting this app (optional context to ground Calculator).
- **Deferred ideas and reasons:**
  - Public/multi-user sharing, accounts, and cloud sync — deferred unless the personal app proves worth sharing later.
  - Detailed inputs, formulas, UI flows, edge cases, and recovery paths for each individual feature — deferred to per-feature discovery docs.

## Architecture handoff

Not ready for `senior-developer-planner` yet. This document only captures the unconfirmed app-level feature map. Complete and confirm blocking app-level questions and per-feature discovery documents first, then request handoff explicitly when ready.
