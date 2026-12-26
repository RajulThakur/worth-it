# Worth It — Low-Friction Logging & Habit-Forming UX Framework

Status: Draft (provisional framework pending user confirmation)

## Actual need and context

- **Actors and situation:** Primary user (requester; personal offline Android app) encountering purchase urges in real time—in a store, scrolling a shopping app, or reviewing past decisions—and needing to log/evaluate quickly before impulse or annoyance wins.
- **Desired user outcome:** Logging feels nearly effortless (a few seconds, minimal typing) and genuinely rewarding to return to, building a sustainable habit of checking and reflecting on purchases.
- **Boundary on "addictive to use":** This framework targets **habit-forming, intrinsically rewarding, low-friction use** that serves the user's goal of buying fewer unnecessary things. It explicitly **avoids dark patterns** (guilt/shame notifications, punitive streak resets, artificial urgency, or variable-ratio "slot machine" rewards), which can both undermine user welfare and backfire in an anti-impulse app by causing notification fatigue, metric gaming, or boredom-driven app checking.
- **Scope:** Requirements-level behavioral framework and authoritative UI guideline sources (not component architecture, schemas, or code).

## Evidence and unknowns

| ID | Statement | Kind | Evidence/source | Limitations |
|---|---|---|---|---|
| E-1 | Personal offline Android app; Calculator is first feature to detail. | User-stated | [App overview](../app-overview/discovery.md) | No real usage logs yet. |
| E-2 | Manual entry fatigue, excessive required fields, lack of immediate value, and gap-shaming are recurring abandonment drivers in self-monitoring apps. | External research lead (secondary summary) | Search summary referencing NIH/PMC mHealth self-monitoring reviews (see Behavioral research) | Full primary texts not directly inspected; health-app findings transfer imperfectly to personal finance/purchase logging. |
| E-3 | Users often overestimate future use and abandon rigid all-or-nothing streaks after a single miss. | Hypothesis (informed by unverified leads B-2, B-3) | See Behavioral research | Needs validation on requester's actual purchase urges. |
| E-4 | Requester's exact trigger moments (online share vs in-store vs end-of-day review) and minimum acceptable log time are unknown. | Unknown | — | Determines whether Home Widget / Share Sheet / App Shortcut matters in v1. |

## Core behavioral & low-friction logging framework

Five principles to govern Calculator, Comparison, and Saved/Log flows (all provisional until confirmed):

1. **Fast Entry (Trigger → Capture in seconds)**
   - Offer a **minimum-viable log**: only the essential inputs up front (e.g., Price + Item/Benchmark preset); everything else (notes, photo/link, exact lifespan override) is optional and progressive.
   - Support **one-tap presets** from Benchmarks (e.g., Clothing → T-shirt) with clearly visible, editable defaults—never silently locking users into wrong assumptions.
   - Consider Android quick-entry surfaces as optional user-facing triggers (to confirm in v1 vs later): **Home Screen Widget**, **Launcher App Shortcut**, and **Share-to-Worth-It** from shopping apps/browsers.
2. **Progressive Disclosure (Calm Core, Depth on Demand)**
   - Default view stays uncluttered and thumb-reachable; optional details ("why I want it", durability check-in notes, comparisons) expand in place or in a bottom sheet only when asked.
3. **Immediate, Honest Feedback (Reward Without Gimmicks)**
   - Every evaluation immediately returns **one clear verdict + plain explanation** ("how")—not just storing data silently.
   - Reward comes from **clarity and self-efficacy** (e.g., showing cumulative *estimated avoided spend* separately from *bought items that held up*), **not** random points, pop-ups, or exaggerated "saved money" claims.
4. **Forgiving Continuity (No All-or-Nothing Shame)**
   - Never reset progress to zero or send guilt notifications after missed days. Emphasize **rolling consistency** (e.g., decisions checked this month, or "pause / resume anytime") and gentle, opt-in check-ins for Think Twice items and bought-item durability.
5. **Closed Loop & Recovery (Zero Lost Effort)**
   - Make decisions reversible (Undo toast right after logging; easy edit from *Think Twice* → *Skipped* or *Bought*).
   - Keep draft inputs if the user switches apps or gets interrupted mid-evaluation.

## Real-world scenarios (hypotheses)

