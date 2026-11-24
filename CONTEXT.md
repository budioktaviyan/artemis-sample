# 📋 Keynote Handoff & Presentation Playbook
## Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App

> **Event**: DevFest Indonesia Keynote Presentation  
> **Speaker / Presenter**: Senior Android Software Engineer & Technical Architect (CIMB Niaga OCTO Mobile)  
> **Target Audience**: Mobile Architects, Senior Android Engineers, Engineering Leads, QA Automation Engineers  
> **Deck Format**: 18 Compact Keynote Slides (16:9 Widescreen)  
> **Session Timing**: 30–35 Minutes (22–25 min Presentation + 8–10 min Q&A)  
> **Deck URL (Google Slides)**: [Edit Presentation Deck](https://docs.google.com/presentation/d/1w-1q1ziUKTjVYxQ0pOKRH4CpOBCVyGqcz0lGglKZenk/edit)  

---

## 🎯 Executive Summary & Context

This handoff package contains the complete technical narrative, visual assets, speaker notes, and presentation slides for the keynote **"Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App"**. 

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
| **01** | **Title**: Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App | Cover Layout (DevFest Theme) | Set the tone: High-stakes banking engineering meet modern Jetpack Compose and cutting-edge autonomous AI. |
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
├── CONTEXT.md                                    # This complete master playbook & context guide (was HANDOFF.md)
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
1. Done (25 November 2026): the title is now the Final CFP title in the header and slide table of this file, on slide 1 of `SLIDES.md`, and in the header and opening script of `SPEAKER-NOTES.md`. Still open: remove "Core Banking" and the bank name from the rest of `SLIDES.md` and `SPEAKER-NOTES.md`. The old subtitle was removed from slide 1 and the header on 25 November 2026, and the slide 1 subtitle block (DevFest Indonesia, presenter line, team line) was removed too.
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

---

## 🎨 Canva Template Conversion (24 November 2026)

- Canva design: DevFest Slide Template (id DAHb0pxffkU), 67 slides, 1920 x 1080. Source: DEVFEST-SLIDE-TEMPLATE.pdf (kept until the owner is satisfied).
- Slides 1 to 49 are native, editable shapes. Slides 50 to 55 are settled and must not be changed. Slides 56 to 65 are device/render pictures; 66 logo library; 67 flags.
- Font: JetBrains Mono everywhere, on purpose (the PDF used another face).
- Arrows: thin shapes are stretched by Canva to an 8 px (line) or 14 px (head) minimum, so their paths are drawn inside those boxes. Verified straight on slides 40 to 47.
- Wordmark and GDG logo are the only pictures. GDG logo is at x 1417, y 894 on every full-card slide.
- Manual checks left: slide 16 annotation font, slide 45 "Bridge Caption" font, three missing captions on slide 44, section number weight.

Full description of the template: `DEVFEST-SLIDE-TEMPLATE.md`.

### Review against the PDF (24 November 2026)
- Full slide-by-slide review done. Slides 26, 27, 28, 37, 38, 44, 48, 49 were realigned to the PDF. Slides 39-43, 45-47, 56-65 already matched.
- Slides 50-55 are extras with no PDF page. They were not edited.
- Manual items left: slide 16 annotation font; slide 45 "Bridge Caption" font; slide 44 four new texts need JetBrains Mono and padding; section number weight.
- Open differences: see "Differences from the PDF (baseline)" in DEVFEST-SLIDE-TEMPLATE.md.

### Review follow-up (24 November 2026)
Slides 25 and 67 are now realigned to the PDF. Remaining differences and manual items are listed in DEVFEST-SLIDE-TEMPLATE.md under "Update (24 November 2026, later)".

## Update (24 November 2026, final numbering)

- The Color & Typography slide is now Canva slide 1, in the PDF position (PDF page 3 maps to Canva 2 onward). The former slides 1-48 are now 2-49. The divider pages (PDF pages 1 and 2) stay omitted on purpose. Slides 50-67 keep their numbers.
- Canva slide notes (template guidance, not `SPEAKER-NOTES.md`): the trailing number on each note equals its slide number. Slides 50-55 were not touched. Slides 56-65 have no notes.
- Fixed to match the PDF: slide 1 logo (picture captured from the PDF, fitted), slide 66 Google logo sheet (picture captured from the PDF), slide 45 captions (formerly 44), slide 26 collage (formerly 25), slide 67 title text.
- Still different from the PDF, by agreement or pending a manual step:
  - Font is JetBrains Mono everywhere (agreed). Subhead size risk accepted.
  - Photos are pink "Right click and replace image" placeholders (agreed).
  - Slide 67 page background is #f0f0f0; the PDF is white (manual step).
  - Fixed by hand in Canva (24 November 2026): slide 17 sub-bullets (smaller size, 1.5 spacing), and all text that had the default font (slide 45 captions, slide 46 "Bridge Caption") now uses JetBrains Mono through Canva's "Change all" font swap.
  - Section numbers (01-05, slides 6-10): the PDF uses a very thin weight. The JetBrains Mono in this Canva design offers only Regular, Medium, Bold and ExtraBold, so the numbers stay Regular. Accepted difference.

Update (24 November 2026, full 67-slide pass against the PDF):
- Slide 67: flag grid resized to match the PDF and swapped to a high-resolution picture. Background is white. Exports look slightly softer than the editor at 100% zoom (accepted).
- Slide 17: pink annotation labels now 24px bold, centred.
- Slide 29 (presenter number slide, PDF page 36): "Use more than" and "Of this number slide" set to 61px dark text, "50%" set to 278px, positions matched to the PDF.
- Full pass result: all other structural slides match the PDF layout. Remaining differences are the agreed ones (JetBrains Mono, pink image placeholders, Regular section numbers on slides 6-10).
- Known open difference: slides 29 and similar presenter slides use the stacked GDG logo, the PDF shows the horizontal one. Slide 6 title and subhead look smaller than the PDF (JetBrains Mono is wider; subhead size accepted).
- Second review (24 November 2026): slide 66 now has a white backdrop with no card, title top-left and logo sheet resized to the PDF (the white backdrop is a full-page rectangle, not the page background). Slide 28 picture placeholder is now the rounded inset frame from the PDF and the quote is 60px, repositioned.
- Still different from the PDF: some titles/subheads (not chart text, which is now at PDF size) are smaller than the PDF because JetBrains Mono is wider; slide 2 title line spacing is looser; slide 42 arrow directions not checked at full size; horizontal GDG logo on presenter slides 28-29.
- Third pass (24 November 2026): slide 2 title line height tightened to 1.25. Slides 28 and 29 now use the horizontal GDG logo cropped from the PDF (PDF page 36). Slide 42 arrow directions checked and correct. Chart label sizes on slides 42-49 checked in the Canva editor and match the PDF closely (an earlier low-resolution export had made them look smaller).
- Still open: slide 17 main bullets have even spacing, the PDF has extra space between bullets (the Canva tools cannot set space after a paragraph; needs the desktop app). Titles and subheads on the section slides wrap differently because JetBrains Mono is wider.
- Correction (24 November 2026): slides 28 and 29 use the same GDG logo image as slide 1 (same size and position), not a cropped copy from the PDF.

## Connector / elbow line audit (slides 41-49)
- Slide 49: 8 connector lines shortened so each stops at its card edge and at the arrow band (they ran into the cards because the text boxes are smaller than the card shapes).
- Slides 41-48 checked in full-size exports: every line starts or ends at a card edge or in the gap between cards. No line crosses a card, label or text. Slide 48 crossing lines are intentional (same as PDF) and stay clear of the Short Label boxes. Slide 46 elbows run in the gaps between rows/columns.
- No other slides have connector lines.

## Section slide title wrapping (slides 6-10)
- Title line breaks now match the PDF on all five section slides. Font size unchanged.
- Slides 7, 8, 9: title box made NARROWER (1090 -> 900, 900, 950 px) because JetBrains Mono fit more words per line than the PDF's setup, not fewer. Slides 6 and 10 already matched.
- Subheads already matched the PDF.

## Slide 66 background (24 November 2026)
- Done in the Canva desktop app: the full-page white rectangle is deleted and the page background is now white (real page background). The earlier workaround is gone.

## Slide 17 bullet spacing (24 November 2026)
- Checked in the Canva desktop app: the text Spacing panel and "More settings" only have letter spacing and line spacing. There is NO paragraph ("space after") control.
- PDF: line pitch 92 px inside a bullet, 119 px between bullets. Canva: one even line spacing (2.0 x 50 px = 100 px). Cannot match both. Left unchanged. Accepted difference.

## Slide 17 bullet spacing: workaround done (24 November 2026)
- Canva has no paragraph "space after". Workaround: main bullets use line spacing 1.84 (92 px, same as PDF inside a bullet). A thin empty non-bullet line (line spacing 0.55, about 27 px) sits between main bullets. Gap between bullets is now about 119 px, as in the PDF.
- Text is unchanged. When editing slide 17, keep the three empty spacer lines: do not delete them, do not type in them. Sub bullets unchanged (1.5).
- This replaces the earlier "accepted difference" note for slide 17.

## Chart text size in Canva PDF export (24 November 2026)
- Exported Canva slides 42, 43, 45, 46 as PDF and compared per-character word widths with the original PDF (pages 50, 51, 53, 54).
- Result: chart text sizes match within about 5% (titles about 31 px/char vs 33; labels about 19.8 vs 19.6). No shrinking in the export, so the earlier concern is not reproduced.
- Only difference found: slide 43 "Short Label" text was about 8% smaller per character (25.2 vs 27.5 px). Fixed later, see "Chart text now at PDF size".

## Slide 17 bullet spacing: final alignment (24 November 2026)
- Measured Canva export vs PDF page 22 text-row positions. Main bullet pitch already matched (118/92/119/119 px) but the whole box sat about 18 px too high, and sub-bullet pitch was 48 px vs 64 px in the PDF.
- Fix: text box top 160 to 178; sub-bullets (both lines) line spacing 1.5 to 2.0 in the desktop app.
- Result: main bullets within about 5 px of the PDF, sub-bullets pitch 64 px (equal), gap from last main bullet to first sub-bullet about 7 px short. Remaining difference accepted.
- Not matched (Canva list indent): bullet-to-text gap is narrower than the PDF (about 32 px vs 67 px main, 24 vs 60 sub).
- Follow-up (24 November 2026): added a fourth spacer paragraph (non-bullet, font 10, line spacing 0.5) between "Bullets should have 1.5 line spacing" and the sub-bullets. Now every text row on slide 17 sits a consistent 4-5 px from the PDF. Keep all four spacer lines. Bullet-to-text indent gap cannot be changed: Canva has no list indent control (checked Advanced settings).

## Full 67-slide pass vs PDF (24 November 2026)
- Exported Canva as one PDF and compared every slide with its PDF page (contact sheets).
- Slides 1-39 and 56-67: match the PDF apart from agreed differences (JetBrains Mono, pink photo placeholders).
- Chart slides 41-49: arrowheads are about half the size of the PDF (Canva 9x14 px vs PDF about 19x27 px) and stop about 4 px short of the box edge. Fix pattern: resize arrowhead shape to 19x27 and position so the tip touches the target box (down arrow: top = box top - 27, left = centre x - 9.5). Done on slide 43 only. Still to do: slides 41, 42, 44, 45, 46, 47, 48, 49.
- Chart text smaller than the PDF: no longer an accepted difference. Reversed, see "Chart text now at PDF size" below.

## Chart arrowheads: fixed to PDF size (done)
Arrowheads on chart slides now match the PDF size (about 19x27 px for down/up, 26x27 for left/right, about 2x for the diagonal ones on slide 48), tips kept on the target.
- Fixed and committed: slides 41, 42, 43, 45, 46, 48.
- Slides 44, 47, 49 have no arrowheads (49 is one big arrow shape), so nothing to change.
- Recipe: resize to the PDF size, then reposition so the tip stays on the target box edge. Connector lines are separate 3 px rectangles and were left unchanged.

## Chart text now at PDF size (done, 24 November 2026)

- Slides 41-49 chart and label text raised to the PDF sizes (PDF pt x 2.6667): titles 67 px, captions 59 / 40 px, column and group labels 37 px, "Short Label" 40 px (slide 43: 56 px), steps and nodes 40 px, "Bridge Caption" 27 px, "No" 35 px, years 53 px, slide 41 note 16 px.
- Text shapes were widened about their centre (left aligned captions widen to the right) so the wider JetBrains Mono text does not wrap or leave its box. Box and arrow positions were not changed. Thumbnails of each slide checked: no overflow.

## Slide 48 arrowheads and section titles (25 November 2026)

- Slide 48: the six diagonal arrowheads were moved about 5 px along their lines toward the tips, to close the tip gap to the PDF (checked in the thumbnail, no other change).
- Section slides 6-14: titles stay 80 px and subheads 32 px (PDF is about 96 px and 43 px). The 5-line titles would overflow their box at 96 px in JetBrains Mono, and the same title must look the same on every section slide, so this stays an accepted difference.

## Full review against the PDF (25 November 2026)

- Exported Canva as PDF and compared every slide with its PDF page (contact sheets plus text matching). Layouts, positions, colours, arrows and the chart/label sizes match, apart from the agreed differences.
- Slide 43: title was 52 px, now 67 px like the other chart slides (box widened to 740 px).
- New slide 28: the PDF has two presenter quote slides (page 34 full-bleed image, page 35 rounded image) and Canva only had the rounded one. Slide 28 is now the full-bleed version (PDF page 34, made by duplicating the old slide 28 and changing the image shape). The rounded version moved to slide 29. Every slide from the old 29 onward moved up by one: the deck now has 68 slides.
- (Superseded on 25 November 2026: speaker-note numbers are now correct on every slide.)
- PDF pages 33 (half screen speaker text), 19, 4, 18, 58 and 69 are instruction or divider pages and stay omitted.

## Slide 17 bullet gap fixed (25 November 2026)
- Spacer paragraph before the sub-bullets raised from 10 pt to 20 pt in the Canva desktop app.
- Export check: sub-bullet rows now at 749.5 / 813.5 px; PDF has 749 / 813.3. Slide 17 is no longer an accepted difference.

## Speaker-note numbers fixed (25 November 2026)
- Notes in Canva now end with the slide's own number on every slide (slides 29–56, 67, 68 renumbered, including the extras 51–56 at the user's request).
- SLIDES.md and SPEAKER-NOTES.md were not touched.

