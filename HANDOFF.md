# 📋 Keynote Handoff & Presentation Playbook
## Modernizing Core Banking UI at Scale
### Jetpack Compose UI Modernization & Google Artemis Autonomous Visual Parity

> **Event**: DevFest Indonesia Keynote Presentation  
> **Speaker / Presenter**: Senior Android Software Engineer & Technical Architect (CIMB Niaga OCTO Mobile)  
> **Target Audience**: Mobile Architects, Senior Android Engineers, Engineering Leads, QA Automation Engineers  
> **Deck Format**: 18 Compact Keynote Slides (16:9 Widescreen)  
> **Session Timing**: 30–35 Minutes (22–25 min Presentation + 8–10 min Q&A)  
> **Deck URL (Google Slides)**: [Edit Presentation Deck](https://docs.google.com/presentation/d/1w-1q1ziUKTjVYxQ0pOKRH4CpOBCVyGqcz0lGglKZenk/edit)  

---

## 🎯 Executive Summary & Context

This handoff package contains the complete technical narrative, visual assets, speaker notes, and presentation slides for the keynote **"Modernizing Core Banking UI at Scale"**. 

In high-consequence core banking applications like **CIMB Niaga OCTO Mobile** (`[OMO]` & `[SYA]`), modernizing from legacy Android XML views to **Jetpack Compose** cannot follow the loose, trial-and-error approach common in greenfield startups. With millions of active users, zero-downtime requirements, strict banking compliance, and an 18+ GB RAM monorepo, visual regressions or state flickers destroy customer trust.

This presentation tells the story of how our engineering team solved this challenge by creating a **resilient, AI-accelerated modernization pipeline** built on three pillars:
1. **SSoT OctoInk Design System**: 31 Atoms and 59 Molecules providing mathematical consistency.
2. **Grounded AI with Executable Skills**: Machine-readable runbooks in `.agents/skills/` that turn LLMs into deterministic compilers.
3. **Google Artemis Autonomous Mobile Testing**: Multimodal agent running on physical Android devices with a 3-tier LLM fallback, generating pixel-by-pixel differential heatmaps and 100% end-to-end verified transaction flows.

---

## 🏛️ The 4 Core Technical Pillars

```mermaid
flowchart TD
    subgraph Pillar1["1. Design System & UI Architecture"]
        DS["OctoInk Design Tokens\n(core-ui-reference.json)"] --> AT["31 Atoms & 59 Molecules"]
        AT --> MP["Stateless UI & Multi-Preview Matrix\n(Light/Dark, 1.5x Font, Insets)"]
    end

    subgraph Pillar2["2. Grounded AI & Executable Skills"]
        SK["Executable Skills (SKILL.md)\nEmbedded in Git (.agents/skills/)"] --> RB["11-Step XML-to-Compose Flow\nAudit -> Plan -> Convert -> Deliver"]
    end

    subgraph Pillar3["3. Modular Feature Migration Blueprint"]
        P1["Part 1: Baseline Safety Net (:app)\n24 Old* files isolated"] --> P2["Part 2: Modular Form (:feature:transfer:own-account)\nPure Compose + 74 Unit Tests"]
        P2 --> P3["Part 3: Router Switch (:app)\nRemote Toggle Canary"]
        P3 --> P4["Part 4: Summary & Receipt\nRebased on development (d418d22)"]
    end

    subgraph Pillar4["4. Google Artemis Autonomous Verification"]
        FB["3-Tier Multi-Provider Fallback\nGemini 3.5 -> OpenAI GPT-4o -> Antigravity"] --> ART["Artemis Closed-Loop Agent\nPerception -> Think -> Act"]
        ART --> DIFF["A/B Visual Parity Diff\n(Pixel-by-Pixel Heatmap)"]
        ART --> E2E["E2E Transaction Verification\n(Form -> Summary -> Receipt on Pixel 10 Pro XL)"]
    end

    Pillar1 --> Pillar2
    Pillar2 --> Pillar3
    Pillar3 --> Pillar4
```

---

## 📑 18-Slide Detailed Breakdown & Narrative Flow

| Slide | Act & Title | Visual Assets | Core Message & Presenter Goal |
| :---: | :--- | :--- | :--- |
| **01** | **Title**: Modernizing Core Banking UI at Scale | Cover Layout (DevFest Theme) | Set the tone: High-stakes banking engineering meet modern Jetpack Compose and cutting-edge autonomous AI. |
| **02** | **Setting the Stage**: Enterprise Scale & XML Bottlenecks | Dual-Card Comparison | Contrast millions of daily transactions with 5–8 levels of nested legacy XML, layout inflation latency, and UI flickering. |
| **03** | **Act 1**: The UI Migration Paradox & OctoInk North Star | OctoInk Token Blueprint | The developer desire for Compose vs banking demand for zero regression; resolved by 31 Atoms & 59 Molecules. |
| **04** | **Act 1**: UI Architecture Guardrails: Stateless & Multi-Preview | Multi-Preview Code Block | Emphasize pure stateless UI composables, slot API, and Multi-Preview matrix for theme and font scale validation. |
| **05** | **Act 2**: Why Raw Prompts Fail & The Power of Skills | LLM Prompt Failure Cards | Explain why raw LLM prompts hallucinate non-standard widgets; contrast with grounded Git-embedded `SKILL.md`. |
| **06** | **Act 2**: The 11-Step XML-to-Compose Migration Flow | 4-Phase Grid Pipeline | Walk through the deterministic SOP: Audit $\to$ Plan $\to$ Convert $\to$ Safe Delivery. |
| **07** | **Act 3**: Artemis Closed-Loop Agent: Perception to Action | Closed-Loop Agent Diagram | Introduce Google Artemis: multimodal observation (XML tree + screenshot), dynamic-first locating, and ADB control. |
| **08** | **Act 4**: Hero Case Study #1 — OCTO Widget (~90% by AI) | `octo_widget_5x2.png`<br/>`octo_widget_2x2.png` | Showcase Jetpack Glance 1.1.1 launcher widget; explain how AI generated 600+ lines of Compose in 2 days and solved Android 16 clip-path bugs. |
| **09** | **Act 4**: Hero Case Study #2 — Transfer Own Account UI | `compose_own_account_fixed.png` | Complex form migration on real Pixel device: dynamic Source of Fund, currency input, and promo carousel. |
| **10** | **Act 4**: Feature Modular UI Migration Blueprint | `feature_migration_flow.png` | Present the executed Rekomendasi A 4-part stack rebased cleanly onto `development` (`d418d22`) with 74/74 unit tests passing. |
| **11** | **Act 4**: Transfer Own Account: Multi-State UI Previews | Multi-State Matrix Cards | Show how empty, filled, invalid, and loading UI states are rendered instantaneously in the IDE without building APKs. |
| **12** | **Act 5**: Tool 1: Compose Designer Web (Living Storybook) | `compose_designer_web.png` | Kotlin/Wasm web showcase deployed to Firebase Hosting; enables instant UI design sign-offs without Android Studio. |
| **13** | **Act 5**: Tool 2: Remote Toggle (Zero-Risk UI Rollout) | `debug_tools_toggle_enabled.png` | Firebase Remote Config toggle architecture enabling instant cloud rollback and in-app QA/Artemis toggling. |
| **14** | **Act 5**: Tool 3: Google Artemis (Multimodal Android Agent) | `side_by_side_summary_comparison_fixed.png` | Dual execution engines (Flash vs Pro) and **3-Tier Multi-Provider Fallback** (Gemini $\to$ OpenAI $\to$ Antigravity) ensuring 24/7 testing. |
| **15** | **Act 5**: Deep Dive #1: Artemis A/B Visual Parity Diff | `side_by_side_own_account_final.png`<br/>`diff_visual_heatmap.png` | Pixel-by-pixel differential heatmap locking 25dp margins, card boundaries, and font baselines between XML & Compose. |
| **16** | **Act 5**: Deep Dive #2: Artemis E2E Flow Verification | `artemis_e2e_verified_journey.png` | **Fresh Live Evidence**: Artemis fully navigating and verifying Form $\to$ Summary $\to$ Receipt on `Pixel_10_Pro_XL` (100% Pass). |
| **17** | **Act 6**: The Results: Enterprise Engineering Impact | Impact Metrics Cards | 70% turnaround reduction, 0 production incidents, 74 unit tests, clean 4-part rebase, and 4 practical takeaways. |
| **18** | **Closing**: Key Takeaways & Discussion (Q&A) | Closing Callout Card | Wrap up the 3 core pillars; open stage for audience discussion and engineering Q&A. |

---

## 🎤 Presenter & Speaker Guide

### Timing & Stage Strategy
- **Minutes 00:00 – 05:00 (Hook & Setting the Stage — Slides 1 to 4)**:
  - *Tone*: Serious, high-stakes banking engineering.
  - *Goal*: Establish empathy with developers wrestling with legacy XML monoliths while maintaining critical banking uptime.
- **Minutes 05:00 – 12:00 (The Solution & Architecture — Slides 5 to 7)**:
  - *Tone*: Systematic, architectural, demystifying AI.
  - *Goal*: Teach the audience that LLMs need structured design systems and machine-readable skills, not open-ended chat prompts.
- **Minutes 12:00 – 18:00 (Hero Case Studies — Slides 8 to 11)**:
  - *Tone*: Concrete, visual, evidence-driven.
  - *Goal*: Show the Glance AppWidget built by AI in 2 days and the clean 4-part modular rebase.
- **Minutes 18:00 – 24:00 (Tooling & Artemis Deep Dives — Slides 12 to 16)**:
  - *Tone*: Climax, tech excitement, cutting-edge innovation.
  - *Goal*: Blow minds with Compose Designer Web on Wasm and Artemis autonomous physical device testing with differential heatmaps.
- **Minutes 24:00 – 26:00 (Results & Closing — Slides 17 to 18)**:
  - *Tone*: Inspiring, pragmatic call-to-action.
  - *Goal*: Provide 4 clear takeaways teams can adopt immediately in their organizations.
- **Minutes 26:00 – 35:00 (Q&A Session)**.

### Anticipated Q&A Cheat Sheet
1. **Q: Why didn't you migrate ViewModel/MVI at the exact same time as the UI?**
   - *Answer*: *"Separation of concerns is safety. Migrating view hierarchies and state architectures simultaneously conflates rendering bugs with state bugs. By standardizing stateless Compose UI first and connecting to stable contracts, we guarantee zero business logic regression."*
2. **Q: How does Artemis avoid breaking on dynamic data like balances and timestamps?**
   - *Answer*: *"Artemis uses dynamic-first element locating (resource IDs, semantics, and accessibility nodes) backed by coordinate fallback. For visual diff heatmaps, Artemis masks dynamic text fields (like timestamps and random transaction IDs) while strictly auditing structural layout, paddings, and card elevations."*
3. **Q: What if the Gemini API runs out of free tier quota during testing?**
   - *Answer*: *"We implemented a 3-tier multi-provider fallback. If Gemini hits rate limits (HTTP 429), Artemis automatically fails over to OpenAI GPT-4o through our secondary gateway, and finally falls back to the local Antigravity driver. The test suite never stalls."*
4. **Q: How do you handle Android 16 / SDK compatibility with Compose widgets?**
   - *Answer*: *"In our Glance AppWidget case study, Android 16 introduced clip-path rendering crashes. Our AI agent analyzed the stack trace and implemented a deterministic workaround by prerendering vector drawables to in-memory ARGB bitmaps before submission to system RemoteViews."*

---

## 📦 Package File Manifest

```
presentation_handoff_package/
├── HANDOFF.md                                    # This complete master playbook & context guide
├── SLIDES.md                                     # Marp Markdown source for 18 keynote slides
├── SPEAKER-NOTES.md                              # Word-for-word Indonesian presenter script
└── assets/                                       # High-resolution visual screenshots & diagrams
    ├── artemis_e2e_verified_journey.png          # 3-Screen verified transaction journey (Pixel 10 Pro XL)
    ├── feature_migration_flow.png                # Blueprint diagram: Rekomendasi A 4-Part Linear Stack
    ├── octo_widget_5x2.png                       # OCTO Widget 5x2 Multi-Bar launcher preview
    ├── octo_widget_2x2.png                       # OCTO Widget 2x2 Compact Shortcut tile
    ├── compose_own_account_fixed.png             # Target Compose Transfer Own Account screen
    ├── compose_designer_web.png                  # Firebase Hosting Living Storybook on Kotlin/Wasm
    ├── debug_tools_toggle_enabled.png            # In-App Debug Tools remote feature toggle switch
    ├── side_by_side_own_account_final.png        # Physical device comparison: XML vs Compose
    ├── diff_visual_heatmap.png                   # Pixel-by-pixel differential parity heatmap
    ├── side_by_side_summary_comparison_fixed.png # Artemis physical verification on Summary Screen
    ├── side_by_side_receipt_comparison.png       # Receipt Screen visual parity verification
    ├── verified_form_own_account.png             # Artemis raw capture: Form Initial state
    ├── verified_form_own_account_filled.png      # Artemis raw capture: Form Filled (IDR 50.000)
    ├── verified_summary_own_account.png          # Artemis raw capture: Summary Screen
    └── verified_receipt_own_account.png          # Artemis raw capture: Receipt Screen (Successful!)
```

---

## 🛠️ Offline Presentation & Tooling Instructions

### 1. Presenting with Google Slides (Recommended)
Open the master presentation URL:
`https://docs.google.com/presentation/d/1w-1q1ziUKTjVYxQ0pOKRH4CpOBCVyGqcz0lGglKZenk/edit`
Click **"Slideshow"** (or press `Cmd + Shift + Enter` on macOS). All custom fonts, 16:9 layouts, and speaker notes are pre-configured.

### 2. Rendering / Modifying via Marp CLI
`SLIDES.md` is the only slide source. The PPTX and PDF files were removed because Marp builds both from it. Run these commands in the repo folder:
```bash
# Install Marp CLI if not already installed
npm install -g @marp-team/marp-cli

# Preview live in browser with hot-reload
marp -s .

# Export to standalone HTML
marp SLIDES.md -o presentation.html

# Export to PDF or PowerPoint
marp SLIDES.md --pdf
marp SLIDES.md --pptx
```

---

## 🏷️ Technical SSoT References
- **Branch locator**: `development` (`d418d22`, Release-3.4.0)
- **Feature Stack**:
  - Part 1: `refactor/own-account/part-1-baseline-fallback` (`073ec9744f0`)
  - Part 2: `refactor/own-account/part-2-form-mvi-compose` (`318f6272fae`)
  - Part 3: `refactor/own-account/part-3-form-integration-switch` (`75a58f8f19f`)
  - Part 4: `refactor/own-account/part-4-summary-receipt` (`ab2d85d276c`)
- **Unit Test Command**:
  `./gradlew :feature:transfer:own-account:testStagingDebugUnitTest` (74 passed)
- **Artemis MCP Configuration**:
  `/Users/denir/RnD/artemis/config/artemis.jsonc` (OpenAI fallback enabled)
- **SSoT Changelog**:
  [`wiki/shared/05 - Changelog/SSoT Update Log.md`](file:///Users/denir/OCTO-mobile-android/wiki/shared/05%20-%20Changelog/SSoT%20Update%20Log.md)

---

## 📝 CFP Proposal: DevFest Bandung 2026

Added 23 November 2026. The deck and the speaker notes are not changed yet. They still carry the old title and the bank name.

### Status
- Target: DevFest Bandung 2026 (19 Dec 2026, éL Hotel Bandung), submitted through Sessionize.
- The Sessionize page showed the call as closed on 31 Oct 2026 when we fetched it. Budi says it is still open for him. Confirm the submission goes through.
- The talk was a keynote in this package. For Bandung it is a 30 minute Session, Developer Track.

### Final CFP text

**Title**
Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App

**Description**
Jetpack Compose is Android's modern way to build screens, and we are moving a large mobile banking app to it from XML views. Every migrated screen has to look and behave like the old one. Checking that by hand on many devices is slow, and scripted UI tests tend to break when IDs or layouts change.

This talk shares what we learned using Artemis, Google's open-source agent that turns plain-language instructions into Android actions, to verify the migration on real phones. Our example is a money transfer feature that started as an 800+ line XML screen. I'll show how a remote toggle lets Artemis open the old and new versions of the same screen, how we compare the two with a step we built around Artemis, and how it runs the full flow from form to summary to receipt and writes a report for the pull request.

I'll also cover where Artemis needed help, such as balances and timestamps that change on every run, and what we would do differently.

You'll leave with a practical way to check a UI migration with an AI agent, and a realistic sense of what it can and cannot do today.

**Bio (bio field only)**
Budi Oktaviyan is a Google Developer Expert (GDE) for Android.

**Fields**
- Track: Developer Track
- Topic: GenAI & AI Agents
- Format: Session, 30 minutes including Q&A (about 22 minutes of talking)
- Level: Intermediate
- Language: English

### Decisions
- The old title said "Core Banking", which is wrong. OCTO is a mobile banking app.
- "Migration" comes first in the title, so it reads as testing the move from XML and not testing Compose itself.
- The "x" in an earlier draft was dropped. Students may not know what it means.
- The bank name and the OCTO name stay out of the title, the description and the bio. Only the GDE role appears, and only in the bio.
- The audience is mostly students, according to Budi. The Bandung site reports 64.94% professionals for 2025, so ask the organizer for the 2026 split.
- The organizers want lessons learned and no sales pitch. The abstract does not promise a sample repo.

### Claims to check before presenting
- The Artemis repo page lists Gemini, Claude and Qwen as models. It does not mention pixel heatmaps or an OpenAI and Antigravity fallback chain. The abstract calls the comparison "a step we built around Artemis" and leaves the fallback chain out. Confirm this and fix slide 14 and Q&A answer 3.
- The abstract promises the "800+ line XML screen" (slide 9) and the "report for the pull request" (slide 16). Keep both in the deck.
- The 70% faster, zero incidents and 99.4% parity figures are not verified. They are not in the abstract.
- Slide 7 says Artemis has zero reliance on resource IDs. Slide 4 requires an `automationTestTag` on every component. Fix one of them.
- Slide 16 shows a recipient name, a full destination account number and a transaction ID. Replace them with dummy values.

### Next steps
1. Rename slide 1 and update the header of this file to the new title. Remove "Core Banking" and the bank name from `SLIDES.md` and `SPEAKER-NOTES.md`.
2. Trim the deck to fit 30 minutes including Q&A. The suggested cut is slides 3 to 6 and 11. Keep both case studies and the Artemis slides.
3. Fix the items under "Claims to check".

---

## 🔄 Session Handoff (24 November 2026)

Written with the `mattpocock-skills:handoff` skill. A new session can start from here.

### Focus of the next session
Polish the slide journey and add an Artemis introduction (5W1H) before the use case. Brainstorm the new flow with the user first. Do not edit the slides until the user agrees on it.

### State
- The CFP text is final. It is in "CFP Proposal: DevFest Bandung 2026" above. Do not copy it again.
- The user committed all earlier changes. Run `git status` to confirm.
- `SLIDES.md` and `SPEAKER-NOTES.md` still use the old title and name the bank. `SLIDES.md` has not changed since it was added.
- Open question: the Sessionize page showed the call as closed on 31 Oct 2026. The user says it is open for him.

### Findings from the deck review
- **No Artemis introduction.** Slides 1 to 6 only show it as a tag and a footnote. Slide 7 lists four features (perception, planning, locating, verification) and never says what Artemis is. Slide 14 repeats how it works (Flash and Pro engines, model fallback). The audience is mostly students.
- **Slides 7 and 14 overlap.** Make one of them the introduction and move the other next to the demos (slides 15 and 16).
- **The use case comes late.** Six slides on the design system and executable skills come before the migration problem is shown in Artemis terms.
- **Artemis 5W1H.** Source: https://github.com/google/artemis (read 23 Nov 2026). Read the page again before you use these facts.
  - What: open-source Android automation that turns plain-language instructions into device actions.
  - Who: the `google` GitHub organization, Apache 2.0. The page does not say whether it is an officially supported Google product, so the slide must not claim it.
  - Where: real or emulated Android devices. It connects to IDE assistants over MCP. It installs an accessibility helper on the device.
  - When: no release version is stated. The roadmap lists iOS support and Android Studio integration.
  - Why: reliable automation of tests and everyday tasks. The 99%+ AndroidWorld result is the project's own claim.
  - How: a model observes the screen, decides and acts in a loop. Flash is fast and reactive. Pro adds a Planner, an Operator and a read-only Checker. It needs Python 3.12+, ADB and a device or emulator.

### Findings from the asset review
Opened all 19 files in `assets/` on 24 November 2026.
- **Counts.** The storybook screenshot shows 39 atoms and 91 molecules. Slides 3 and 5 say 31 and 59. No slide uses the storybook image.
- **Architecture.** The debug tools screen says MVVM. The migration diagram and this file say MVI.
- **Module name.** The diagram writes `:feature:transfer-own-account`. The deck writes `:feature:transfer:own-account`.
- **Heatmap.** `diff_visual_heatmap.png` shows doubled text and shifted cards. It reads as "differences found", not a match. The side-by-side image is labelled "Pixel-Aligned Parity", but button gradients and card sizes still differ. This weakens the 99.4% claim on slide 17. A possible story is that the diff found real gaps and they were fixed. Verify before using it.
- **Slide 9 image.** `compose_own_account_fixed.png` is an earlier state. It has no back arrow and uses the labels "Available Promo" and "Details", where the final screens say "Promo Available" and "Detail". Its caption says Pixel 8, but the image is 1344x2992 pixels. From memory, that matches a Pixel Pro XL and not a Pixel 8 (1080x2400). Check the device.
- **Recipient names.** The same destination account number appears with two different recipient names across screenshots.
- **Language.** The migration diagram and the designer web screenshot use Indonesian text. The designer screenshot shows an empty tool with no generated screen.
- **Widget images.** They look like design previews, not device photos. The two `.webp` files copy the PNGs and are unused.
- **Privacy.** The receipt screens show the bank logo. The summary and receipt screens show a full destination account number, a recipient name, a transaction ID and a reference number. The debug tools screen lists security tool names and internal tools. Ask the user, and Cyber, before showing any of these. Mask them or use dummy data.

### How to continue
The user plans to continue in a new chat inside a Claude Project. Add this file, `SLIDES.md` and `SPEAKER-NOTES.md` to the Project. Past chats are not searchable across the Project boundary, so this file is the only source of context.

### Rules from the user
- Keep the bank name and the OCTO name out of the CFP title, description and bio.
- Make short, targeted edits. Do not rewrite whole files.
- Ask questions as a numbered list, and give a recommended answer for each.
- Run everything written for the user through the humanizer and no-ai-slop skills.
- The "Claims to check before presenting" list in the CFP section above still applies to the slides.

### Suggested skills
- `mattpocock-skills:grilling` for the brainstorm. The user runs `/mattpocock-skills:grill-me`, `/mattpocock-skills:wait-what` and `/mattpocock-skills:handoff` himself. The model cannot call them.
- `humanizer:humanizer` and `anthropic-skills:no-ai-slop` for all slide text.
- `anthropic-skills:pptx` only if the user asks for a PPTX again. `SLIDES.md` is the Marp source.