| ID | Actor/context/trigger | Actions and complication | Expected behavior and recovery | Evidence and priority rationale |
|---|---|---|---|---|
| S-1 | User sees a product in a shopping app while commuting. | Wants to check quickly without retyping title/price; interrupted by notification. | Opens fast entry (e.g., launcher shortcut or shared item), taps preset chip, sees verdict in seconds; interrupted input stays intact as draft. | Hypothetical; highest risk of abandonment if entry takes too long. |
| S-2 | User taps "Skip" by mistake or buys an item 2 days after choosing "Think Twice". | Needs to reverse or update status without losing original reasoning. | Immediate Undo after logging; one-tap status update later updates savings and history consistently. | Hypothetical; prevents distrust in logs and graphs. |
| S-3 | User doesn't log anything for 2 weeks because they didn't shop (or forgot). | Reopens app worried about a "broken streak". | No penalty, red badge, or zeroed counter; welcomes user directly to quick capture and honest summary (missing days = neutral, not failure). | Hypothetical; protects long-term retention and healthy framing. |
| S-4 | User picks a Benchmark chip (e.g., T-shirt → weekly, 24 months) without reading closely. | Default frequency is higher than their actual wear rate. | Defaults are visibly shown next to the verdict and editable in one tap so blind acceptance doesn't skew decisions. | Hypothetical; balances NN/g smart-default speed vs silent-error risk. |

## Necessity and alternatives

| Need/scenario | Doing nothing / plain form | Simple default (recommended) | Richer alternative | Recommendation and trade-offs |
|---|---|---|---|---|
| Entry friction (S-1) | Blank text form requiring all fields | Minimal required inputs + Benchmark chips + optional expandable details | Auto-scraping URLs / receipt OCR / bank sync | **Simple default** (offline-safe, private, fast to build). Evaluate Share Sheet/Widget after v1 core flow is proven. |
| Return motivation (S-3) | Passive log with no feedback | Immediate verdict explanation + clean trend/durability progress + forgiving milestones | Daily streaks, points, badges, push reminders | **Simple default**; avoids overjustification, metric gaming, and "broken streak" churn. |
| Error recovery (S-2) | Delete & re-enter | Instant Undo + editable status transitions + draft preservation | Full audit log & version history | **Simple default** covers realistic mistakes with minimal clutter. |

What would cause us to change this: if self-use shows the requester consistently forgets to open the app in the moment (then prioritize Android Share Sheet / Widget), or forgets to resolve Think Twice / durability checks (then add optional gentle local reminders).

## Behavioral research

Applicability: Guides friction reduction, habit continuity, and avoidance of backfiring engagement mechanics.

> **Verification limitation:** Searches returned summary snippets and redirect links; **full original papers and articles were not directly opened or verified in this environment**. Academic items are labeled **unverified leads** pending primary-source inspection. Official UI docs should be opened directly before quoting exact specs.