## PDF-to-Canva page map (25 November 2026)
- PDF has 71 pages. Nine are not in Canva: 1 (directions), 2, 4, 18, 33, 48, 58, 69 (dividers) and 19 (instruction). Page 48 ("Charts" divider) was missing from the earlier list of omissions.
- 71 - 9 = 62 PDF pages map to 62 Canva slides: PDF 3 -> 1, 5-8 -> 2-5, 9-17 -> 6-14, 20-32 -> 15-27, 34-47 -> 28-41, 49-57 -> 42-50, 59-68 -> 57-66, 70-71 -> 67-68.
- Canva slides 51-56 are the 6 extras (old device-frame slides). 62 + 6 = 68. No gap.

## Guide pages added to Canva (25 November 2026, user's request)
- User reversed the earlier agreement: PDF page 1 (Directions for use), 19 (Full screen slides) and 33 (Half screen speaker) are now in Canva as pink guide slides (bg #fce8e6, text #d93025, JetBrains Mono).
- Canva order: slide 1 Directions, slide 16 Full screen slides, slide 30 Half screen speaker. Canva now has 71 slides.
- Speaker notes renumbered for all slides (notes end with the slide's own number). Old slide numbers in this file before this section are now +1 (slides 2-15), +2 (16-29 old 15-27), +3 (after the new slide 30).
- Differences from PDF: heading on slide 30 is not bold (one text block); slide 1 NOTE: is not bold; the "Keep text above this line:" label and red line on PDF page 1 were not added; the dog photo on slide 30 is the usual pink "Right click and replace image" box.
- Still omitted: the six divider pages 2, 4, 18, 48, 58, 69.
- New map: PDF 1->1, 3->2, 5-17->3-15, 19->16, 20-32->17-29, 33->30, 34-47->31-44, 49-57->45-53, 59-68->60-69, 70-71->70-71. Extras are Canva 54-59.

## Current Canva state (25 November 2026, final)
- Canva has 71 slides. Slide numbers in sections above this one are historical. Use the PDF-to-Canva map in the previous section and DEVFEST-SLIDE-TEMPLATE.md, which was rewritten to the current numbering.
- All speaker notes were read back: every note ends with its own slide number (slides 1-59, 70, 71; slides 60-69 are the Google device pictures and have no notes, as before).
- DEVFEST-SLIDE-TEMPLATE.md synced: slide count, inventory, arrow slide numbers, PDF map and differences list. SLIDES.md and SPEAKER-NOTES.md were not touched.

## Source PDF removed (25 November 2026)
- The user deleted DEVFEST-SLIDE-TEMPLATE.pdf. Canva (71 slides) is now the only reference for the template. Mentions of the PDF in the sections above are historical.
