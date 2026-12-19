---
marp: true
theme: default
paginate: true
size: 16:9
style: |
  /* DevFest slide template look. Tokens: DESIGN.md. Canva: DEVFEST-SLIDE-TEMPLATE.md */
  section {
    background: url("data:image/svg+xml,%3Csvg%20xmlns=%22http://www.w3.org/2000/svg%22%20viewBox=%220%200%201280%20720%22%3E%3Crect%20x=%2252%22%20y=%2254%22%20width=%221176%22%20height=%22612%22%20rx=%2243%22%20fill=%22%23ffffff%22%20stroke=%22%231e1e1e%22%20stroke-width=%223%22/%3E%3C/svg%3E") center / 100% 100% no-repeat, #f0f0f0;
    color: #1e1e1e;
    font-family: "JetBrains Mono", "Fira Code", Menlo, Consolas, monospace;
    padding: 76px 96px 118px 96px;
    justify-content: flex-start !important;
    align-content: flex-start !important;
    display: block !important;
  }
  section::after {
    font-size: 0.5em;
    color: #a7a9ac;
    right: 80px; bottom: 62px;
  }
  h1 { color: #1e1e1e; font-size: 1.7em; line-height: 1.15; margin: 0 0 0.3em 0; font-weight: 700; }
  h2 { color: #1e1e1e; font-size: 1.15em; line-height: 1.2; margin: 0 0 0.5em 0; font-weight: 700; border: 0; }
  h3 { color: #780000; font-size: 0.8em; margin: 0 0 0.3em 0; font-weight: 700; }
  h4 { color: #1e1e1e; font-size: 0.75em; margin: 0 0 0.2em 0; font-weight: 700; }
  p, li { font-size: 0.62em; line-height: 1.4; color: #1e1e1e; }
  li { margin-bottom: 0.2em; }
  code {
    background-color: #f0f0f0; color: #780000;
    padding: 1px 5px; border-radius: 6px;
    font-family: "JetBrains Mono", Menlo, monospace; font-size: 0.95em;
  }
  pre {
    background-color: #1e1e1e; border-radius: 14px; font-size: 0.44em; padding: 10px 14px;
  }
  pre code { background: none; color: #f6f6f6; }
  pre code span { color: #f6f6f6 !important; }
  pre code .hljs-comment { color: #a7a9ac !important; }
  pre code .hljs-keyword, pre code .hljs-meta { color: #fec300 !important; }
  .highlight { color: #780000; font-weight: bold; }
  .tag {
    display: inline-block; padding: 3px 12px; border-radius: 999px;
    border: 2px solid #1e1e1e; font-size: 0.5em; font-weight: 700; margin-right: 6px;
  }
  .tag-compose { background-color: #ccf6c5; color: #1e1e1e; }
  .tag-ai { background-color: #c3ecf6; color: #1e1e1e; }
  .grid-2 { display: grid; grid-template-columns: 1fr 1fr; gap: 24px; align-items: center; }
  .grid-3 { display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 16px; }
  .grid-4 { display: grid; grid-template-columns: 1fr 1fr 1fr 1fr; gap: 14px; }
  .card {
    background: #f0f0f0; border: 3px solid #1e1e1e; border-radius: 18px;
    padding: 12px 18px; text-align: left;
  }
  .card p, .card li { font-size: 0.58em; }
  .grid-4 .card:nth-child(1), .grid-3 .card:nth-child(1) { background: #c3ecf6; }
  .grid-4 .card:nth-child(2), .grid-3 .card:nth-child(2) { background: #ccf6c5; }
  .grid-4 .card:nth-child(3), .grid-3 .card:nth-child(3) { background: #ffe7a5; }
  .grid-4 .card:nth-child(4) { background: #f8d8d8; }
  .kicker {
    display: inline-block; font-size: 0.45em; font-weight: 700; letter-spacing: 0.04em;
    border: 2px solid #1e1e1e; border-radius: 999px; padding: 2px 14px; margin: 0 0 10px 0;
    background: #f0f0f0;
  }
  .kicker.red { background: #f8d8d8; }
  .kicker.blue { background: #c3ecf6; }
  .kicker.green { background: #ccf6c5; }
  .kicker.yellow { background: #ffe7a5; }
  .kicker.dark { background: #1e1e1e; color: #ffffff; }
  .frame {
    background: #ffffff; border: 3px solid #1e1e1e; border-radius: 22px;
    display: flex; align-items: center; justify-content: center; overflow: hidden;
  }
  .frame img { display: block; }
  .frame.blend { background: transparent; border: 0; border-radius: 0; overflow: visible; }
  .cap { font-size: 0.42em; color: #6b6b6b; margin: 6px 0 0 0; text-align: center; line-height: 1.3; }
  section.title-slide { padding: 0; background: url("data:image/svg+xml,%3Csvg%20xmlns=%22http://www.w3.org/2000/svg%22%20viewBox=%220%200%201280%20720%22%3E%3Crect%20x=%2252%22%20y=%2254%22%20width=%221176%22%20height=%22612%22%20rx=%2243%22%20fill=%22%23ffffff%22%20stroke=%22%231e1e1e%22%20stroke-width=%223%22/%3E%3C/svg%3E") center / 100% 100% no-repeat, #f0f0f0; }
  .title-grid { display: grid; grid-template-columns: 1.2fr 1fr; gap: 0; height: 100%; }
  .title-left { padding: 78px 20px 70px 100px; display: flex; flex-direction: column; justify-content: center; }
  .title-right { padding: 96px 100px 96px 20px; display: flex; align-items: center; }
  .title-right .frame { width: 100%; height: 100%; }
  section.title-slide h1 { font-size: 1.3em; }
  .pill {
    display: inline-block; border: 3px solid #1e1e1e; border-radius: 999px;
    padding: 3px 16px; font-size: 0.5em; font-weight: 700; background: #ffffff; margin-bottom: 18px;
  }
  .who { font-size: 0.5em; margin-top: 8px; }
  section.quote-slide { padding-top: 200px !important; }
  section.quote-slide .quote { font-size: 1.25em; line-height: 1.25; font-weight: 400; margin: 10px 0; }
  section.quote-slide .quote b { font-weight: 700; }
  footer {
    position: absolute; left: 96px; right: 96px; bottom: 74px;
    font-size: 0.46em; color: #1e1e1e; background-color: #ffe7a5;
    border: 2px solid #1e1e1e; border-radius: 999px; padding: 3px 16px; text-align: left;
  }
---

<!-- Slide 1: Title -->
<!-- Synced from Canva 5 Dec 2026; illustration redrawn and approved 10 Dec 2026 (colors from DESIGN.md tokens). Template: slide 6 (short three-line title, picture frame on the right with assets/title_illustration.png). -->
<!-- _class: title-slide -->
<div class="title-grid">
<div class="title-left">
<div><span class="pill">Google DevFest 2026</span></div>

# Testing Jetpack<br/>Compose Migration<br/>with Google Artemis

<p style="font-size:0.7em;margin:0 0 14px 0;">Lessons from a Mobile Banking App</p>

<p class="who"><b>Budi Oktaviyan</b><br/>Android GDE</p>
</div>
<div class="title-right">
<div class="frame blend"><img src="assets/title_illustration.png" alt="An XML card with an arrow into a phone showing a Jetpack Compose screen, with a green check badge on the phone" style="height:100%;width:100%;object-fit:contain;" /></div>
</div>
</div>

<!-- Speaker note: Hi everyone. I'm Budi, an Android GDE. Today I'll show how we tested a Jetpack Compose migration with Google Artemis, with lessons from a mobile banking app. -->

---

<!-- Slide 2: Why migrating a mobile banking app is hard -->
<!-- Moved from slide 5 to slide 2 on 19 Dec 2026 (Budi). Synced from Canva 11 Dec 2026 (title on one line at 64 px, body 36 px; Budi removed the last bullet, then put it back). -->
## Why migrating a mobile banking app is hard

* Millions of active users. One app serves conventional and sharia banking.
* Heavy daily traffic: QRIS Tap over NFC, BI-FAST, transfers and e-wallets.
* **No downtime, no broken transactions**, same look as the XML screen.
* Legacy XML screens: views nested 5 to 8 levels deep, slow inflation on older phones, 500+ scattered styles.
* Manual visibility and setText calls cause flicker and state mismatch.
* **That's why we needed Artemis**.

<!-- Speaker note: Our mobile banking app has millions of active users, serves conventional and sharia banking in one app, and carries heavy traffic every day. A migration can't cause downtime or broken transactions, and the new screen has to look the same as the XML one. The old XML screens are deeply nested, slow on older phones and full of scattered styles. Comparing every migrated screen with the old one by hand doesn't scale. That's why we needed Artemis: it can open both screens and compare them for us. -->

---

<!-- Slide 3: What is Artemis, and why try it -->
<!-- Synced from Canva 10 Dec 2026 (now slide 3, Canva 3; approved). Image: README ui_raw.png with three labels we drew (assets/artemis_console_labeled.svg). -->
## What is Artemis, and why try it?

<div class="grid-2">
<div>

* An open-source tool from the google GitHub organization, under the Apache 2.0 license.
* You describe a task in plain language, and it runs on an Android phone or emulator.
* It works with Gemini and other models.
* Checking every screen by hand is slow, and recorded scripts break when layouts change.
* Artemis looks at the screen and decides each step.
* The Artemis team reports 99%+ on AndroidWorld.
</div>
<div>
<div class="frame"><img src="assets/artemis_console_labeled.png" alt="Artemis web console with three labels: you type the task here, Artemis plans the next step, then it swipes and taps" style="width:100%;" /></div>
<p class="cap"><b>Image: Artemis web console. Source: <a href="https://github.com/google/artemis">github.com/google/artemis</a></b></p>
</div>
</div>

<!-- Speaker note: Artemis is an open-source tool from the google GitHub organization. You describe a task in plain language, and it runs the task on an Android phone or emulator. It works with Gemini and other models. We tried it because checking every screen by hand is slow, and recorded scripts break when a layout changes. Artemis looks at the screen and decides each step. The Artemis team reports 99%+ on AndroidWorld, a benchmark from Google Research. -->

---

<!-- Slide 4: Inside Artemis -->
<!-- Synced from Canva 10 Dec 2026 (now slide 4, Canva 6; approved). The architecture diagram is redrawn in Canva (AI IDEs and dev workflows, MCP, core engine with FlashRunner and GraphRunner, physical Android device control); text unchanged, colors from DESIGN.md tokens. Drawn here as inline SVG with the Canva positions, 11 Dec 2026. -->
## Inside Artemis: two runners on one engine

<div>
<svg viewBox="168 236 1554 577" role="img" aria-label="Artemis architecture: AI IDEs connect over MCP to the core engine with FlashRunner and GraphRunner, which drive an Android device" style="display:block;width:1033px;max-width:100%;height:auto;margin:0 auto;">
<rect x="943.5" y="304" width="5" height="66" fill="#a7a9ac"/>
<rect x="448.5" y="520" width="5" height="26" fill="#a7a9ac"/>
<rect x="983.5" y="520" width="5" height="26" fill="#a7a9ac"/>
<rect x="1478.5" y="520" width="5" height="26" fill="#a7a9ac"/>
<rect x="943.5" y="685" width="5" height="66" fill="#a7a9ac"/>
<rect x="170" y="238" width="1550" height="66" rx="16" fill="#e0f2ff" stroke="#333333" stroke-width="3"/>
<rect x="1030" y="249" width="160" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="1204" y="249" width="100" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="1318" y="249" width="160" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="1492" y="249" width="208" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="715" y="320" width="460" height="34" rx="17" fill="#ffffff" stroke="#0065b3" stroke-width="2"/>
<rect x="170" y="370" width="1550" height="150" rx="16" fill="#f0f0f0" stroke="#333333" stroke-width="3"/>
<rect x="196" y="412" width="752" height="90" rx="12" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="972" y="412" width="722" height="90" rx="12" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="170" y="546" width="560" height="139" rx="14" fill="#fbf4ed" stroke="#333333" stroke-width="3"/>
<rect x="750" y="546" width="470" height="139" rx="14" fill="#fbf4ed" stroke="#333333" stroke-width="3"/>
<rect x="1240" y="546" width="480" height="139" rx="14" fill="#fbf4ed" stroke="#333333" stroke-width="3"/>
<rect x="715" y="701" width="460" height="34" rx="17" fill="#ffffff" stroke="#0065b3" stroke-width="2"/>
<rect x="170" y="751" width="1550" height="60" rx="16" fill="#ecfbe0" stroke="#333333" stroke-width="3"/>
<rect x="1090" y="759" width="64" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="1168" y="759" width="172" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="1354" y="759" width="100" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<rect x="1468" y="759" width="232" height="44" rx="10" fill="#ffffff" stroke="#333333" stroke-width="2"/>
<text x="196" y="280.6" font-size="26" fill="#333333" font-weight="700">AI IDEs and dev workflows</text>
<text x="1110" y="279.8" font-size="22" fill="#333333" text-anchor="middle">Antigravity</text>
<text x="1254" y="279.8" font-size="22" fill="#333333" text-anchor="middle">Cursor</text>
<text x="1398" y="279.8" font-size="22" fill="#333333" text-anchor="middle">Claude Code</text>
<text x="1596" y="279.8" font-size="22" fill="#333333" text-anchor="middle">CI/CD pipelines</text>
<text x="945" y="345.8" font-size="22" fill="#0065b3" font-weight="700" text-anchor="middle">Model Context Protocol (MCP)</text>
<text x="196" y="400.8" font-size="22" fill="#0065b3" font-weight="700">Artemis core engine</text>
<text x="220" y="446.6" font-size="26" fill="#333333" font-weight="700">FlashRunner (reactive loop)</text>
<text x="220" y="479.8" font-size="22" fill="#73767a">3 to 5 s per step, for CI and triage</text>
<text x="996" y="446.6" font-size="26" fill="#333333" font-weight="700">GraphRunner (cognitive state graph)</text>
<text x="996" y="479.8" font-size="22" fill="#73767a">Exploratory testing for 10+ hours</text>
<text x="190" y="577.8" font-size="22" fill="#333333" font-weight="700">Progressive 3-layer grounding</text>
<text x="190" y="611.2" font-size="20" fill="#333333">• Local OCR-XML (0 tokens, 85%+ of actions)</text>
<text x="190" y="639.2" font-size="20" fill="#333333">• Embodied ER-2</text>
<text x="190" y="667.2" font-size="20" fill="#333333">• Sandboxed CV</text>
<text x="770" y="577.8" font-size="22" fill="#333333" font-weight="700">Pre-touch pixel gate &amp; Safety Net</text>
<text x="770" y="611.2" font-size="20" fill="#333333">• Auto-dismiss dialogs</text>
<text x="770" y="639.2" font-size="20" fill="#333333">• Micro-ROI check</text>
<text x="770" y="667.2" font-size="20" fill="#333333">• Drift self-heal</text>
<text x="1260" y="577.8" font-size="22" fill="#333333" font-weight="700">In-flight context compactor</text>
<text x="1260" y="610.7" font-size="20" fill="#333333">• &gt;70% fewer tokens</text>
<text x="1260" y="637.7" font-size="20" fill="#333333">• Keeps 10+ hour runs stable</text>
<text x="945" y="726.8" font-size="22" fill="#0065b3" font-weight="700" text-anchor="middle">Model Context Protocol (MCP)</text>
<text x="196" y="790.6" font-size="26" fill="#333333" font-weight="700">Physical Android device control</text>
<text x="1122" y="789.8" font-size="22" fill="#333333" text-anchor="middle">ADB</text>
<text x="1254" y="789.8" font-size="22" fill="#333333" text-anchor="middle">UIAutomator2</text>
<text x="1404" y="789.8" font-size="22" fill="#333333" text-anchor="middle">scrcpy</text>
<text x="1584" y="789.8" font-size="22" fill="#333333" text-anchor="middle">Live video stream</text>
</svg>
</div>
<p class="cap" style="width:1030px;max-width:100%;text-align:left;color:#1e1e1e;font-size:18.7px;margin:24px auto 0;">FlashRunner runs the Flash profile. GraphRunner runs the Pro profile.</p>
<p class="cap" style="width:1030px;max-width:100%;text-align:left;color:#1e1e1e;font-size:14.7px;margin:14px auto 0;"><b>Source: <a href="https://github.com/google/artemis" style="color:#ea4335;">github.com/google/artemis</a></b></p>

<!-- Speaker note: Inside, one engine has two runners. FlashRunner runs the Flash profile, and GraphRunner runs the Pro profile. AI coding tools such as Antigravity talk to the engine over MCP, and the engine controls the Android device through ADB and UIAutomator2. -->

---

<!-- Slide 5: How it works -->
<!-- Synced from Canva 10 Dec 2026 (now slide 5, Canva 5; approved). Two columns; labels and "We used Pro." bold; Pro sub-bullets are hollow circles at 28 px. -->
## How it works: observe, decide, tap

<div class="grid-2">
<div class="card">

### The loop
* **Observe:** it reads the screen layout and takes a screenshot.
* **Decide:** a model picks the next action.
* **Tap:** it targets an element by index. If that fails, it falls back to coordinates and the screenshot.
* Then it looks at the screen again and repeats.
</div>

<div class="card">

### Two profiles
* **Flash:** one model in a loop, about 3 to 5 seconds per step.
* **Pro:** four roles, about 15 to 40 seconds per step. **We used Pro**.
  * Planner writes the plan.
  * Operator acts.
  * Checker verifies (read-only).
  * Safety Net checks each action first.
</div>
</div>

<p class="cap"><b>Source: <a href="https://github.com/google/artemis">github.com/google/artemis</a></b></p>

<!-- Speaker note: It works in a loop. It reads the screen layout and takes a screenshot. A model picks the next action. Then it taps the element by index, or falls back to coordinates if that fails, and looks at the screen again. Flash is one model, about 3 to 5 seconds per step. Pro splits the work into four roles and takes 15 to 40 seconds per step. We used Pro. -->

---

<!-- Slide 6: A design system that AI has to follow -->
<!-- Synced from Canva 10 Dec 2026 (new slide 6, Canva 8; approved). Two columns plus a small explainer box (#F0F0F0, text #333333). -->
## A design system that AI has to follow

<div class="grid-2">
<div class="card">

### The migration problem
* Developers want declarative UI with Jetpack Compose, instant previews and reusable tokens.
* The bank needs every screen built on OCTO Ink.
* To move 500+ screens without layout regressions, we use **one source of truth** for design, and **AI that has to follow it**.
</div>

<div class="card">

### The OCTO Ink design system
* Foundation tokens: color palette (maroon, purple), typography, sizes, borders.
* Atoms (40+): buttons, text, radio buttons, icons.
* Molecules (100+): information boxes, payment cards, number pads, receipts.
</div>
</div>

<p class="cap">Atoms are the smallest components, such as a button or an icon. Molecules combine atoms, such as a card with text and an icon. The numbers show how many of each OCTO Ink has.</p>

<!-- Speaker note: Back to our migration. Developers want Jetpack Compose with previews and reusable tokens, and the bank wants every screen built on OCTO Ink, our design system. With 500+ screens to move, we give the AI one source of truth for design and make it follow that source. OCTO Ink has foundation tokens, 40+ atoms such as buttons and icons, and 100+ molecules such as payment cards and receipts. -->

---

<!-- Slide 7: From raw prompts to executable skills -->
<!-- Synced from Canva 10 Dec 2026 (new slide 7, Canva 10; approved). -->
## From raw prompts to executable skills

<div class="grid-2">
<div class="card">

### Why raw LLM prompts fail
* It uses standard Android widgets from outside OCTO Ink, such as **androidx.compose.material3.Button**.
* It skips OCTO Ink tokens: wrong colors, fonts and spacing.
* It lets the status bar or keyboard cover buttons and text.
* It doesn't match the XML screen, so we rewrite it by hand.
</div>

<div class="card">

### What a SKILL.md offers
* Skills are step-by-step guides that the AI follows. Every screen they build uses **MVI**.
* They give the AI a list of all OCTO Ink tokens and components.
* The AI learns the context and checklist before updating code.
* The AI may only use **OCTO Ink widgets** to build screens.
</div>
</div>

<!-- Speaker note: When we only prompted an LLM, it used standard Android widgets, skipped our tokens, let the keyboard cover buttons and missed the XML layout. We ended up rewriting those screens by hand. So we wrote skills: step-by-step guides in a SKILL.md that the AI follows. They list every OCTO Ink token and component, and every screen they build uses MVI. -->

---

<!-- Slide 8: XML to Jetpack Compose in 11 steps -->
<!-- Synced from Canva 10 Dec 2026 (new slide 8, approved). Four columns with pill headers and step cards. Bold: "Artemis" in steps 3 and 10. -->
## XML to Jetpack Compose in 11 steps

<div class="grid-4">
<div class="card">

#### Audit
1. Choose an XML screen to migrate
2. Analyze the XML view hierarchy
3. Capture the XML screen with **Artemis** as the baseline
</div>

<div class="card">

#### Plan
4. Prepare the migration plan
5. Map colors, typography and sizes to OCTO Ink
</div>

<div class="card">

#### Convert
6. Migrate the layout to Jetpack Compose
7. Check in @Preview that it matches the XML screen
</div>

<div class="card">

#### Test and Release
8. Toggle screen with Firebase Remote Config
9. Build and test only the changed module
10. Compare the XML and Jetpack Compose screens with **Artemis**
11. Keep the old XML screen as a fallback
</div>
</div>

<!-- Speaker note: Our skill moves a screen in 11 steps, grouped into Audit, Plan, Convert, and Test and Release. Artemis appears twice. In step 3 it captures the XML screen as the baseline, and in step 10 it compares the Jetpack Compose screen with that baseline. The old XML screen stays as a fallback. -->

---

<!-- Slide 9: Screens built to preview and test -->
<!-- Synced from Canva 10 Dec 2026 (new slide 9, approved). Text card on the left, code card on the right. Bullets 36 px. Bold: "UI state", "test tag", "btn_continue" (commas not bold). -->
## Screens built to preview and test

<div class="grid-2">
<div class="card">

### Stateless UI
* A screen gets two inputs: read-only **UI state** and callbacks for user actions.
* With mock data, it previews in Android Studio without a device.
* Each button and input gets a **test tag**, such as **btn_continue**, so Artemis can find it.
</div>

<div class="card">

### One function, multiple previews

```kotlin
// Light, dark mode and large text
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = UI_MODE_NIGHT_YES)
@Preview(name = "Large Text", fontScale = 1.5f)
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

<!-- Speaker note: Each screen takes read-only UI state and callbacks for user actions, so with mock data it previews in Android Studio without a device. One preview function gives us light mode, dark mode and large text. Every button and input also gets a test tag, such as btn_continue, so Artemis can find it. -->

---

<!-- Slide 10: OCTO Compose Designer -->
<!-- Synced from Canva 10 Dec 2026 (new slide 10, approved). Rebuilt from the storybook slide. Bullets 30 px. Bold: "writes Jetpack Compose code". Screenshot: assets/contoh_compose_designer_masked.png (API, username and endpoint URL masked), shown whole; browser frame resized to its ratio. Source in one text box like Canva 5. -->

<!-- Template: slide 42 (half screen, bullets left, screenshot right) -->
## OCTO Compose Designer

<div class="grid-2">
<div>

<div class="card">

* Upload a screenshot, an XML layout or a description, and it **writes Jetpack Compose code** with a preview.
* It reads the same OCTO Ink components that our AI skills use.
* No app build needed: its native preview renders in the browser with Kotlin/Wasm.
</div>

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<div style="font-size: 11pt; font-weight: bold; color: #1e1e1e; margin-bottom: 4px;">Code and preview for the own account transfer screen</div>
<img src="assets/contoh_compose_designer_masked.png" alt="OCTO Compose Designer with generated Jetpack Compose code, a preview of the own account transfer screen and the OCTO component catalog" style="width: 100%; border-radius: 8px; border: 3px solid #1e1e1e;" />
<div style="font-size: 11pt; font-weight: bold;">Source: <a href="https://rnd-omo-compose-designer.web.app">rnd-omo-compose-designer.web.app</a></div>

</div>
</div>

<!-- Speaker note: To write the Jetpack Compose code faster, we use the OCTO Compose Designer. You upload a screenshot, an XML layout or a description, and it writes the code with a preview. It reads the same OCTO Ink components as our AI skills, and the preview runs in the browser with Kotlin/Wasm, so nobody has to build the app. -->

---

<!-- Slide 11: Transfer Own Account -->
<!-- Synced from Canva 10 Dec 2026 (new slide 11, approved); updated 11 Dec 2026 (800+ lines of XML to ±2k lines of Kotlin classes, Budi). Text on the left, phone screenshot on the right. Bullets 30 px. Bold: "Before:" and "After:". -->
## Use case: Transfer Own Account

<div class="grid-2">
<div>

* **Before:** ±2k lines of Kotlin classes in `:app`, with layouts nested 5 levels deep.
* Showing or hiding a section made the screen flicker.
* **After:** Jetpack Compose in its own module, built with the OCTO Ink design system.
* Uses OCTO Ink components: an account picker and an amount input.
</div>
<div>
<img src="assets/compose_own_account_fixed.png" alt="Transfer Own Account screen in Jetpack Compose" style="height: 330px; border-radius: 12px; border: 3px solid #1e1e1e;" />
<p class="cap">Transfer Own Account screen in Jetpack Compose</p>
</div>
</div>

<!-- Speaker note: Our use case is Transfer Own Account, moving money between your own accounts. Before, it was around 2,000 lines of Kotlin classes in the app module, with layouts nested five levels deep, and showing or hiding a section made the screen flicker. Now it's Jetpack Compose in its own module, built from OCTO Ink components such as the account picker and the amount input. -->

---

<!-- Slide 12: How we split the migration into 4 PRs -->
<!-- Synced from Canva 10 Dec 2026 (new slide 12, approved). Four numbered cards with arrows between them. -->
## How we split the migration into 4 PRs

<div class="grid-4">
<div class="card">

#### 1. Keep the existing screen
<p class="cap">in :app</p>

* Isolated 20+ legacy classes
* Old and new screens behind Firebase Remote Config
* Tests that check how the existing screen works
</div>

<div class="card">

#### 2. New module
<p class="cap">:feature:transfer:own-account</p>

* Transfer input screen built in Jetpack Compose
* All 70+ unit tests pass
</div>

<div class="card">

#### 3. Toggle old and new screen
<p class="cap">in :app</p>

* The new screen opens the existing account picker
* The app reads Firebase Remote Config and opens either the old or the new screen
* Old screens still work
</div>

<div class="card">

#### 4. Complete new journey
<p class="cap">in the new module</p>

* Summary and receipt screens built in Jetpack Compose
* A user goes through input, summary and receipt without leaving the new screens
</div>
</div>

Each PR stays small enough to review.

<!-- Speaker note: We split the work into four PRs, each small enough to review. The first kept the existing screen and put the old and new screens behind Firebase Remote Config. The second added a new module with the input screen in Jetpack Compose, with all 70+ unit tests passing. The third added the toggle that opens either screen. The fourth built the summary and receipt, so the whole journey stays in the new screens. -->

---

<!-- Slide 13: Remote toggle -->
<!-- Synced from Canva 10 Dec 2026 (new slide 13, approved). Main bullets 34 px, sub-bullet 28 px (hollow circle). Bold: "Firebase Remote Config" and "App Debug Tools" (commas not bold). -->

<!-- Template: slide 42 (half screen, code and bullets left, screenshot right) -->
## Two ways to toggle the screens

<div class="grid-2">
<div>

<div class="card">

* **Firebase Remote Config**, in production: go back to the XML screen without a new app release.
  * Staged rollout: turn on the new screen for a small group of users first.
* **App Debug Tools**, in debug builds only: Artemis taps this toggle to open either screen.
</div>

```kotlin
// Set value from Firebase Remote Config
@Composable
fun TransferEntryRoute(
  isComposeEnabled: Boolean
) {
  if (isComposeEnabled) {
    TransferOwnAccountScreen()
  } else {
    AndroidViewBinding(
      FragmentTransferBinding::inflate)
  }
}
```

</div>
<div style="text-align: center; display: flex; flex-direction: column; align-items: center; justify-content: center;">

<img src="assets/octo_debug_tools_blurred.png" alt="OCTO App Debug Tools with the Transfer Own Account Compose switch turned on" style="height: 330px; border-radius: 12px; border: 3px solid #1e1e1e;" />
<div style="font-size: 11pt; font-weight: bold; color: #1e1e1e; margin-top: 4px;">OCTO App Debug Tools</div>

</div>
</div>

<!-- Speaker note: We can toggle the screens in two ways. In production, Firebase Remote Config lets us go back to the XML screen without a new release, and turn the new screen on for a small group of users first. In debug builds, App Debug Tools has a toggle, and Artemis taps it to open either screen. -->

---

<!-- Slide 14: How we run Artemis -->

<!-- Template: slide 19 (bullets), two cards -->
## How we used Artemis

<div class="grid-2">
<div class="card">

### Our setup
* Antigravity, our AI coding assistant, controls Artemis over MCP.
  * It reads our code, so its journey test looks for test tags first, then text, then coordinates.
* We ran the Pro profile on an Android emulator.
* Artemis reads the screen through its **Accessibility Helper**, so we turned it on in *Settings* → *Accessibility*.
</div>

<div class="card">

### What we added
* **Test tags** on every button and input, so Artemis can find them.
* The App Debug Tools toggle, so Artemis can open either screen.
* A report for reviewers: screenshots of both screens side by side, in Markdown and HTML.
</div>
</div>

<p class="cap"><b>Source: <a href="https://github.com/google/artemis">github.com/google/artemis</a></b></p>

<!-- Speaker note: Antigravity, our AI coding assistant, controls Artemis over MCP. It reads our code, so its journey test looks for test tags first, then text, then coordinates. We ran the Pro profile on an Android emulator, with the Artemis Accessibility Helper turned on. Around Artemis we added test tags, the App Debug Tools toggle, and a report that puts screenshots of both screens side by side for reviewers. -->

---

<!-- Slide 15: Same screen: XML vs Jetpack Compose -->

<!-- Template: slides 28 to 29 (photo pair) with steps; screenshots left, steps right -->
## Same screen: XML vs Jetpack Compose

<div class="grid-2">
<div style="display: flex; gap: 50px; align-items: flex-end; justify-content: center;">

<div style="text-align: center;">
  <p class="cap"><strong>XML</strong></p>
  <img src="assets/report_xml_final.png" alt="Transfer Own Account screen built in XML" style="height: 420px; border: 3px solid #1e1e1e;" />
</div>

<div style="text-align: center;">
  <p class="cap"><strong>Jetpack Compose</strong></p>
  <img src="assets/report_compose_final.png" alt="Transfer Own Account screen built in Jetpack Compose" style="height: 420px; border: 3px solid #1e1e1e;" />
</div>

</div>
<div>

<div class="card">

### How we compared them
1. With the App Debug Tools toggle off, Artemis opens the XML screen and takes a screenshot.
2. With the toggle on, Artemis opens the Jetpack Compose screen and takes a screenshot.
3. Antigravity measures 10+ components. Each is at most 3 dp away from its XML position.
4. Another app engineer reviews the report. The engineer who migrated the screen fixes the differences and runs the test again.
</div>

</div>
</div>

<p style="font-size:22px;"><span style="display:inline-block;width:20px;height:20px;border:3px solid #CC0000;vertical-align:middle;"></span> Still looks different from XML.</p>
<!-- Red outline boxes (#CC0000, OCTO border/negative/default from DESIGN.md) drawn on both screenshots: the two dropdown chevrons and the Transfer Amount field. -->

<!-- Speaker note: With the toggle off, Artemis opens the XML screen and takes a screenshot. With the toggle on, it does the same for the Jetpack Compose screen. Antigravity then measures 10+ components, and each one sits within 3 dp of its XML position. That measurement covers position only. The red boxes mark what still looks different. Another app engineer reviews the report, and the engineer who migrated the screen fixes the differences and runs the test again. -->

---

<!-- Slide 16: The full journey: form + summary + receipt -->

<!-- Template: slides 28 to 29 (photo pair) with steps; three screenshots left, text right, like slide 15 -->
## The full journey: form + summary + receipt

<div class="grid-2">
<div style="display: flex; gap: 30px; align-items: flex-end; justify-content: center;">

<div style="text-align: center;">
  <p class="cap"><strong>Form</strong></p>
  <img src="assets/report_e2e_form.png" alt="Form screen of Transfer Own Account with IDR 50,000 entered" style="height: 420px; border: 3px solid #1e1e1e;" />
</div>

<div style="text-align: center;">
  <p class="cap"><strong>Summary</strong></p>
  <img src="assets/report_e2e_summary.png" alt="Summary screen of Transfer Own Account" style="height: 420px; border: 3px solid #1e1e1e;" />
</div>

<div style="text-align: center;">
  <p class="cap"><strong>Receipt</strong></p>
  <img src="assets/report_e2e_receipt.png" alt="Receipt screen of Transfer Own Account showing Successful" style="height: 420px; border: 3px solid #1e1e1e;" />
</div>

</div>
<div>

<div class="card">

### End-to-end Transfer Own Account
* **Form:** enter IDR 50,000 and tap Continue.
* **Summary:** check the amount and the destination account.
* **Receipt:** shows a success message and the transaction details.
* The report shows that all 3 screens passed.
</div>

</div>
</div>

<!-- Speaker note: Then we ran the whole transfer, end to end. On the form we enter IDR 50,000 and tap Continue. On the summary we check the amount and the destination account. The receipt shows a success message and the transaction details. The report shows that all three screens passed. Now let me show you Antigravity and Artemis live, on a small app. Our team used Pro. For this demo I'm using Flash, because it's faster. [Live demo, about 5 minutes. Then come back to this slide.] Now back to our transfer journey. -->

---

<!-- Slide 17: Results -->
<!-- Layout: like slide 15. Left: the report's receipt screen pair (XML, Jetpack Compose) with bold labels. Right: heading and bullets. -->
## Results

<div class="grid-2">
<div style="display: flex; gap: 16px;">
<figure><figcaption><strong>XML</strong></figcaption><img src="assets/report_receipt_xml.png" alt="Receipt screen in XML, from the visual diff report" style="height: 420px; border: 3px solid #1e1e1e;" /></figure>
<figure><figcaption><strong>Jetpack Compose</strong></figcaption><img src="assets/report_receipt_compose.png" alt="Receipt screen in Jetpack Compose, from the visual diff report" style="height: 420px; border: 3px solid #1e1e1e;" /></figure>
</div>
<div>

### What we got from the migration
* Screen checks took **about 70% less time**, based on our experience: reviewers read the Artemis report instead of comparing by hand.
* Built **only with existing OCTO Ink components**, no new ones.
* On the receipt, the success message, transaction details and buttons **match the XML screen**.
</div>
</div>

<!-- Speaker note: Screen checks took about 70% less time, based on our experience, because reviewers read the Artemis report instead of comparing by hand. We built the screen only with existing OCTO Ink components. And on the receipt you see here, the success message, the transaction details and the buttons match the XML screen. Bridge to slide 18: "All three screens passed, but Artemis did not do it alone." -->

---

<!-- Slide 18: What we learned from Artemis -->
<!-- Layout: three numbered cards with solid arrows between them (same style as slide 12). Order follows the story: slide 15 (check, fix), then slide 16 (full journey, quota). -->
## What we learned from Artemis

<div class="grid-3">
<div class="card">

### 1. Artemis compares the screens
Artemis compared the XML and Jetpack Compose screens by looking at them. For exact positions, we also had Antigravity measure each component and write the report.
</div>

<div class="card">

### 2. The engineer fixes the differences
Artemis found the promo cards and toolbar looked different from XML. The engineer fixed them and ran the test again.
</div>

<div class="card">

### 3. Run Artemis from Antigravity
In the web console, Artemis sometimes could not find the Transfer Own Account menu and ran out of quota (error 429). A fallback model did not fix it. So we ran Artemis from Antigravity over MCP. Then, Artemis found and tapped the menu.
</div>

</div>

<!-- Speaker note: First, Artemis compared the screens by looking at them, and for exact positions we had Antigravity measure each component. Second, the engineer fixed what Artemis found, the promo cards and the toolbar. The Continue button still looks different, and that was the engineer's call: it uses a different OCTO Ink component on purpose. Third, in the web console Artemis sometimes missed the Transfer Own Account menu and ran out of quota. A fallback model didn't help. Once we ran Artemis from Antigravity over MCP, it found and tapped the menu. -->

---

<!-- Slide 19: Quote -->
<!-- Template: slides 22 to 26 (statement or quote with scalloped brackets and a DevFest logo). -->
<!-- _class: quote-slide -->
<!-- Synced from Canva 11 Dec 2026: takeaway quote only, no label, kicker or name (slide 19 now). -->
<p class="quote">“Artemis compares the screens, and <b>the engineer still decides</b>.”</p>

<!-- Speaker note: [Read the quote, then pause.] Artemis gives you a report. You still decide what counts as a pass. -->

---

<!-- Slide 20: Thank you -->
<!-- Synced from Canva 5 Dec 2026. Template slide 44: white card on the left, OCTO logo (assets/octo-logo.png) on the right, vertically centred on the text. The quote and the speaker's name and role were removed (Budi, 5 Dec 2026): the name and role repeat slide 1, and the quote said "real device" while our runs were on an emulator; a closing quote may go on slide 24 later. -->
<!-- _class: title-slide -->
<div class="title-grid">
<div class="title-left">
<div><span class="pill">Google DevFest 2026</span></div>

# Thank you

<p style="font-size:1em;margin:0 0 14px 0;">Questions and discussion</p>
</div>
<div class="title-right">
<div class="frame blend"><img src="assets/octo-logo.png" alt="OCTO logo" style="width:70%;" onerror="this.style.display='none'" /></div>
</div>
</div>

<!-- Speaker note: Thank you for listening. I'm happy to take your questions now. -->