| Claim ID | Claim and decision affected | Source (search lead / doc reference) | Evidence type and key caveat | Relevance to Worth It |
|---|---|---|---|---|
| B-1 | Manual entry fatigue, excessive fields, delayed value, and shame trigger abandonment in self-monitoring apps; single-tap/minimal logging and flexible adherence help. | Search summary referencing mHealth systematic/scoping reviews (NIH/PMC search hits; exact study DOIs/sample sizes **not verified** here). | Secondary summary of reviews; health tracking (diet/glucose) differs from impulse buying. | Supports minimal-field capture + immediate verdict feedback + flexible logging. |
| B-2 | Real-world habit automaticity varies widely (median 66 days; range 18–254 days in Lally et al., 2010, *European Journal of Social Psychology*, n=96 over 12 weeks) and missing a single day did not derail progress. | Search summary citing Lally et al. (2010), *Eur. J. Soc. Psychol.* (**primary PDF not inspected** — verify exact stats before citing externally). | Small longitudinal field study (n=96); daily health behaviors differ from episodic purchase decisions. | Argues *against* rigid daily streaks (since shopping isn't even a daily habit!) and *for* forgiving continuity. |
| B-3 | Punitive streaks and external rewards can erode intrinsic motivation (overjustification), trigger "what the hell" abandonment after a miss, and encourage metric gaming. | Search summaries citing gamification critiques / Decision Lab / UX articles (**primary studies not inspected**). | Mixed theoretical/practitioner sources; magnitude varies by user and reward design. | Grounds our decision to avoid punitive streaks and artificial point loops. |
| B-4 | Smart defaults speed mobile entry but users often skim and accept inaccurate pre-selected values untouched. | Nielsen Norman Group (NN/g) summaries on progressive disclosure, smart defaults, and ethical gamification (**pages not opened directly**). | Practitioner UX guidance; verify directly on `nngroup.com`. | Supports showing benchmark defaults clearly and making overrides one tap away. |

## Authoritative UI pattern sources (where to ground UI design)

These are **primary reference libraries** to consult when designing concrete screens later (keep architecture/visual design in planning phase, not here):

1. **Material Design 3 (M3) Guidelines** — `https://m3.material.io/`
   - *Relevant patterns for low-friction logging:* **Bottom Sheets** (thumb-reachable quick entry, 48dp accessible drag handle), **Chips** (single-tap Category/Subcategory benchmark picks & filters), **Segmented Buttons** (fast choice between Bought / Skipped / Think Twice), **Text Fields** (consistent filled *or* outlined style, concise inline validation). Matches the repo's Material 3 Compose stack.
2. **Android Developers — Quick-Capture Entry Surfaces** — `https://developer.android.com/`
   - *Relevant docs:* **App Shortcuts** (long-press launcher jump to Calculator/Log), **App Widgets** (Glance-style home-screen quick trigger), and **Receiving Simple Data / Sharesheet** (`ACTION_SEND` for sending a product name/URL from another app).
3. **Nielsen Norman Group (NN/g)** — `https://www.nngroup.com/`
   - *Relevant topics:* **Progressive disclosure**, **Smart defaults**, mobile form usability, and autonomy-supportive gamification.
4. **Laws of UX / Real-app pattern research (practitioner inspiration only — not empirical proof):**
   - Look at real low-friction expense/habit trackers (e.g., open-source Material 3 Android apps or pattern galleries such as Mobbin) purely for layout/interaction inspiration, checking every pattern against our ethical and offline constraints.

## Proposed validation

Execution status: **Not executed**.

| Hypothesis and evidence gap | Method/population/task | Baseline and outcome metric | Guardrails and data needed | Decision rule and limitations |
|---|---|---|---|---|
| Minimal-entry flow keeps logging effortless enough to use repeatedly (S-1, E-2). | Self-pilot on 10 real purchase urges (prototype or simple note/form before coding full features). | Elapsed time/steps to complete a check + % of urges actually logged vs skipped logging because it felt tedious. | Do not record sensitive account/card data; log abandoned attempts too, not just successes. | Agree on target ease/friction threshold before building extra automation (Share Sheet/Widget). |
| Forgiving progress + durability feedback sustains return visits better than silence without annoying or encouraging bogus "skips" (S-3, B-3). | Review weekly after pilot: count genuine checks, resolved Think Twice items, and whether any urge was logged just to "score a skip". | Resolved decisions and regret/durability usefulness rather than raw app-open count. | Watch for fake/hypothetical skips inflating savings totals. | If user ignores history/graphs after 2–3 weeks, simplify dashboard rather than adding push nags. |

## Requirements and expected behavior (cross-feature UX guardrails)

| ID | Need and linked evidence | Expected behavior | Observable acceptance criterion | Decision status |
|---|---|---|---|---|
| UX-1 | Effortless capture (S-1, B-1) | Require only minimum essential fields to calculate/log; optional context is collapsed behind progressive disclosure. | User can reach a verdict and log from cold open with minimal typing and without scrolling through optional fields. | Proposed |
| UX-2 | Honest, visible defaults (S-4, B-4) | Benchmark presets pre-fill inputs visibly and remain editable in one tap before or after seeing the verdict. | User can always see which default values produced the verdict and override them immediately. | Proposed |
| UX-3 | Immediate value & healthy feedback (B-1, B-3) | Show a clear verdict + explanation immediately; avoid punitive broken-streak resets, guilt alerts, or random reward gimmicks. | No streak-to-zero reset or shaming message appears after inactivity gaps. | Proposed |
| UX-4 | Safe recovery (S-2) | Support quick Undo after logging, easy status transitions (*Think Twice* → *Skipped*/*Bought*), and draft retention on interruption. | Accidental tap or switching apps mid-entry does not lose input or corrupt summary totals. | Proposed |
| UX-5 | Thumb-friendly Material 3 UI (M3 sources) | Primary logging controls sit within comfortable thumb reach (e.g., bottom sheet, chips, segmented choices) with accessible touch targets (≥48dp per M3 guidance). | Core actions are operable one-handed on a typical phone screen without precise tiny targets. | Proposed |

## Decisions and open questions

- **Confirmed user decisions:**
  - Personal offline Android app first (see [app overview](../app-overview/discovery.md)).
- **Recommended defaults requiring confirmation:**
  - Adopt the 5-principle ethical habit-forming framework (no dark patterns / no punitive daily streaks).
  - Use M3 guidelines (`m3.material.io`) + Android quick-entry docs (`developer.android.com`) + NN/g principles (`nngroup.com`) as UI reference sources.
- **Blocking questions before Calculator discovery:**
  1. **Where do most of your impulse urges happen?** (Online shopping apps/browser, in-store, or reviewing later?) This decides whether Share Sheet / Widget / Shortcut is v1 or deferred.
  2. **Do you want optional gentle reminders** (e.g., "review Think Twice items" or "did this item last X months?") or strictly **no notifications** (pull-only when you open the app)?
  3. **What motivates you personally to keep using it?** (Seeing avoided spend grow, proving/disproving durability of bought items, calm clarity, or forgiving weekly/monthly milestones?)
  4. **Your Calculator pitch** — your previous message cut off at `"lets think it's like i"`. Ready to pick up that thought now?

## Architecture handoff

Not ready for `senior-developer-planner` yet. Confirm the UX guardrails above and complete per-feature discovery (starting with Calculator) first.
