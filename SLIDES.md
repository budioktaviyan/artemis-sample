---
marp: true
theme: default
paginate: true
size: 16:9
style: |
  section {
    background-color: #100808;
    color: #f6f6f6;
    font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
    padding: 40px 60px;
  }
  h1 {
    color: #ffffff;
    font-size: 2.2em;
    margin-bottom: 0.2em;
  }
  h2 {
    color: #ffffff;
    font-size: 1.6em;
    border-bottom: 2px solid #780000;
    padding-bottom: 8px;
    margin-top: 0;
  }
  h3 {
    color: #fec300;
    font-size: 1.2em;
  }
  p, li {
    font-size: 0.95em;
    line-height: 1.5;
    color: #f6f6f6;
  }
  code {
    background-color: #180c0c;
    color: #f98f4a;
    padding: 2px 6px;
    border-radius: 4px;
    font-family: "JetBrains Mono", "Fira Code", monospace;
  }
  pre {
    background-color: #180c0c;
    border: 1px solid #4d1a1a;
    border-radius: 8px;
    font-size: 0.72em;
  }
  .highlight {
    color: #fec300;
    font-weight: bold;
  }
  .tag {
    display: inline-block;
    padding: 4px 10px;
    border-radius: 12px;
    font-size: 0.75em;
    font-weight: 600;
    margin-right: 6px;
  }
  .tag-cimb { background-color: #de0000; color: white; }
  .tag-compose { background-color: #241212; border: 1px solid #780000; color: #fec300; }
  .tag-ai { background-color: #780000; color: white; }
  .grid-2 {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 24px;
  }
  .grid-4 {
    display: grid;
    grid-template-columns: 1fr 1fr 1fr 1fr;
    gap: 16px;
  }
  .card {
    background: #1f1414;
    border: 1px solid #3d2020;
    border-radius: 8px;
    padding: 16px 20px;
    text-align: left;
  }
  .lead-slide {
    background-color: #160404;
    text-align: center;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
  }
  footer {
    font-size: 0.7em;
    color: #fec300;
    background-color: #241212;
    border: 1px solid #780000;
    border-radius: 4px;
    padding: 4px 12px;
    text-align: left;
  }
---

<!-- Slide 1: Title -->
<!-- _class: lead-slide -->
# Modernizing Core Banking UI at Scale
### Jetpack Compose UI Modernization & Google Artemis Autonomous Visual Parity

<br/>

**DevFest Indonesia**
Presented by **Android Developer Expert**
*CIMB Niaga OCTO Mobile Engineering Team*

<br/>

<span class="tag tag-cimb">OCTO Mobile</span>
<span class="tag tag-compose">Jetpack Compose</span>
<span class="tag tag-ai">Google Artemis AI</span>

---

<!-- Slide 2: Setting the Stage: The Enterprise Scale & Legacy XML Bottlenecks -->
## Setting the Stage: The Enterprise Scale & Legacy XML Bottlenecks

<div class="grid-2">
<div class="card">

### The Core Banking Reality
* **Multi-million active users** across consumer `[OMO]` and Islamic banking `[SYA]`.
* **Massive transaction traffic:** QRIS Tap via NFC, BI-FAST, Transfers, & e-Wallets.
* **Stability is Feature #1:** Zero downtime and zero visual regression tolerance.
* **18+ GB RAM Gradle monorepo** with strict banking security compliance.
</div>

<div class="card">

### Legacy XML Layout Bottlenecks
* **Deep Nested Hierarchies:** 5–8 levels of `LinearLayout` & `RelativeLayout`.
* **Inflation Latency:** Severe render lag and overdraw on older consumer devices.
* **Brittle Styling:** 500+ scattered XML styles and color attributes.
* **Imperative Mutation:** Manual `visibility` & `setText` causing UI flickering.
</div>
</div>

<footer>💡 In core banking UI, moving fast without automated visual parity is not an option. Stability is trust.</footer>

---

<!-- Slide 3: Act 1: The UI Migration Paradox & OctoInk North Star -->
## Act 1: The UI Migration Paradox & OctoInk North Star

<div class="grid-2">
<div class="card">

### The Migration Paradox
* **What Developers Want:** Declarative Compose UI, instant previews, & reusable tokens.
* **What the Bank Needs:** 100% visual parity, zero transaction bugs, & brand compliance.
* **The Dilemma:** How to modernize 500+ screens at speed without layout regressions?
* **The Answer:** Single Source of Truth design system + deterministic AI execution.
</div>

<div class="card">

### CIMB Niaga OctoInk Design System
* **Centralized Design Tokens:** `OctoColor` (Maroon, Yellow, Grey), `OctoSize`, `OctoTypography`.
* **Atomic Component Library:**
  * **Atoms (31):** `OctoButton`, `OctoText`, `OctoRadio`, `OctoIcon`.
  * **Molecules (59):** `AccountSelector`, `AmountInput`, `TransactionCard`, `InformationBox`.
* **Pure Declarative Slots:** Eliminates overdraw with a flat 1-level render tree.
</div>
</div>

<footer>💡 Design tokens and atomic components turn UI migration into predictable, standardized lego-block assembly.</footer>

---

<!-- Slide 4: Act 1: UI Architecture Guardrails: Stateless & Multi-Preview -->
## UI Architecture Guardrails: Stateless & Multi-Preview

<div class="grid-2">
<div class="card">

### 1. The Stateless UI Standard
* **Pure UI Function:** Screen content takes immutable UI state and action callbacks only.
* **Zero ViewModel Coupling:** Render composable has zero framework or ViewModel dependencies.
* **Instant Previewability:** Can be previewed in Android Studio in <1 second with mock data.
* **QA Automation Tags:** Strict QA `automationTestTag` attached to all interactive molecules for automated Artemis locators.
</div>

<div class="card">

### Comprehensive Multi-Preview Matrix

```kotlin
// Comprehensive Multi-Preview Matrix
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = UI_MODE_NIGHT_YES)
@Preview(name = "Large Font (1.5x)", fontScale = 1.5f)
@Composable
private fun TransferContentPreview(
    @PreviewParameter(TransferStateProvider::class)
    state: TransferUiState
) {
    OctoTheme {
        TransferOwnAccountContent(
            uiState = state,
            onEvent = {}
        )
    }
}
```
</div>
</div>

<footer>💡 Stateless composables allow UI designers and engineers to verify light/dark themes and font scaling before runtime.</footer>

---

<!-- Slide 5: Act 2: Why Raw Prompts Fail & The Power of Executable Skills -->
## Act 2: Why Raw Prompts Fail & The Power of Executable Skills

<div class="grid-2">
<div class="card">

### Why Raw LLM Prompts Fail
* **Generic Model Hallucinations:** Invents unapproved Material3 widgets (`androidx.compose.material3.Button`).
* **Ignores Brand Tokens:** Generates arbitrary colors and misses OctoInk typography & spacing.
* **Misses Edge-to-Edge:** Omits system bar padding & IME keyboard insets.
* **Fragile Output:** Fails visual parity and requires tedious manual engineer rewrites.
</div>

<div class="card">

### Anatomy of an Executable Skill (`SKILL.md`)
* **SOP Embedded in Git:** Machine-readable runbooks located in `.agents/skills/`.
* **Grounded via SSoT:** Fed directly from `core-ui-reference.json` (31 Atoms, 59 Molecules).
* **Deterministic Checklists:** Step-by-step verification gates before editing code.
* **Anti-Hallucination Guardrails:** Strict rules against unapproved widgets & global builds.
</div>
</div>

<footer>💡 We treat AI not as a magic chat assistant, but as a compiler driven by structured design system specifications.</footer>

---

<!-- Slide 6: Act 2: The 11-Step XML-to-Compose Migration Flow -->
## The 11-Step XML-to-Compose Migration Flow

<div class="grid-4">
<div class="card">

#### 1. Audit & Map
* Step 1: Scan XML tree & deps
* Step 2: Map colors to `OctoColor`
* Step 3: Map dimensions to `OctoSize`
</div>

<div class="card">

#### 2. Component Scaffolding
* Step 4: Map typography
* Step 5: Replace with Octo Atoms
* Step 6: Assemble Molecules
</div>

<div class="card">

#### 3. Compose Screen
* Step 7: Create Scaffold & TopBar
* Step 8: Wire edge-to-edge insets
* Step 9: Add `automationTestTag`
</div>

<div class="card">

#### 4. Safety & Verify
* Step 10: Multi-Preview matrix
* Step 11: Remote Toggle bridge
* Validate visual parity
</div>
</div>

<br/>

```
XML Layout ──> Token Mapping ──> Octo Atoms/Molecules ──> Compose Screen ──> Multi-Preview ──> Remote Toggle
```

<footer>💡 Every layout follows this exact 11-step pipeline. No shortcuts, no deviations.</footer>

---

<!-- Slide 7: Act 3: Artemis Closed-Loop Agent: Perception to Action -->
## Act 3: Artemis Closed-Loop Agent: Perception to Action

<div class="grid-4">
<div class="card">

#### 1. Multimodal Perception
* Real-time XML UI hierarchy parsing + screenshot capture.
* Grounded element detection via OCR & Computer Vision.
* Zero reliance on brittle resource IDs or XPaths.
</div>

<div class="card">

#### 2. Closed-Loop Planning
* Deconstructs test journeys into living Markdown plans.
* Verifies checkpoints after each screen transition.
* Fast-action bursts defeat transient dialog timeouts.
</div>

<div class="card">

#### 3. Resilient Locating
* Core philosophy: **Dynamic-First, Coordinate-Fallback**.
* Matches semantically via text, OCR, & accessibility.
* Falls back to absolute coordinates if layout shifts.
</div>

<div class="card">

#### 4. Verification & Audit
* Safety Net intercepts invalid actions & logs incidents.
* Independent Checker verifies exit criteria against goals.
* Generates deterministic test scripts without LLM lag.
</div>
</div>

<footer>💡 Artemis closes the loop between AI UI generation and physical device verification with zero manual test script authoring.</footer>

---

<!-- Slide 8: Act 4: Hero Case Study #1 — OCTO Widget (Built ~90% by AI) -->
## Act 4: Hero Case Study #1 — OCTO Widget (Built ~90% by AI)

<div class="grid-2">
<div>

<div class="card">

### What is OCTO Widget & Why AI Built It
* **Android Home Screen Widget:** Powered by **Jetpack Glance 1.1.1**, translating Compose into system `RemoteViews`.
* **1-Tap Banking Shortcuts:** Instant access to QRIS Tap (NFC), transfers, & bill pay without opening app.
* **In-App Compose Customizer:** 600+ lines of pure Compose (`HomeWidgetSettingsScreen.kt`) with OctoInk tokens.
* **AI Bug Workaround:** Prerendered vector drawables to in-memory bitmaps to bypass Android 16 clip-path crash.
* **Turnaround Velocity:** Delivered in **2 days** vs 2-3 weeks manual development.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center; gap: 16px;">

<div>
  <div style="font-size: 11pt; color: #888; margin-bottom: 4px;">5x2 Multi-Widget Bar (Launcher Preview)</div>
  <img src="assets/octo_widget_5x2.png" alt="OCTO 5x2 Multi-Widget Bar" style="width: 320px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />
</div>

<div>
  <div style="font-size: 11pt; color: #888; margin-bottom: 4px;">2x2 Compact Tile (Instant Shortcut)</div>
  <img src="assets/octo_widget_2x2.png" alt="OCTO 2x2 Single Widget Tile" style="width: 120px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />
</div>

</div>
</div>

<footer>💡 From Glance AppWidget to 600-line Compose Settings Screen: AI built production UI end-to-end in 2 days.</footer>

---

<!-- Slide 9: Act 4: Hero Case Study #2 — Transfer Own Account UI -->
## Hero Case Study #2 — Transfer Own Account UI

<div class="grid-2">
<div>

<div class="card">

### Legacy XML Nightmare vs Compose Target
* **Monolithic Legacy Layout:** 800+ lines of nested `ConstraintLayout` and `LinearLayout`.
* **View Flickering:** Imperative visibility toggles causing view redraw latency.
* **Modern Compose Target:** Unified declarative layout using OctoInk tokens.
* **Atomic Composition:** Source of Fund carousel + reusable `AmountInputField`.
* **100% Device Parity:** Verified on physical devices using Google Artemis.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; color: #888; margin-bottom: 4px;">Transfer Own Account Screen (Verified on Pixel 8)</div>
<img src="assets/compose_own_account_fixed.png" alt="Transfer Own Account Target Screen" style="height: 330px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 In banking, impossible UI states must be mathematically prevented by declarative UI component boundaries.</footer>

---

<!-- Slide 10: Act 4: Feature Modular UI Migration Blueprint -->
## Feature Modular UI Migration Blueprint

<div class="grid-2">
<div>

<div class="card">

### Executed Modular Migration (Rekomendasi A)
* **Part 1: Baseline Safety Net di `:app`** (`073ec97`)
  24 legacy isolation files (`Old*`), remote toggle preferences, characterization tests.
* **Part 2: Modul Baru + Form Compose UI** (`318f627`)
  Created `:feature:transfer:own-account`, pure Compose UI, 74/74 unit tests passed.
* **Part 3: Integrasi & Route Switch di `:app`** (`75a58f8`)
  Wired shared Source of Fund launcher, router toggle check, zero legacy breakage.
* **Part 4: Summary & Receipt di Modul Baru** (`ab2d85d`)
  Full 3-screen transaction journey rebased cleanly on latest `development` (`d418d22`).
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<img src="assets/feature_migration_flow.png" alt="Rekomendasi A Migration Blueprint" style="height: 330px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 Rekomendasi A [Modular Sejak Part 2] fully executed & rebased on development: 74/74 unit tests pass, zero legacy regression.</footer>

---

<!-- Slide 11: Act 4: Transfer Own Account: Multi-State UI Previews -->
## Transfer Own Account: Multi-State UI Previews

<div class="grid-2">
<div class="card">

### Pure Stateless UI Rendering
* Receives immutable `TransferUiState` and emits user actions.
* Zero framework dependencies inside the rendering composable.
* Seamlessly handles complex banking UI states:
  * Source of Fund carousel with balance indicator.
  * Dynamic fee & note disclosure accordion.
  * Biometric confirmation bottom sheet.
* Strict `automationTestTag` on every atom for Artemis.
</div>

<div class="card">

### Exhaustive Preview Verification Matrix
* **Empty State:** Initial screen without selected account.
* **Active Input State:** Valid account selected, amount formatted.
* **Insufficient Balance:** Error state displaying red OctoInk alert banner.
* **Biometric Confirmation:** Bottom sheet overlay preview.
* **Dark Theme & Accessibility:** High-contrast 1.5x font preview.
* **Instant Verification:** Validated in IDE without launching app.
</div>
</div>

<footer>💡 Multi-state previews allow instantaneous visual validation of every edge case before building the APK.</footer>

---

<!-- Slide 12: Act 5: Tool 1: Compose Designer Web -->
## Tool 1: Compose Designer Web (Living Storybook & AI Playground)

<div class="grid-2">
<div>

<div class="card">

### Why We Built It (The 3 Core Reasons)
1. **Eliminate 20-Minute Gradle Monorepo Build Overhead:**
   * Android Studio preview in a massive monorepo takes forever and eats 18+ GB RAM.
   * Compose Designer Web runs in any browser in **<1 second** with zero Gradle overhead.
2. **Zero-Setup Cross-Functional Collaboration:**
   * UI/UX designers and PMs can inspect and interact with 90+ `OctoInk` components directly on Firebase Hosting without installing Android Studio.
3. **Single Grounding Source for AI Coding Agents:**
   * Automatically extracts `core-ui-reference.json` directly from `:core:ui`. AI never hallucinates unapproved widgets.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; color: #888; margin-bottom: 4px;">Live Compose Designer Web (Firebase Hosting)</div>
<img src="assets/compose_designer_web.png" alt="OCTO Compose Designer Web Platform" style="height: 330px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 Deployed to Firebase Hosting (`rnd-omo-compose-designer.web.app`): design tokens, live previews, and AI playground in one place.</footer>

---

<!-- Slide 13: Act 5: Tool 2: Remote Toggle Architecture -->
## Tool 2: Remote Toggle (Zero-Risk UI Rollout)

<div class="grid-2">
<div>

```kotlin
// Runtime UI Switch Implementation
@Composable
fun TransferEntryRoute(isComposeEnabled: Boolean) {
    if (isComposeEnabled) {
        // Modern Compose Screen
        TransferOwnAccountScreen()
    } else {
        // Legacy XML View Bridge
        AndroidViewBinding(FragmentTransferBinding::inflate)
    }
}
```

<div class="card">

### Zero-Downtime Guarantee
* **Instant Cloud Rollback:** Revert to legacy XML in milliseconds via Remote Config if issues arise.
* **A/B Canary Rollout:** Ship to 5% -> 25% -> 100% of user traffic safely.
* **Debug Tools Toggle:** QA & Artemis toggle between XML and Compose on device at runtime.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; color: #888; margin-bottom: 4px;">In-App Debug Tools (Toggle Compose vs XML)</div>
<img src="assets/debug_tools_toggle_enabled.png" alt="Debug Tools Toggle Enabled" style="height: 330px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 In financial services, shipping behind remote toggles turns risky migrations into controlled canary rollouts.</footer>

---

<!-- Slide 14: Act 5: Tool 3: Google Artemis — Autonomous Multimodal Agent -->
## Tool 3: Google Artemis (Autonomous Multimodal Android Agent)

<div class="grid-2">
<div>

<div class="card">

### Multimodal Android Agent Architecture
* **Dual Execution Engines:**
  * **Artemis Flash:** Reactive single-turn runner for rapid UI taps, text entry, & transient dialog handling.
  * **Artemis Pro:** Graph-driven multi-agent orchestration for deep exploration & verification.
* **3-Tier Multi-Provider Fallback:**
  * **Tier 1 (Primary):** Google Gemini 3.5/2.5 Flash for high-speed multimodal vision.
  * **Tier 2 (Failover):** OpenAI GPT-4o / GPT-4o-mini when API quota/rate limits trigger.
  * **Tier 3 (Local):** Antigravity In-Context Driver to guarantee zero run cancellation.
* **Real Device Testing:** Drives physical Android devices & emulators via ADB with zero code instrumentation.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; color: #888; margin-bottom: 4px;">Artemis Physical Device Verification (Transfer Summary)</div>
<img src="assets/side_by_side_summary_comparison_fixed.png" alt="Artemis Device Verification" style="height: 330px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 Artemis with 3-tier LLM fallback navigates, tests, and verifies real Android devices with zero test disruption.</footer>

---

<!-- Slide 15: Act 5: Deep Dive #1: Artemis Autonomous A/B Visual Parity Diff -->
## Deep Dive #1: Artemis Autonomous A/B Visual Parity Diff

<div class="grid-2">
<div>

<div class="card">

### Automated Parity Verification Pipeline
1. **Toggle OFF (Legacy XML Baseline):**
   * Artemis navigates to screen, captures screenshot & view hierarchy.
2. **Toggle ON (Modern Compose Target):**
   * Flips remote toggle, navigates to same state, captures Compose UI.
3. **Multimodal Visual Comparison:**
   * Aligns viewports and performs pixel-by-pixel differential analysis.
4. **Parity Heatmap Generation:**
   * Produces `diff_visual_heatmap.png` highlighting discrepancies in red.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center; gap: 12px;">

<div>
  <div style="font-size: 10pt; color: #888; margin-bottom: 2px;">Physical Device Comparison (XML vs Compose)</div>
  <img src="assets/side_by_side_own_account_final.png" alt="Side by Side Final Comparison" style="width: 320px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />
</div>

<div>
  <div style="font-size: 10pt; color: #888; margin-bottom: 2px;">Pixel-by-Pixel Differential Heatmap</div>
  <img src="assets/diff_visual_heatmap.png" alt="Visual Diff Heatmap" style="width: 320px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />
</div>

</div>
</div>

<footer>💡 Eliminates visual guesswork: layout alignment, typography, and padding verified pixel-by-pixel on physical devices.</footer>

---

<!-- Slide 16: Act 5: Deep Dive #2: Artemis E2E Flow Verification & Reporting -->
## Deep Dive #2: Artemis E2E Flow Verification & Reporting

<div class="grid-2">
<div>

<div class="card">

### E2E Transaction Flow Verification Checklist
* **Form Screen:** SoF (`••••7600`), DoF (`••••5100`), Promo Carousel, Input `IDR 50.000`, Continue CTA.
* **Summary Screen:** Amount Card `IDR 50,000.00`, recipient Alberto Gilberto, compact `SummarySofCard` (64dp).
* **Receipt Screen:** Status `Successful!`, jagged ticket-edge card, OCTO branding, transaction ID `000000842167`.
* **Autonomous Report:** Emits `e2e_verification_report_own_account.md` with 100% pass across all 3 screens.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; color: #888; margin-bottom: 4px;">Artemis Runtime Verification on Pixel 10 Pro XL (3-Screen Journey)</div>
<img src="assets/artemis_e2e_verified_journey.png" alt="Artemis E2E Verified Journey" style="height: 330px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 Artemis autonomously navigates the full 3-screen transaction flow on live devices, verifying state, inputs, and receipts.</footer>

---

<!-- Slide 17: Act 6: The Results: Enterprise Engineering Impact -->
## Act 6: The Results: Enterprise Engineering Impact

<div class="grid-2">
<div>

<div class="card">

### Velocity, Quality, & Practical Advice
* **70% Reduction** in screen migration turnaround time with zero boilerplate.
* **Zero Production Incidents** across initial pilot releases with 100% token compliance.
* **Visual Parity Guarantee:** 99.4%+ mathematical match verified by Artemis.
* **Practical Advice for Teams:**
  1. Start with Design Tokens, not complex screens (build Atoms & Molecules first).
  2. Codify SOPs into machine-readable Executable Skills (`SKILL.md`) in Git.
  3. Deploy living storybooks in Web (Kotlin/Wasm) for instant browser sign-offs.
  4. Deploy Artemis for automated real-device A/B visual parity heatmaps.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; color: #888; margin-bottom: 4px;">Receipt Screen Parity Verification (Transfer Complete)</div>
<img src="assets/side_by_side_receipt_comparison.png" alt="Receipt Screen Parity Comparison" style="height: 330px; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.4);" />

</div>
</div>

<footer>💡 AI didn't replace our developers — it eliminated the mechanical toil so they could focus on banking architecture.</footer>

---

<!-- Slide 18: Q&A & Thank You -->
<!-- _class: lead-slide -->
# Thank You!
### Key Takeaways & Discussion

<br/>

<div class="card" style="text-align: center; max-width: 650px;">

**Three Pillars of Modern Core Banking UI Modernization:**
1. **Design Tokens Ground the AI:** SSoT in `core-ui-reference.json` stops hallucinations.
2. **Executable Skills Standardize Workflows:** Deterministic 11-step XML-to-Compose runbooks.
3. **Google Artemis Guarantees Parity:** Autonomous multimodal testing on physical devices.

<br/>

**CIMB Niaga OCTO Mobile Engineering Team** &nbsp;•&nbsp; DevFest Indonesia
</div>

<br/>

<span class="highlight">Connect on LinkedIn</span> &nbsp;•&nbsp; `github.com/cimb-niaga` &nbsp;•&nbsp; `octo-mobile`
