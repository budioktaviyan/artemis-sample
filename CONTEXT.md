# 📋 Keynote Handoff & Presentation Playbook
## Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App

> **Event**: DevFest Indonesia Keynote Presentation  
> **Speaker / Presenter**: Senior Android Software Engineer & Technical Architect (CIMB Niaga OCTO Mobile)  
> **Target Audience**: Mobile Architects, Senior Android Engineers, Engineering Leads, QA Automation Engineers  
> **Deck Format**: 18 Compact Keynote Slides (16:9 Widescreen)  
> **Session Timing**: 30–35 Minutes (22–25 min Presentation + 8–10 min Q&A)  
> **Deck URL (Canva)**: [Edit Presentation Deck](https://canva.link/93osbnqqvrlr7pw)  

---

## 🚦 START HERE: Session Handoff (11 December 2026)

Read this section first. It replaces older handoff sections where they disagree. Details for each slide are further down in this file.

### Update before Bali (26 December 2026)
- Bandung (19 Dec) went well: one live run of the demo on stage, Antigravity with Artemis over MCP. No slide changes after Bandung; Canva text and speaker notes still match `SLIDES.md` and `SPEAKER-NOTES.md` (checked 26 Dec 2026).
- Bali is the last city (26 Dec 2026). Same deck, same demo.
- Gemini 4 for Artemis, tried on the morning of 26 Dec with `gemini-3.5-flash-lite` as the fallback: `gemini-helium` and `gemini-4-hydrogen` both answered a plain `curl` test, but in a real Artemis run both hit repeated 504 Gateway Timeouts and made no progress after 2 minutes. `gemini-4-neon` returned 429 (not on Budi's free tier). Artemis stays on `gemini-3.5-flash-lite` with `gemini-3.1-flash-lite` as the fallback. Gemini 4 is still in the demo: Antigravity runs on Gemini Neon. Try Gemini 4 for Artemis again after Bali.
- On stage, if asked about models: "Antigravity runs on Gemini 4 and compares the screens. Artemis uses a lighter Gemini model, because it only needs to tap and take screenshots."

### Update after Surabaya (19 December 2026)
- Budi moved "Why migrating a mobile banking app is hard" from slide 5 to slide 2, in Canva and here: the migration background matters more than the Artemis details and has to come first. This replaces the older order "first what Artemis is, then the OCTO use case".
- Slide numbers, 11 Dec → 19 Dec: 5→2, 2→3, 3→4, 4→5. Slides 1 and 6 to 20 keep their numbers. Notes dated 11 Dec 2026 or earlier use the old numbers, except the lines under "Rules from Budi", "Artemis facts" and the old → now list, which are updated.
- Slots: Surabaya gave about 40 minutes; Bandung (19 Dec, around 14:00) gives about 35. The plan stays 30 minutes with the demo, and the stage timer checkpoints do not change, because slides 1 to 5 still take 6.5 minutes together.

- Speaker notes of slides 2 and 6 changed for the new order (Budi OK, 19 Dec 2026; Canva, `SPEAKER-NOTES.md` and `SLIDES.md` match): slide 2 no longer opens with "Now our side of the story.", slide 6 now opens with "Back to our migration."
- Demo app for Bandung: `demo/` (fake transfer screen in XML and Jetpack Compose, a switch on a Debug Tools screen, no bank name or OCTO code). The prompt for Antigravity is in `demo/README.md`. Colors are the OCTO semantic tokens in `DESIGN.md` (Budi, 19 Dec 2026): toolbar `bg/brand/bolder`, buttons `bg/brand/bold`. The Compose Preview follows the official `migrate-xml-views-to-jetpack-compose` skill in github.com/android/skills; github.com/google/skills has no Android UI skill and links there. It compiles and both screens were rendered off-device; Claude has not run it on an emulator or with Artemis.
  - Versions, latest stable on 19 Dec 2026 (Budi asked for the latest of everything): AGP 9.5.3, Gradle 9.9.4, Kotlin 2.5.0, Compose BOM 2026.12.00, activity-compose 1.13.1, compileSdk 37.2, targetSdk 37. AGP 9.5 needs Android Studio Rabbit 2 (2026.2.2) or newer. Kotlin is built into AGP 9, and the Compose compiler plugin sets its version.
  - `demo/README.md` has two prompts: Antigravity with Artemis over MCP (for the stage) and Artemis alone in the web console. Two facts from the Artemis code (commit 351ca84) shaped them: `mobile_get_device_state` saves every screenshot of a device under the same file name, so the first one must be copied; and Flash swaps older screenshots for text summaries, so Artemis alone compares the second screen with a description of the first. Neither prompt has been run yet.
  - Three differences are there on purpose. Do not write them down inside `demo/`, or Antigravity can read the answer: (1) the balance line is missing in Jetpack Compose, (2) "Transfer amount" and its input sit 12 dp lower in Jetpack Compose, (3) the Continue button has 8 dp corners in Jetpack Compose and 24 dp in XML.
  - Test runs: 19 Dec, 02:38, Artemis alone in the web console, under 2 minutes, found 1 of 3 (the balance line). 19 Dec, about 09:00, Antigravity with Artemis over MCP, about 1.5 minutes of work, found all 3. A second run at about 09:05 in a new conversation (Gemini Neon High) also worked, but its table was long: it added the status bar clock and a 2 px shift of the toolbar title. Step 6 of the prompt now asks for short cells and leaves out shifts under 3 dp, the same limit as slide 15. An earlier run at 02:23 failed because the Gemini server was overloaded (`high demand`, timeouts), so Artemis on Budi's laptop now uses `gemini-3.5-flash-lite` with `gemini-3.1-flash-lite` as the fallback.
  - On stage the demo stays at 5 minutes. Fallback order: Artemis in the web console, the screen recording, then the report and the OCTO Compose Designer. The demo lines are in the slide 16 speaker note (Budi OK, 19 Dec 2026; Canva, `SPEAKER-NOTES.md` and `SLIDES.md` match).

### Skills to bring into every session (Budi asked, 6 Dec 2026)
1. **karpathy-guidelines** (`anthropic-skills:karpathy-guidelines`): load it first, before any content or answer. State assumptions, keep changes small, change only what was asked.
2. **grill-me** (`/mattpocock-skills:grill-me`): brainstorm before writing content. Claude cannot start it (user-only skill). At the start of the session, remind Budi to type `/mattpocock-skills:grill-me <topic>`.
3. **humanizer** (`humanizer:humanizer`), **no-ai-slop** (`anthropic-skills:no-ai-slop`), **stop-slop** (`stop-slop:stop-slop`): run all three on every word that goes onto a slide, into SLIDES.md or into speaker notes. Do it without being asked.
4. **computer-use** (`anthropic-skills:computer-use`): load it only when the Canva MCP cannot do a step (for example, setting the font). Budi allows this without asking first.
5. **wait-what** (`/mattpocock-skills:wait-what`): Claude cannot start it (user-only skill). Tell Budi he can type it whenever an answer is unclear. When he does, re-pitch with context in simple Bahasa Indonesia (short sentences, Budi 7 Dec 2026), using the terms in this file.

### Where we are (11 Dec 2026)
- Canva design "Google DevFest 2026", id `DAHcIYcDxn0`, **20 slides**, 1920x1080. Canva page N = slide N = OUTLINE "New" number. Canva is the source of truth.
- All 20 slides approved. Speaker notes rewritten. `SPEAKER-NOTES.md`, `SLIDES.md` and `OUTLINE.md` are synced.
- Cities: Depok done (5 Dec), Surabaya done (12 Dec), Bandung done (19 Dec). Bali 26 Dec, the last city.
- Slides 5 and 11 changed by Budi on 11 Dec: slide 5 keeps its last bullet "That's why we needed Artemis" (removed for a short time, then put back); slide 11 now says ±2k lines of Kotlin classes (was 800+ lines of XML). Layout of slide 5 tidied: title on one line, body 36 px.
- Surabaya demo (Budi, 11 Dec): the report `visual-diff-report-own-account.html` plus the OCTO Compose Designer, as in Depok. No app demo. The app demo may be prepared for Bandung.
- Stage timer: reach slide 6 at 6:30, slide 14 at 15:30, start the demo at 20:30 (after slide 16), back on slide 16 at 25:30.
- Old slide numbers in older notes (old → now): 1→1, 2→2, 3→3, 6→4, 5→5, 8→6, 10→7, 11→8, 9→9, 16→10, 13→11, 14→12, 17→13, 18→14, 19→15, 20→16, 22→17, 21→18, 24→19, 25→20.

### Open items
- Budi: rehearse (night of 11 Dec) and read all 20 speaker notes aloud once. Claude rewrote every note on 11 Dec for the final 20 slides. The older item "review the notes of slides 1 to 12 and 14" came from 5 Dec and used the old 26-slide numbers, so it no longer applies (Budi asked, 11 Dec 2026).
- Before showing the Compose Designer live: its top bar shows the API address, model and key fields (black boxes cover them only in the slide 10 screenshot).
- Bandung demo lines in the slide 16 speaker note: done 19 Dec 2026 (see the update at the top).
- Masks (Budi, 11 Dec 2026, settled): keep the blur on slide 13 and the black boxes in the slide 10 screenshot (`assets/contoh_compose_designer_masked.png`, three top-bar fields). These two are agreed privacy exceptions to the no-manipulation rule for screenshots; do not raise them again.
- Budi handles the ZIP himself. The bank name in `DESIGN.md` (line 3 and the package path near line 513) is optional for now.
- `_backup-nama-bank/` (original report HTML with the bank name in its header) is gone: Budi deleted it on 11 Dec 2026.
- Still off the slides: 99.4% and "zero production incidents" (no evidence). The 70% figure is the team's estimate.
- The 11 Dec cleanup: 25 Canva uploads trashed (Budi then emptied Trash); Claude deleted `Claude outputs/`, the teach leftovers (`reference/mvi-architecture.md` was kept for Q&A at first; Budi removed it later the same day, see below) and 36 unused files in `assets/`, on Budi's request.
- `wayfinder/` is in git since 11 Dec 2026 (Budi: it may still be needed). It stays private: leave it and `CONTEXT.md` out of the organizer ZIP.
- Second cleanup, evening of 11 Dec 2026 (no slide, speaker note or lock changed in Canva):
  - Git: Budi cleaned up `main` himself (only branch `main`, history rewritten) and now commits by hand. Claude does not commit; it may change files only when Budi asks, and then leaves them uncommitted. `.gitignore` (Budi, 11 Dec 2026) ignores `.DS_Store`.
  - Canva: no unused upload of this deck is left. `compose-own-account` (MAHcJR52vqg) is the screenshot in the phone on slide 11 and stays. `road-to-depok-1/2` and `mentoring-gcp-1/2` were not used by this deck; Budi deleted them (checked on the first page of uploads, 11 Dec 2026). No duplicate copy of the 2026 deck exists; the template and the 2025 decks stay.
  - Repo, deleted by Budi: `assets/sample_own_account.png` (the Figma input; he can export it again from Figma), `reference/mvi-architecture.md` (Budi answers MVI questions himself). A deleted `assets/title_illustration.png` was restored, because `SLIDES.md` slide 1 uses it.
  - Compose Designer demo (Surabaya): Budi plans to upload `assets/compose_own_account_fixed.png` (the finished Jetpack Compose screen) instead of the Figma input. Not tested yet: try it once in rehearsal. Frame it as "how close can the designer get to a finished screen", since the audience may ask why we feed it a screen that is already Jetpack Compose. The slide 10 screenshot was made from the Figma input, so the live result will look different.
  - `SLIDES.md` slide 3: the diagram is now inline SVG with the Canva positions, colors and text, and the two lines below it match Canva (left-aligned, black, red link). GitHub does not show inline SVG; Marp with HTML on does. So `assets/artemis/artemis_architecture_diagram.png` is no longer used by `SLIDES.md` and Budi may delete it (only an old note in wayfinder ticket 0003 names it).
  - Check, 11 Dec 2026: the text and speaker notes of all 20 Canva slides match `SLIDES.md` and `SPEAKER-NOTES.md` word for word. Differences are format only (slide 12 numbers sit in separate circles in Canva; stage directions in `SPEAKER-NOTES.md` sit outside the quotes). Layout was not compared slide by slide.
  - Budi moved `visual-diff-report-own-account.html` into `assets/` (11 Dec 2026), so the repo root holds only Markdown files. The report embeds all its images, so it still opens from there. Older notes that name the report without a folder mean `assets/visual-diff-report-own-account.html`.
  - Budi tidied the repo again (11 Dec 2026, late): he deleted `assets/artemis/artemis_architecture_diagram.png` and moved `artemis_console_labeled.png` and `.svg` from `assets/artemis/` to `assets/` (files unchanged), so the `assets/artemis/` folder is gone and `assets/` is flat. Root now: the Markdown files, `.gitignore`, `assets/`, `wayfinder/`. `SLIDES.md` slide 2 (line 134 and the note on line 120) now points to `assets/artemis_console_labeled.png` (Claude, on Budi's OK, 11 Dec 2026). Older notes that name `assets/artemis/...` mean the same files in `assets/`.
  - Final check after Budi's push (11 Dec 2026, commit 2264a2f "Update CONTEXT.md file", `main` = `origin/main`, working tree clean): repo has only the Markdown files, `.gitignore`, `assets/` (14 files, flat) and `wayfinder/` (17 files); all 13 images `SLIDES.md` uses exist. Canva: 20 slides unchanged since the afternoon check; all 326 text runs in JetBrains Mono; 16 images; device mockups and their screenshots locked on slides 2, 10, 11 and 13; text and speaker notes still match `SLIDES.md` and `SPEAKER-NOTES.md` word for word (format-only differences as noted above). Leftovers: `OUTLINE.md` line 34 no longer names the deleted `assets/sample_own_account.png` (Claude, on Budi's OK, 11 Dec 2026: it now says the live demo uploads `assets/compose_own_account_fixed.png`); Budi set the upstream with `git branch -u origin/main`; `DESIGN.md` still has the bank name (line 3 and near line 513), optional until the ZIP.
  - `assets/report_e2e_*.png` hold JPEG data under a .png name, so Finder shows no preview. Leave them as they are.
  - Keep in the repo: `CONTEXT.md`, `DESIGN.md`, `README.md`, `SLIDES.md`, `SPEAKER-NOTES.md`, `wayfinder/` (Budi: for brainstorming again after the talks, if the slides need changes), the report HTML, every image `SLIDES.md` uses, and the SVG sources in `assets/`. Delete after Bali: `OUTLINE.md`. Keep `DEVFEST-SLIDE-TEMPLATE.md` (Budi, 11 Dec 2026: he may use it to rebuild the template on another presentation platform).
- Older slide-by-slide logs are at the end of this file ("Archive").

### Rules from Budi (all still in force)
- Rules for the Canva edits (Budi, 10 Dec 2026):
  1. Illustrations: first use the screenshots and images in `assets/`. Build an illustration natively in Canva only when no asset fits and Budi does not approve one.
  2. Resources outside `assets/`, used only when Budi asks: `visual-diff-report-own-account.html` (example Artemis report and demo; keep until Bali). `artemis-standalone.png` and `token-usage-compose-designer.png` were deleted on 11 Dec 2026 (Budi asked); restore from git commit 6192f13 if needed (the older a131f24 is gone: Budi rewrote the history of `main` on 11 Dec 2026).
  3. Speaker notes: after Canva edits are approved, update `SPEAKER-NOTES.md` first, then the Canva notes, then sync `SLIDES.md`.
  4. Run `impeccable:impeccable` on every illustration we made ourselves (Canva or SVG), not on screenshots.
  5. ZIP for organizers (Budi makes it): public are `README.md`, `SLIDES.md`, `OUTLINE.md`, `SPEAKER-NOTES.md`, `DEVFEST-SLIDE-TEMPLATE.md`, `DESIGN.md` (bank name removed), the assets the slides use and the report HTML. Private: `CONTEXT.md`, `wayfinder/`. The GitHub repo stays private (forked from teammate derohimat); a demo app may go into a new folder in this repo.
  7. Colors (Budi, 10 Dec 2026): the DevFest template stays as it is (wordmark, braces, globe, pills, backgrounds, GDG logo); it is the event default. Slide content, including our own illustrations and anything drawn natively in Canva, uses the OCTO semantic tokens in `DESIGN.md`. Check contrast with the `DESIGN.md` rule (icons and large text 3:1, text 4.5:1). Icons are drawn as shapes or SVG paths, never typed as text glyphs (Impeccable craft floor).
     - Answers (Budi, 10 Dec 2026): the colored header pills and step/PR boxes on slides 8 and 12 come from the DevFest template, so their colors stay. Code blocks keep the Monokai style, now written down in `DESIGN.md` section "Code blocks (slides)". Answered (team via Budi, 10 Dec 2026): in the OCTO Compose Designer only the native preview renderer uses Kotlin/Wasm; the rest is HTML/CSS/JS. Reason: the native renderer needs the OCTO `core:ui` module, the team is not sure a compiled build of it is safe to make public, and `core:ui` still depends on many other Android modules. So the slide 10 bullet must not say the designer is Kotlin/Wasm; the screenshot shows the "Legacy (HTML/CSS)" renderer. The `core:ui` reason is internal and stays off the slides. Budi (10 Dec 2026): keep Kotlin/Wasm on slide 10, since the audience sees it in his live showcase of the designer; the wording must tie Kotlin/Wasm to the native preview renderer only (proposal: "No app build needed: its native preview renders in the browser with Kotlin/Wasm."); wording agreed by Budi 10 Dec 2026.
  - Earlier rules (layout, JetBrains Mono, and the rest of this list) still apply where they serve the Canva edits.
- **Never manipulate original screenshots from the app** (Budi, 11 Dec 2026): no painting over, erasing or retouching, in the repo, the report or Canva. The "BY CIMB NIAGA" logo on the receipt screenshots (slides 16 and 17, and the report) is part of the original and stays. The "no CIMB Niaga name on slides" rule applies to text we write.
- Edit directly in Canva and commit, so Budi sees the change. Do not regenerate a pptx.
- Ask questions as a numbered list, each with a recommendation.
- Fonts: all text in **JetBrains Mono** (fontRef `YAFdJksXcAk,0`). New text from `add_text` arrives in Arimo, so fix it in the Canva app (bundle `com.canva.CanvaDesktop`): marquee-drag around the element from empty card area, click the font picker at (380,117), choose JetBrains Mono at (173,428), close the panel at (372,168), press Escape.
- Visible space between bullets. Text fills the card, no big empty space below. If the text does not fill the layout, make the text bigger (not only the gaps) so it fills or tightens the layout (Budi, 10 Dec 2026). The same goes for our own native Canva illustrations and for screenshots on slides: size them up to fill the layout. In every case nothing may overlap: other elements, the template notch, the GDG logo.
- Notch: right of x≈1358, text must end above page y≈810 to 815 (notch edge ≈843). Left of x≈1286, text can go to about 960.
- Source lines: bold, "Source: <link>", only the URL in brand red and linked.
- Sub-bullets: hollow circles, smaller than the 34px main bullets (22.7px on slide 5; they may grow so the column fills the card, 28px on "How it works", now slide 5), an empty line between them.
- Bold text (Budi, 10 Dec 2026, his writing style): words may be bold, but the punctuation at the end, the full stop that closes a sentence, stays regular weight. Bold only the words. A colon after a bold label ("Observe:") may stay bold. Partial bold needs the Canva app (the MCP formats whole text boxes only).
- Phone mockup slides: the screenshot fills the phone screen, no side gaps.
- Locks (Budi, 11 Dec 2026, his preference): he locked the device mockups together with the screenshots inside them on slides 3 (laptop), 10 (designer window), 11 and 13 (phone). Screenshots without a device frame (slides 15 to 17), text and code blocks stay unlocked. Keep these locks; say so before unlocking any of them, and lock again after an approved edit.
- Transfer Own Account screenshots come from a staging test account, so no blur.
- Names: "Jetpack Compose", "POs", "OCTO Ink", "Firebase Remote Config", "components" (not "parts"), "OCTO Compose Designer" for the tool on slide 10 (https://rnd-omo-compose-designer.web.app), the code generator; the storybook page is on no slide (Budi 9 Dec 2026, replaces "OCTO Storybook" of 7 Dec 2026). The team also uses Flagr for the remote toggle, but the deck names only Firebase Remote Config (Google event, Budi 7 Dec 2026). "App Debug Tools" is a different switch (Budi 9 Dec 2026): it works only in debug builds and is used by developers and QA, while Firebase Remote Config works outside debug mode too. Artemis taps the App Debug Tools switch.
- Do not use: the word "flow" (use "journey"); the CIMB Niaga name on slides; "PrimaryButtonAV" (say "a different OCTO Ink component"); OpenAI or GPT-4o (Google event, Budi is a GDE: say "another model" or "another API key").
- Numbers: round them (70+, 10+). Never show a number from experience as if it was measured.
- Keep SLIDES.md, OUTLINE.md, SPEAKER-NOTES.md and this file in sync with Canva after every approved change.
- When running checks, print counts (for example `new=0 old=3`), because grep returns exit code 1 on zero matches and that looks like an error.

### Artemis facts to keep straight
- Profiles: Flash and Pro. The team used **Pro** only.
- **How the team got to Artemis over MCP (Budi, 8 Dec 2026; replaces the older model and fallback lines here).** This is the team's own experience of how they came to run Artemis, not part of how Artemis checks, compares or verifies the screens:
  1. The engineers first ran Artemis standalone (the Python app, prompting through the browser web console), on Gemini 3.5 Flash-Lite (`gemini-3.5-flash-lite`).
  2. To get past the errors in standalone runs, the team set another model (GPT-4o) as the fallback. The official setup is in `artemis.jsonc`; a SKILL written by the team adds to the workflow and the fallback. On slides say "another model", never GPT-4o or OpenAI.
  3. When both still failed, the team switched to running Artemis over MCP, driven by Antigravity.
  - Budi's view (8 Dec 2026): running Artemis over MCP gives better results than standalone. The README does not say this; it lists four usage modes (Web Visual Test Console, MCP Server, CLI, Python SDK) and compares none. On slides it is our experience, not a measurement.
  - Settled with Budi (8 Dec 2026): the model is `gemini-3.5-flash-lite`; `artemis.jsonc` is the official setup and the team SKILL is used on top for workflow and fallback; the older order (MCP calls from the start) is no longer valid.
  - In the deck (Budi, 8 Dec 2026): the story stays on slide 18 ("What we learned from Artemis") as a lesson, with the narrative rewritten to these three steps. Slide 4 keeps the original README diagram, its title and source line, with no extra line (Budi, 8 Dec 2026: the MCP choice is told on slide 18, Lessons Learned). The README (copy of 1 Nov 2026) does not say MCP is more accurate than standalone; the closest text is the "Mount Behavioral Rules for AI Agents (Highly Recommended)" step, about a rules file for AI coding assistants. The "better over MCP" view is the team's experience after the 429 and fallback story (Budi, 8 Dec 2026), not a README claim: on slide 18 write it as our experience. "More reliable than standalone, in our runs" goes on slide 18 only once the team gives a concrete example of the standalone failures. Do not present the story as one of the ways Artemis checked the screens.
- ADB (Budi, 9 Dec 2026): ADB commands to the emulator are fine and are used; only ADB to a real phone is blocked on work machines. The journey test Antigravity generated (Python, `uiautomator2`) finds elements by test tag first, then text, then fixed coordinates.
- Why Antigravity drives Artemis (Budi, 9 Dec 2026): Antigravity reads the codebase, so the test code it generates matches the real test tags. This sits next to the 429 story, it does not replace it.
- "Artemis checks, Antigravity measures": Artemis compares the XML and Jetpack Compose screens by looking at them; Antigravity measures each component's position (UIAutomator over ADB) and writes the report.
- Result: components at most 3 dp from the XML position (largest move 2.7 dp).
- Report file: `visual-diff-report-own-account.html` ("Receipt Side by Side" image, bounds "Matched (dTop ≤2.7dp)", E2E "100% Pass", receipt rows "Identical"). It does not contain 99.4%.

### Tool notes
- Canva MCP: `read-design` with a transaction, then `edit-design` with `keep_open`, then a separate `finalize: commit` call. `format_text` cannot set a font. `replace_shape` needs closed paths. Locked elements cannot be edited, and the API cannot lock.
- Upload an image: `create-upload-url`, then `curl -X POST -H "Content-Type: application/octet-stream" --data-binary @file URL`.
- Repo on the device shell: `$HOME/mnt/artemis-sample`. Deleting needs Budi's permission prompt; ask first.
- Memory also holds these rules (`/preferences.md`, `/areas/devfest-artemis-talk.md`).

### File map
- `CONTEXT.md`: this file. Decisions, rules and the history of every slide.
- `SLIDES.md`: slide text synced from Canva, with a speaker note comment per slide.
- `OUTLINE.md`: one row per slide with status.
- `SPEAKER-NOTES.md`: English notes, one short note per slide, 1 to 20.
- `assets/report_receipt_xml.png`, `assets/report_receipt_compose.png`: receipt images used on slide 17.

---

## 🎯 Executive Summary & Context

This handoff package contains the complete technical narrative, visual assets, speaker notes, and presentation slides for the keynote **"Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App"**. 

In high-consequence core banking applications like **CIMB Niaga OCTO Mobile** (`[OMO]` & `[SYA]`), modernizing from legacy Android XML views to **Jetpack Compose** cannot follow the loose, trial-and-error approach common in greenfield startups. With millions of active users, zero-downtime requirements, strict banking compliance, and an 18+ GB RAM monorepo, visual regressions or state flickers destroy customer trust.

This presentation tells the story of how our engineering team solved this challenge by creating a **resilient, AI-accelerated modernization pipeline** built on three pillars:
1. **SSoT OCTO Ink Design System**: 41 Atoms and 106 Molecules (storybook, 2 Dec 2026) providing mathematical consistency.
2. **Grounded AI with Executable Skills**: Machine-readable runbooks in `.agents/skills/` that turn LLMs into deterministic compilers.
3. **Google Artemis Autonomous Mobile Testing**: Multimodal agent running on physical Android devices with a 3-tier LLM fallback, generating pixel-by-pixel differential heatmaps and 100% end-to-end verified transaction flows.

---

## 🏛️ The 4 Core Technical Pillars

```mermaid
flowchart TD
    subgraph Pillar1["1. Design System & UI Architecture"]
        DS["OctoInk Design Tokens\n(core-ui-reference.json)"] --> AT["41 Atoms & 106 Molecules"]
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
| **03** | **Act 1**: The UI Migration Paradox & OctoInk North Star | OctoInk Token Blueprint | The developer desire for Compose vs banking demand for zero regression; resolved by 41 Atoms & 106 Molecules. |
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
2. **Q: How does Artemis find the differences between the XML and Jetpack Compose screens?** (corrected 4 Dec 2026)
   - *Answer*: "It does not compare pixels. Artemis sets Debug Tools to XML and takes a screenshot, then sets it to Jetpack Compose and takes a screenshot of the same screen. The report puts both side by side in a table, and a senior engineer or solution architect compares them. Artemis finds buttons and inputs through the test tags we added." The earlier answer (heatmaps, masking dynamic fields) had no evidence from the team and was removed.
3. **Q: What if the Gemini API runs out of quota during testing?** (corrected 4 Dec 2026)
   - *Answer*: "That happened to us. Artemis only lets you set the model. When Gemini returned error 429, we switched to a second API key, and when that ran out too, Antigravity finished the test with its own quota through Artemis MCP and adb. It was a workaround in our Antigravity workflow, not an automatic fallback in Artemis."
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

### 1. Presenting with Canva (Recommended)
Open the master presentation URL:
`https://canva.link/93osbnqqvrlr7pw`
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
- **AndroidWorld sources (moved from RESOURCES.md, 10 Dec 2026).** Paper: "AndroidWorld: A Dynamic Benchmarking Environment for Autonomous Agents" (ICLR 2025), https://arxiv.org/abs/2405.14573. Its best baseline agent completed 30.6% of tasks, so "99%+ on AndroidWorld" is the Artemis project's claim, not the paper's. Benchmark repo: https://github.com/google-research/android_world. Artemis issues: https://github.com/google/artemis/issues. MCP details: `mcp_server/README.md` and `mcp_server/rules.md` in the Artemis repo (not yet read).
  - What: open-source Android automation that turns plain-language instructions into device actions.
  - Who: the `google` GitHub organization, Apache 2.0. The page does not say whether it is an officially supported Google product, so the slide must not claim it.
  - Where: real or emulated Android devices. It connects to IDE assistants over MCP. It installs an accessibility helper on the device.
  - When: no release version is stated. The roadmap lists iOS support and Android Studio integration.
  - Why: reliable automation of tests and everyday tasks. The 99%+ AndroidWorld result is the project's own claim.
  - How: a model observes the screen, decides and acts in a loop. Flash is fast and reactive. Pro adds a Planner, an Operator and a read-only Checker. It needs Python 3.12+, ADB and a device or emulator.

### Findings from the asset review
Opened all 19 files in `assets/` on 24 November 2026.
- **Counts.** Superseded on 2 Dec 2026: the live storybook shows 41 atoms and 106 molecules (147 components). See "Slide review (2 December 2026)" below. Older drafts said 31/59, then 39/91.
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

---

## Session Handoff (28 November 2026): read this first

This section replaces the older "Focus of the next session" and the 18-slide table above. Where they disagree, this section wins. Start the next chat from here.

### Goal
Finish the DevFest talk deck. `SLIDES.md` (Marp) is final content (26 slides). The final deck is built in Canva, edited directly in the Canva desktop app (or Canva tools), not as a regenerated pptx.

### Talk facts
- Event: Google DevFest 2026 in four cities: Depok, Bandung (19 Dec 2026), Surabaya, Bali. The template's "Editable Location" pill becomes "Google DevFest 2026".
- Title: Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App.
- 30 minutes including Q&A (about 22 minutes talking). English only. Audience about 80% college students, 20% professionals.
- Spine: "How might we judge the result?" with four rungs (IDE previews, browser storybook, Firebase Remote Config toggle, Artemis on a real phone), after an Artemis introduction (5W1H) and before lessons learned.
- Antigravity (AG) is the AI agent running Artemis. Gemini and Antigravity are selling points.

### Done in this session
- `SLIDES.md` rewritten in the DevFest template look (JetBrains Mono, off-white background, white card with dark outline, pastel pills and cards). 26 slides, each with a hidden `<!-- Template: slide N -->` comment naming the Canva template slide to copy. Rendered and checked as PNGs with marp-cli.
- Slide map: 1 Title (template 6) | 2 Why migrating a banking app is hard | 3 What is Artemis | 4 Who built it, where it runs | 5 How it works | 6 Inside Artemis: two runners, one engine | 7 How might we judge the result? | 8 OctoInk | 9 Stateless screens, previews, test tags | 10 Why raw prompts fail, executable skills | 11 11-step XML-to-Compose flow | 12 OCTO Widget | 13 Transfer Own Account | 14 Four-part blueprint | 15 Every state checked in IDE | 16 Browser storybook | 17 Remote toggle (Firebase Remote Config) | 18 How we run Artemis | 19 Same screen old vs new | 20 The full flow | 21 Optional live demo | 22 Where Artemis needed help | 23 Results | 24 Lessons learned | 25 Quote | 26 Thank you (template 44).
- `OUTLINE.md` (team review copy), `MISSION.md`, `wayfinder/MAP.md` and ticket 0004 updated to match.
- New assets: `assets/blueprint_four_parts.png/.svg`, `assets/title_illustration.png/.svg` (transparent), `assets/artemis/*` (banner, UI showcase, architecture diagram, cropped console shot, workflow shots from the Artemis repo, each needs a source caption). App screenshots in `assets/` are English.
- Canva: opened the DevFest Slide Template with computer use and checked it against `DEVFEST-SLIDE-TEMPLATE.md` (matches: 71 slides, 1920x1080). Made a copy named exactly **Google DevFest 2026** (design id `DAHcIYcDxn0`, edit URL https://www.canva.com/d/aXJjBuxMv2bc-0S). It is still an untouched copy of the template (71 slides). The original template was not changed. One stray sticky note on slide 1 was undone.

### Next steps
1. In the Canva desktop app, duplicate and reorder template slides to match the 26-slide map and the template comments in `SLIDES.md`.
2. Fill in the text (humanizer and no-ai-slop already applied to `SLIDES.md`; do not change the Results numbers, they come from the team).
3. Insert illustrations that blend into the slide. No pastel-red placeholder frames and no "Right click and replace image" text. Add a source line for every image.
4. Delete the pink guide slides (1, 16, 30) and all unused template slides, and clear template speaker notes.
5. Slide 26 needs `assets/octo-logo.png`, wordmark only ("OCTO", no "Mobile"). Not created yet. Either use the existing Figma exports (user must say "go") or the user exports it himself. The Figma connector is off by user's instruction unless he re-authorizes. Figma: file key `vEIgSeBzCFAU7cQOSYMmQf` (OCTO Mobile Design System V1.3), node 282:6793 (OCTO Illustration), logo group 2425:11132.
6. Optional: merge slide 5 into slide 6 (recommended, not approved). Decide the cut list for 30 minutes (26 slides is about right to the user, he expects around 25).
7. Later: rewrite `SPEAKER-NOTES.md` in English for the final slides (on hold, currently Indonesian, 18 slides). Then GLOSSARY and a learning record if wanted.

### Tool notes
- Canva tools (`edit-design`) can change text, images, shapes and order but cannot duplicate slides. Duplicating is done in the desktop app.
- Computer use: use the background `computer_app_*` tools with `app: "com.canva.CanvaDesktop"`. The key tool takes `combo`. Typing without a focused text field creates a sticky note on the canvas, so click the field first (the design title field works by clicking its on-screen position).
- Marp render: `marp --no-stdin ... </dev/null`. Class selectors on `section` must be written `section.title-slide`. `device_stage_files` copies can be stale: recommit from a renamed staged copy to overwrite.
- Device VM: project at `$HOME/mnt/artemis-sample`.

### Rules from the user
- Ask questions as a numbered list with a recommended answer. Short targeted edits, no whole-file rewrites.
- Always run `humanizer:humanizer` and `no-ai-slop` on slide text.
- English only in every slide and image. No word "Act" in slide titles. "Remote Config" must read "Firebase Remote Config".
- Show only what the Artemis README supports, or label it "we built". Every image needs source details.
- Canva file name must be only "Google DevFest 2026". Edit directly in Canva.
- Bank and OCTO names stay out of slide text (the OCTO logo on the thank-you slide is fine). Exceptions chosen by Budi: slide 16 title "OCTO Storybook: a Jetpack Compose Designer" and caption "OCTO Storybook overview page" (3 Dec 2026); slide 17 caption "OCTO App Debug Tools" (4 Dec 2026).
- Do not use the word "flow" in deck text (titles, headings, bullets). Budi calls the form → summary → receipt sequence one "journey" (Budi, 4 Dec 2026: "We agree to not use the term flow"). Slide 14 card 4 was changed with Budi's OK (4 Dec 2026) to "Complete New Journey" and "A user goes through input, summary and receipt without leaving the new screens".
- The Transfer Own Account screenshots (recipient name, account number, transaction ID, reference number) are from a test account on staging, so they do not need blurring (Budi, 4 Dec 2026). Still keep the CIMB Niaga name out of slide text.
- Never show internal security or debug options on a slide (for example the Debug Tools rows for PIN screenshot security, threat-protection vendor, network inspector, FCM token). Blur them in screenshots (Budi agreed, 4 Dec 2026).
- SPEAKER-NOTES.md is written in English (Budi, 3 Dec 2026). The slide 15 and slide 16 sections are English now; the rest is still Indonesian.
- Round real project numbers on slides (Budi, 2 Dec 2026): show "70+ unit tests", not the exact 74, and "20+ old files", not 24. Slide 14 lines in SPEAKER-NOTES.md and SLIDES.md updated to 70+ (2 Dec 2026). SLIDES.md Results (slide 23) still says "74 of 74 unit tests pass"; Budi agreed (2 Dec 2026) to change it to 70+ too, but later, when we review slide 23 (SLIDES.md and the Canva slide).
- Full stops (Budi, 3 Dec 2026): on one slide, the bullets and the footnote either all end with a full stop or none do. Slide 15 uses full stops.
- Phone mockups (slides 13 and 17, and any new one): the app screenshot fills the phone screen with no side gaps. Fit the frame to the screenshot (body 395.4x824.8 at 1069.5/127.6, screen and screenshot 350.2x779.6 at 1092.1/150.2) rather than cropping the screenshot. Done on slides 13 and 17 (2 Dec 2026).

---

## Slide review (2 December 2026)

Canva deck: "Google DevFest 2026", id `DAHcIYcDxn0`, 26 slides, short link https://canva.link/93osbnqqvrlr7pw. Slides are reviewed one at a time; the next slide starts only after Budi approves the current one.

### Status
- Approved: slides 1 to 20, 22, 23 and 26 (slides 8 to 14 approved 2 Dec 2026, slide 15 approved 3 Dec 2026, slides 16 to 19 approved 4 Dec 2026, slides 20, 22 and 23 approved 5 Dec 2026; slide 23 approved for now, with point 1 still on hold; slide 26 approved again on 5 Dec 2026 after the second look). Deck ready for the first city (5 Dec 2026).
- Slide 20 keeps its quota bullet; slide 22 card 3 repeats it on purpose as a recap (Budi, 5 Dec 2026).
- On hold (Budi, 5 Dec 2026): slide 23 point 1. Budi is asking his team for sources for 70% shorter turnaround, zero production incidents, 100% token compliance, 100% coverage and 99.4%+ visual match. Skip it for now; add a number back to slide 23 only when the team gives a source.
- Hidden and skipped for now (Budi hid them in Canva himself, 5 Dec 2026): slides 24 and 25. Slide 24 "Lessons learned" overlaps slide 22 "What we learned from Artemis"; decide later.
- Skipped for now: slide 21 (optional live demo). Budi has no time to make the demo before the first city talk (5 Dec 2026); revisit later.
- OUTLINE.md (team review copy) synced on 4 Dec 2026: rows 1 to 16 match the Canva slides; rows 17 to 26 still hold the old draft. Keep OUTLINE.md in step with each slide as it is approved.
- Slide 26 (approved 5 Dec 2026, Budi re-locked it): quote removed (revisit a closing quote on slide 25 later), name and role removed (they repeat slide 1), "Thank you" now 120px and "Questions and discussion" 48px, centred in the card (text block 604 to 823), OCTO logo moved to top 599.5 so it stays centred on the text. Everything on slide 26 is still unlocked; the Canva tools cannot lock, so Budi re-locks it himself. Speaker note added: "Thank you for listening. I'm happy to take your questions now."
- SPEAKER-NOTES.md rebuilt on 5 Dec 2026 to match SLIDES.md: one English section per deck slide (1 to 26). Slides 13, 15 to 20, 22, 23 and 26 keep their approved scripts; slides 1 to 12 and 14 got new short English scripts built only from the slide text (Budi has not reviewed these yet); 21, 24 and 25 are marked skipped or hidden. The old Indonesian draft is gone. The same scripts were copied into the Canva speaker notes for slides 1 to 20, 22, 23 and 26 (5 Dec 2026), so Canva notes, SPEAKER-NOTES.md and the SLIDES.md speaker-note comments all match. Slides 21, 24 and 25 have no notes (skipped or hidden). Slide 19's Canva note and script now say "a new OCTO Ink component" instead of the real component name.
- SLIDES.md slides 1 to 14 were rewritten from the Canva text on 5 Dec 2026 (they still had the old draft wording). Every text line on Canva slides 1 to 23 is now found in SLIDES.md.

### Slide 8: "A design system that AI has to follow" (current text)
- Left heading "The migration problem":
  - Developers want declarative UI with Jetpack Compose, instant previews and reusable tokens.
  - The bank needs the same look as the XML screens, no broken transactions, and every screen built on OCTO Ink.
  - To move 500+ screens without layout regressions, we use one source of truth for design, and AI that has to follow it.
- Right heading "The OCTO Ink design system":
  - Foundation tokens: color palette (maroon, grey), typography, sizes, borders. ("maroon" in #780000, "grey" in #73767A.)
  - Atoms (40+): buttons, text, radio buttons, icons.
  - Molecules (100+): information boxes, payment cards, number pads, receipts.
- Footnote in a light grey box (#f1f3f4, 24 px): two bullets defining atoms and molecules, then the italic line "The numbers show how many of each OCTO Ink has."
- Layout: both columns 755 px wide (x 170-925 and 965-1720), 32 px bullets, rows start together at y 305, 449 and 593.
- Removed: the "Slot APIs keep the render tree flat" bullet (jargon, hard to defend).

### Slide 9: "Screens built to preview and test" (approved text)
- Left heading "Stateless UI" (34 px bullets, tops 308 / 491.7 / 631.4 / 771, even gaps):
  - A screen gets two inputs: read-only UI state and callbacks for user actions. ("read-only" uses a non-breaking hyphen.)
  - It needs no ViewModel or anything else from the app.
  - With mock data, it previews in Android Studio without a device.
  - Each button and input gets a test tag, such as **btn_continue**, so Artemis can find it.
- Right heading "One function, multiple previews": Monokai code box (#272822, x 920-1720, y 300-790), 22 px code. Comment "// Light, dark mode and large text"; preview names "Light Mode", "Dark Mode", "Large Text" (fontScale 1.5f).

### Slide 10: "From raw prompts to executable skills" (approved text)
- Left heading "Why raw LLM prompts fail":
  - It uses standard Android widgets from outside OCTO Ink, such as **androidx.compose.material3.Button**. (Keep the full name; it caps the left column at 34 px.)
  - It skips OCTO Ink tokens: wrong colors, fonts and spacing.
  - It lets the status bar or keyboard cover buttons and text. (Explain "edge-to-edge" in the talk if needed.)
  - It doesn't match the XML screen, so we rewrite it by hand.
- Right heading "What a SKILL.md offers" (Budi's wording):
  - Skills are step-by-step guides that the AI reads and follows. (Skills may be local or shared; the slide does not say "in Git".)
  - They give the AI a list of all OCTO Ink tokens and components. (core-ui-reference.json, not named on the slide on purpose.)
  - The AI learns the context and checklist before updating code.
  - The AI may only use OCTO Ink widgets to build screens. (The old "global builds" rule was dropped.)

### Slide 11: "XML to Jetpack Compose in 11 steps" (approved text)
- Column headers (centered in their pills): Audit | Plan | Convert | Test and Release (Budi's capital R).
- Audit: 1. Choose an XML screen to migrate. 2. Analyze the XML view hierarchy. 3. Capture the XML screen with Artemis as the baseline.
- Plan: 4. Prepare the migration plan. 5. Map OCTO Ink tokens: colors, typography, sizes.
- Convert: 6. Migrate the layout to Jetpack Compose. 7. Check in @Preview that it matches the XML screen.
- Test and Release: 8. Use Remote Config to switch between XML and Jetpack Compose. 9. Build and test only the changed module. 10. Compare the XML and Jetpack Compose screens with Artemis (a screenshot comparison, not an A/B test). 11. Keep the old XML screen as a fallback.
- Layout: step text 28 px, cards 140 px tall with 18 px gaps, text centered in each card, all columns top-aligned at y 315 (Budi rejected centering the shorter columns).

### Slide 12: "Home screen widget, about 90% AI-built" (approved text)
- Heading "What AI built"; bullets 32 px, line height 1.2, y 308-900, about 44 px gaps:
  - Built with Jetpack Glance, the Jetpack Compose library for home screen widgets.
  - One-tap shortcuts for QRIS Tap (NFC), transfers and bill pay.
  - An in-app settings screen to pick the shortcuts, built on OCTO Ink tokens. ("600+ lines" dropped; it came only from SPEAKER-NOTES.md line 118.)
  - It fixed a crash on Android 16 by drawing the icons as images ahead of time.
  - Delivered in 2 days, instead of 2 to 3 weeks by hand.
- Source line removed (Budi). Widget screenshots kept as they are (original app screens, OCTO logo and Indonesian labels).

### Slide 10: layout exception (Budi, 2 Dec 2026)
- Only on slide 10, the two columns do not line up row by row. Each column has its own even spacing: headings at y 226, bullets start at 294, line height 1.2. Left gap 80 px (294-894, fills the card), right gap 53 px (294-774, clear of the notch). Every other slide keeps rows aligned across columns.

### OCTO Ink facts (storybook, read 2 Dec 2026)
Source: https://rnd-omo-compose-designer.web.app/storybook (Compose Designer Web; Budi treats it as an assistant for non-developers, as on slide 7, not only a storybook).
- 41 atoms, 106 molecules, 147 components. About 22 of the 106 molecule entries are `...Preview` functions, so slides round to "40+" and "100+".
- Foundation tokens: 90 colors, 27 typography styles, 116 sizes (Size, Radius, Space, Elevation), 5 borders. Color families include Maroon (Maroon3 #780000), Yellow (Yellow1 #FEC300) and Grey (Grey6 #73767A). DESIGN.md has no yellow; the storybook is the newer source.
- Code names: tokens are `OctoColor`, `OctoSize`, `OctoTypography`; atoms end in `AV` (`PrimaryLargeButtonAV`, `TextAV`, `RadioButtonAV`, `IconAV`); molecules end in `MV` (`InformationBoxMV`, `PaymentCardMV`, `NumPadMV`, `ReceiptMV`). Names such as `OctoButton`, `AccountSelector`, `AmountInput` and `TransactionCard` do not exist.
- The storybook's usage examples import from the bank's package name. Do not screenshot component pages for slides.
- The search box still says "Search 130 components" (stale UI text).

### Slide 13: "Use case: Transfer Own Account" (approved text)
- Title 40 px, 2 lines: "Use case:" / "Transfer Own Account".
- Bullets (28 px, line height 1.2, about 36 px gaps, tops 257/392/494/629/764):
  - Before: 800+ lines of XML, with layouts nested 5 levels deep.
  - Showing or hiding a section made the screen flicker.
  - After: a Jetpack Compose layout built with the OCTO Ink design system.
  - Uses OCTO Ink components: an account picker and an amount input.
  - Checked by Artemis on an Android emulator. (Changed 4 Dec 2026 from "on a real device": the team tests on an emulator.)
- Caption: "Transfer Own Account screen in Jetpack Compose", dark #1e1e1e bold 22 px (do the same on slide 17).
- No source line. Phone frame fitted to the screenshot (test accounts only).

### Slide 14: "How we split the migration into 4 steps" (approved text)
- Rebuilt as editable Canva shapes (was a PNG). Four boxes 382.5x520 at x 150/562.5/975/1387.5, top 250; headers 26 px bold, module labels 20 px dark, body 26 px, all JetBrains Mono (font set by hand in the Canva app; the API adds new text in Canva's default font).
- 1 Keep Existing Screen (in :app): Isolated 20+ legacy classes / Old and new screens behind Firebase Remote Config / Tests that check how the existing screen works
- 2 New Module (:feature:transfer:own-account): Transfer input screen built in Jetpack Compose / Screen state managed with MVI / All 70+ unit tests pass
- 3 Toggle Old/New Screen (in :app): The new screen opens the existing account picker / The app reads Firebase Remote Config and opens either the old or the new screen / Old screens still work
- 4 Complete New Journey (in the new module): Summary and receipt screens built in Jetpack Compose / A user goes through input, summary and receipt without leaving the new screens (changed 4 Dec 2026 to drop the word "flow"; Budi agreed)
- Caption (top 846): "We built the steps in a development environment. All 70+ unit tests pass, and the old screens still work."
- No source line.

### core-ui-reference.json (checked 2 Dec 2026)
- Compose Designer Web (https://rnd-omo-compose-designer.web.app) is a chat assistant: upload a screenshot, an XML layout or a text description; it writes Jetpack Compose Kotlin code (Copy, Export .kt) and shows a visual preview. It does not generate core-ui-reference.json (Budi, 2 Dec 2026).
- The designer loads `/core-ui-reference.json` from its own host. Top-level keys: colors (90), typographies (27), sizers (116), borders (5), components (147), plus `sourceModule: main-fe-application-android/core/ui`, `generatedAt: 2026-11-27`, and a `package` field with the bank package name (never show the raw file on slides).
- The file holds everything in the storybook: foundation tokens, atoms and molecules (Budi confirmed). The tool that generates it from `core/ui` is still unknown.
- Slide 16 fix: SLIDES.md says Compose Designer Web "extracts core-ui-reference.json from :core:ui". Reword: the file is generated from the `core/ui` module, and the designer and the skills read it. Done 3 Dec 2026: slide 16 now says "It reads the same OCTO Ink components that our AI skills use." and does not name the file.

### Test tags (confirmed by Budi, 2 Dec 2026)
- `automationTestTag` values sit on the screen's interactive elements, not on storybook component parameters. Examples: `btn_continue`, `et_amount`.
- Artemis prompts name them, for example "Tap the Continue button (btn_continue)" or "Enter 50000 into et_amount".
- Slide 9 bullet: "Each button and input gets a test tag, such as btn_continue, so Artemis can find it."

### Naming decisions
- "OCTO Ink" is the official design system name; keep it on slides. Code identifiers stay PascalCase. The bank's name never appears on slides.
- Slides use plain words for tokens and components (colors, typography, sizes, borders; buttons, text, icons), not code names.
- "POs" (Product Owners), not "PMs". "Jetpack Compose", not bare "Compose".

### Slide 9 / slide 15 split (agreed 2 Dec 2026)
- Slide 9 is the theory ("Screens built to preview and test"); slide 15 is the Transfer Own Account use case.
- When slide 15 is reviewed, remove its repeats of slide 9: "takes an immutable TransferUiState and emits user actions", "It has no framework dependencies.", "Every atom has an automationTestTag for Artemis.", "Dark theme and 1.5x font."
- Keep on slide 15: the "Components we preview" and "States we preview" lists, and the footnote about checking everything in Android Studio. (The old "hard states" list was wrong; see "Slide 15 current text" below.)

### Transfer Own Account screens: verified facts (3 Dec 2026)
- Checked against verified_form_own_account_filled.png, verified_summary_own_account.png and verified_receipt_own_account.png in assets/.
- Input screen: "transfer from" and "transfer to" account cards with an eye icon to show or hide the balance, an account dropdown (not a carousel), the amount field, a "Set schedule for this transaction" switch, and promo cards you can swipe (AUTO, RAV8, PROMO).
- No fee and no note on any of the three screens.
- Confirmation uses a PIN, not biometrics (Budi). The PIN screen comes from a shared module that every transaction uses, but it is still part of this journey, so slide 15 lists it (Budi, 3 Dec 2026).
- SLIDES.md slide 15 section rewritten to match the approved Canva slide, and the slide 15 speaker note now mentions the PIN step (3 Dec 2026). SLIDES.md slide 13 section (around line 503) still says "a Source of Fund carousel and a reusable `AmountInputField`"; sync it with the approved slide 13 text.

### Slide 15: "Every state, checked in Android Studio" (approved text, 3 Dec 2026)
- Left heading "Components we preview" (46 px bold):
  - Account selection with a balance you can show or hide.
  - Promo cards you can swipe.
  - PIN confirmation before the transfer is sent.
- Right heading "States we preview" (46 px bold):
  - Empty: no account selected.
  - Filled in: account selected, amount formatted.
  - Not enough balance: red alert banner from OCTO Ink.
  - PIN confirmation: the user enters a PIN.
- Footnote (30 px, not a list): "All of it checked in Android Studio, without launching the app."
- Every bullet and the footnote end with a full stop (Budi's own edit, 3 Dec 2026).
- Layout: bullets 40 px, line height 1.3. Left column x 170, width 780; right column x 1000, width 760. Bullet tops: left 320/454/536, right 320/402/536/670. Gaps between bullets 34 px; the right column ends at 770, above the notch.
- Removed: the slide 9 repeats, "Fee and note section that opens and closes" (no fee or note on the screen), and "biometric" (it is a PIN).

### Slide 16: "OCTO Storybook: a Jetpack Compose Designer" (approved text, 4 Dec 2026)
- Title (44 px bold, width 540, 3 lines): "OCTO Storybook:" / "a Jetpack Compose Designer".
- Bullets (28 px, width 540, tops 312 / 439.2 / 566.4 / 693.6, 22 px gaps, end about 835, above the GDG logo at 864):
  - No app build needed: it renders right in the browser (Kotlin/Wasm). (Budi, 4 Dec 2026: "20 minutes" and "under a second" removed. They came from the original Indonesian speaker notes in Deni Rohimat's handoff, commit fa548ad, 10 Nov 2026, with no measurement behind them. Do not reuse them unless the team measures the build time.)
  - Designers and POs review 140+ OCTO Ink components without Android Studio. (Budi, 3 Dec 2026: an estimate, not the exact 147 in the screenshot; written "140+", not "~140+", because "+" already says it is an estimate. Matches slide 8: 40+ atoms, 100+ molecules.)
  - It reads the same OCTO Ink components that our AI skills use.
  - Upload a screenshot, an XML layout or a description, and it writes Jetpack Compose code with a preview.
- Caption above the screenshot: "OCTO Storybook overview page", 22 px, #1e1e1e bold.
- Source under the screenshot (x 775.6, top 915): "Source:" in black bold, then "rnd-omo-compose-designer.web.app/storybook" in red #EA4335, bold, underlined, linked to https://rnd-omo-compose-designer.web.app/storybook. "Our own build at" removed.
- Canva speaker note: "Designers, POs, engineers and AI agents read the same catalog."
- Screenshot (3 Dec 2026): new capture of the storybook overview page, assets/octo_storybook_overview.png (1600x1000, Canva media MAHcqQHRLCA), shows 90 colors, 27 typographies, 116 sizes, 5 borders, 41 atoms, 106 molecules, 147 total. Fills the 1036.8x648 frame with no crop. Alt text "OCTO Storybook overview page". Taken in the built-in browser at a 1200x750 viewport, scaled 2x and stitched from four tiles.

### Slide 17: "Firebase Remote Config: switch screens easily" (approved text, 4 Dec 2026)
- Title (44 px bold, width 540, 3 lines). Budi asked for "Remote Config: ..."; the deck rule keeps the full name "Firebase Remote Config". Budi rejected "safely" (sounds like AI) and proposed "Easily to switch screen"; written as "switch screens easily" for grammar.
- Bullets (30 px, width 540, tops 310 / 468 / 626, end about 779):
  - Switch back to the XML screen remotely, without a new app release.
  - Staged rollout: turn on the new screen for a small group of users first.
  - Artemis taps the Debug Tools switch to open the XML or the Jetpack Compose screen. (Budi, 4 Dec 2026: "QA and Artemis" mixed a person and a tool; the slide now names only Artemis, and the speaker can mention QA out loud.)
- Removed: "Roll back to XML in milliseconds" (not true: the app picks up a change on its next fetch, and a rollback never happened) and "Canary rollout: 5%, 25%, then 100%" (Budi: call it a staged rollout).
- Code box moved out of the card, between the card and the phone: Monokai box #272822, stroke 3.7 #1e1e1e, 700x456 at 716.75/312 (33 px from the card and from the phone). Code 26 px (Budi asked for bigger code), line height 1.3, at 742/343, width 650, with slide 9 colors: comment #959077, @Composable and function name #a6e22e, fun #66d9ef, if/else/:: #ff4689, the rest #f8f8f2 (colored by hand in the Canva desktop app). First line: "// Set value from Firebase Remote Config" (Budi's choice, 4 Dec 2026, over "Value set in ..."). Budi: the function is how we support Firebase Remote Config.
- Phone moved to the right edge (body at 1450/127.6, screen and screenshot at 1472.6/150.2). Screenshot: assets/octo_debug_tools_blurred.png (Canva media MAHcvS0816o), the Debug Tools screen with every row below "Architecture Migration" blurred (security switches, a vendor name, Chucker, QRIS tool, FCM token) and the "MVVM + Jetpack Compose" subtitle blurred, because the migration moved state management from MVVM to MVI (Budi, 4 Dec 2026).
- Caption under the phone: "OCTO App Debug Tools", 22 px bold #1e1e1e, centered, top 968. Source line removed.
- Canva speaker note: "Firebase Remote Config decides whether the app opens the XML screen or the Jetpack Compose screen. We can switch back without a new release, and turn the new screen on for a small group of users first."

### How Artemis was really used on Transfer Own Account (Budi and team, 4 Dec 2026)
- Note (8 Dec 2026): partly superseded by "How the team got to Artemis over MCP" in START HERE (Artemis facts to keep straight). The order below (MCP calls from the start) is no longer valid; the model name and `artemis.jsonc` still hold.
- Profile: Pro only. The team used only the Artemis Pro profile for Transfer Own Account, never Flash (Budi, 4 Dec 2026: "my team told me they used the Pro profile, not the Flash one"; "my team said they were used ONLY Artemis Pro profile"; matches wayfinder/MAP.md, "--profile pro", confirmed 27 Nov 2026). The earlier note here said Flash because the `mobile_run_task` calls passed `model: "flash"`; that most likely named the Gemini Flash-Lite model (`gemini-3.5-flash-lite`), not the Flash profile. Slide 18 now says Pro.
- Antigravity drove Artemis over MCP.
- Profiles vs models (Budi and team, 4 Dec 2026): "Flash" and "Pro" are Artemis profiles (slide 5). "Flash" is also part of a Gemini model name. The team ran Artemis in the Pro profile on Gemini 3.5 Flash-Lite (`gemini-3.5-flash-lite`), later switched to `openai/gpt-4o` with a second API key. Antigravity is the coding agent with its own model and quota: when the quota of the model set up in Artemis ran out, Antigravity finished the flow with the model selected in Antigravity (the team says the newest one available then, "hydrogen"), using Artemis only as MCP tools. Team (Bahasa): "Iya usage kuotanya pakai selected model di antigravity, terakhir gw pakai pas bikin slide itu baru ada hydrogen. Artemis as MCP, krn kuota dari model yg udah disetup udah gak cukup lagi." Do not put the "hydrogen" name on slides.
- Model fallback was manual, not an automatic 3-step failover inside one run:
  1. Artemis ran on Gemini (`gemini-3.5-flash-lite`) and hit `429 RESOURCE_EXHAUSTED`.
  2. The team edited `artemis.jsonc` to make `openai/gpt-4o` the default provider (Gemini as fallback), using another API key.
  3. When the autonomous `mobile_run_task` run still stalled and was stopped, Antigravity took over: it read the screen through Artemis MCP (`mobile_get_device_state`) and tapped and typed through `adb`, and finished the Form → Summary → Receipt run.
- The final 3-screen end-to-end capture was driven by Antigravity (Artemis MCP for screen state + adb), not by an autonomous Artemis run. Check slides 20, 22 and 23 against this.
- Team quote (Bahasa): "ini gw ketemu karena pernah stuck pak, API key yg gw pakai itu kena 429. jadi buat fallbacknya gw setup api key lain dan fallback terakhir gunain MCP artemis buat dipakai sama antigravity pak" (they got stuck when their API key hit 429, set up another API key as the fallback, and as the last fallback used Artemis MCP with Antigravity).
- Device: an Android emulator, not a real phone. The work laptops run an EDR (SentinelOne) that blocks USB, so real devices cannot be used (team, 4 Dec 2026). Fixed on 4 Dec 2026 (Budi agreed): slide 13 now says "Checked by Artemis on an Android emulator."; slide 7 step 4 is "4. Artemis on an emulator" / "It opens the XML and Jetpack Compose screens on an emulator and compares them." Still to check: slides 19 to 24 (slide 20 draft names a Pixel 10 Pro XL; slide 24 says "Let Artemis check the real device"; SPEAKER-NOTES says "HP fisik" in several places).
- Fallback: switching models is an Artemis setting (Gemini or a custom model); the fallback itself is in the team's Antigravity workflow. On error 429 / quota exceeded, they moved to a second API key, and as the last step Antigravity takes over with its own quota through Artemis MCP. Team (Bahasa): "itu bukan fitur bawaan dari artemis, tp artemis udah sediakan settingan untuk changes model pakai gemini atau custom model. cuma di workflow antigravitynya gw set fallback kalo udah kena error 429, kuota exceed, barulah nanti di take over sama antigravity biar pakai kuotanya antigravity dengan menggunakan MCP artemis." Kept on slide 18 as "What we added".
- Report: made on demand during test verification. It takes screenshots, puts them in a table, and compares the XML and Jetpack Compose versions; output is Markdown and HTML artifacts so reviewers can see the comparison. Team (Bahasa): "untuk reportnya gw set markdown dan HTML artifacts, biar reviewernya bisa lihat juga hasil comparationnya pak. yg buat reportnya on-demand sekalian testing verification, take screenshot, put ke table, lalu bandingin versi XML dan Compose". It is a side-by-side table, not a pixel diff or heatmap: check slide 19's heatmap claims.

### Slide 18: "How we used Artemis" (approved 4 Dec 2026)
- Title changed from "How we run Artemis" (students may not read "run" as one test session).
- Left heading "Our setup" (40 px bold), bullets 32 px, width 560, tops 315 / 474.8 / 634.6 (40 px gaps):
  - Antigravity, our AI coding assistant, controls Artemis over MCP.
  - We used the Pro profile: four roles, about 15 to 40 seconds per step. (Corrected 4 Dec 2026 after approval: the team used the Pro profile. Earlier text said Flash. 15 to 40 s is the Artemis README figure, as on slide 5.)
  - Artemis tested the app on an Android emulator.
- Right heading "What we added" (x 760), bullets 32 px, width 990, tops 315 / 440.8 / 566.6 / 692.4, end 771 (above the notch):
  - Test tags on every button and input, so Artemis can find them. ("them" because buttons and inputs are plural.)
  - The Debug Tools switch, so Artemis can open the XML or the Jetpack Compose screen.
  - A report for reviewers: XML and Jetpack Compose screenshots side by side, in Markdown and HTML.
  - When our AI model ran out of quota, we switched API keys, then let Antigravity finish the test.
- Canva speaker note: "Antigravity controlled Artemis over MCP, in the Pro profile, on an Android emulator: the security software on our laptops blocks phones over USB. In the Pro profile, a Planner, an Operator, a read-only Checker and a Safety Net work together, so each step takes about 15 to 40 seconds. The AI model under it was Gemini Flash-Lite. The test tags, the Debug Tools switch, the screenshot report and the backup plan are what we added. The backup was a workaround: when our model ran out of quota, we switched API keys, then let Antigravity finish the test with its own quota."

### Slide 19: "Same screen: XML vs Jetpack Compose" (approved 4 Dec 2026)
- Title was "Same screen, old vs new". Heading was "The A/B parity check" (jargon), now "How we compared them" (40 px bold).
- Steps (30 px, width 870, left 890, tops 305 / 410 / 554 / 659, 30 px gaps, end 773, above the notch), agreed 4 Dec 2026:
  1. With Debug Tools set to XML, Artemis opens the screen and takes a screenshot.
  2. With Debug Tools set to Jetpack Compose, Artemis opens the same screen and takes a screenshot.
  3. Antigravity measures 10+ components. Each is at most 3 dp away from its XML position.
  4. Another app engineer reviews the report. The engineer who migrated the screen fixes the differences and runs the test again.
- Step 3 final (4 Dec 2026): "Antigravity measures 10+ components. Each is at most 3 dp away from its XML position." Budi rejected "None moved/is more than" and "around 2 dp" (not true: most moved 0 dp, the largest 2.7 dp). 14 rounded to 10+, 2.7 dp rounded up to 3 dp as a maximum.
- Step 3 and 4 rewording (4 Dec 2026): Budi found "sit" and "biggest gap" unclear. The report table records each component's vertical position (Delta Y) in XML and Jetpack Compose; the largest move is the Schedule header, 8 px = 2.7 dp. Step 3 now says "None moved more than 2.7 dp from its XML position", and step 4 says "fixes the differences" instead of "gaps".
- Why (4 Dec 2026): Budi asked whether Artemis can set the switch, what "It" was, who "Our script" was, what "All 14 match XML within 2.7 dp" meant, and who fixes the gaps. "Parts" became "components". The 14 components come from the report's uiautomator bounds table; the biggest gap is 8 px = 2.7 dp (Schedule header), less than half a millimetre on the phone.
- Team (Bahasa) on the switch: "Betul pak, cuma kasih clue aja di debug tools namanya apa gitu. Itu buat switcher XML sama compose, Sebagai ganti remote config." Artemis can set the Debug Tools XML/Compose switch when the prompt names the switch; it replaces changing Firebase Remote Config during testing. Slides 17 and 18 stay correct.
- Team (Bahasa) on review: "Kalau ini lebih cocok ke pair gw sih yg internal app engineer jg pak. Kalau solar kurang begitu terlibat di code reviews apps sejauh yg gw lihat ya." The report is reviewed by the engineer's pair, another internal app engineer; solution architects are rarely in app code reviews. This replaces the earlier "senior engineer or solution architect".
- Why: Budi found "switch off / on" unclear (which screen opens?), so the steps name the screen. "We" was unclear; Budi: the report is usually reviewed by a senior engineer or solution architect.
- Removed: "view hierarchy", "XML build" (one app with a switch, not two builds), the diff image step, the masking step (no evidence from the team), and the source line "Source: our own Artemis runs and comparison step" (no link; same as slide 17).
- Images: the overlay `diff_visual_heatmap.png` ("First run diff") was removed. It lays both screens on top of each other (doubled text), came with Deni's handoff (commit fa548ad), and the team never mentioned it. Budi: it "looks weird". The side-by-side `side_by_side_own_account_final.png` was split into `assets/own_account_xml_final.png` (Canva MAHcv0tfDTA) and `assets/own_account_compose_final.png` (Canva MAHcv0ERLcU), first without the label bar, then (Budi, 4 Dec 2026: "it still needed for the evidence") with the bar put back.
- Evidence check (4 Dec 2026, earlier crops, superseded by the report pair): Budi wants the label bar kept as evidence, so the two images are exact crops of `side_by_side_own_account_final.png` with the bar: XML = x 0 to 1343, y 0 to 3092 ("LEGACY XML / Baseline Production"); Jetpack Compose = x 1347 to 2688, y 0 to 3092 ("COMPOSE (FIXED) / Pixel-Aligned Parity"). Only the 4 px gray divider (x 1343 to 1346) was removed; no pixel inside either image changed. Images (Canva MAHcwNKe4Ow and MAHcwNqVbDI). SHA-256 prefixes: original 66030330a668f6ac, XML 72634d47a722a567, Jetpack Compose 0432922ed5469592. The original side-by-side came with Deni's handoff (commit fa548ad), not straight from the team's HTML report.
- Layout (bigger screenshots, 4 Dec 2026): screenshots on the left, steps on the right. Labels "XML" and "Jetpack Compose" (22 px bold, dark, centered) at top 240; images 297 x 684 at top 276, left 170 and 517.1 (50 px gap), end 960 (left of the notch, so they can go below 775). Heading "How we compared them" at 890/240. Steps 32 px, width 870, left 890, tops 305 / 419.8 / 534.6 / 649.4 (36 px gaps), end 769 (above the notch).
- Screenshots (4 Dec 2026, after the team's answers): replaced with the report's own final pair, `assets/report_xml_final.png` (Canva MAHcwFPORfE) and `assets/report_compose_final.png` (Canva MAHcwOG_y9c), split from `assets/report_form_side_by_side.png` at the divider (x 599 to 601), label bars kept ("LEGACY XML / Baseline Production", "COMPOSE (FIXED) / Pixel-Aligned Promo & Spacing"). On the slide: 296.9 x 684 at 170/276 and 296.4 x 684 at 516.9/276. The earlier `own_account_*_final.png` crops came from a pre-promo-fix Compose capture (12:51) and are no longer used.
- Diff boxes (Budi's idea): red (#CC0000, OCTO `border/negative/default` from DESIGN.md, 4 px, no fill; Budi asked for red to match DESIGN.md) boxes on both screenshots over the two dropdown chevrons and the Transfer Amount field. Promo and Continue boxes removed: the promo cards were fixed, and the Continue button follows the new PrimaryButtonAV on purpose. Legend: a 20 px red outlined square at 890/937.7 as the color key, then black 18 px text on one line at 920/936, width 410: "Components that still look different." (Budi chose "Components" over "Parts"; 18 px keeps it on one line.) Its bottom lines up with the screenshots (about 958), about 38 px left of the notch (Budi: near the notch, not too close, one line). (Budi asked for a color key instead of the words "Blue boxes", plain black text, smaller, humanized.) At slide size the differences are hard to see; Budi chose the boxes because option 1 (no boxes) would not show the audience any difference.
- Canva speaker note: "These are the final screenshots from our visual diff report. We tell Artemis the name of the XML and Jetpack Compose switch in Debug Tools, so it can set the switch, open each screen and take a screenshot. Antigravity then measures where 14 components are on both screens, top to bottom. Most did not move at all. The largest move is the Set schedule row: 2.7 dp, less than half a millimetre on the phone. So each component is at most 3 dp away from its XML position. This measures position only, not size or color. The report shows the screenshots and the measurements in Markdown and HTML. Another app engineer reviews it, and the engineer who migrated the screen fixes the differences. The red boxes are ours: the dropdown icons and the shadow on the amount field still look a little different. The Continue button looks different on purpose, because it uses a new OCTO Ink component. If someone asks how Artemis finds the differences: Artemis captures each screen and its layout, Antigravity compares the position of each component and the pixels, and an app engineer reviews the report."
- Still open for the team: which gaps were fixed after the first comparison (the final images still differ in the Continue button color and promo card size), and whether a screenshot of the real HTML report exists.

### Team answers for slide 19 and the real report (4 Dec 2026)
- Team (Bahasa): 1) the overlay can be removed; 2) masking can be dropped; 3) "component promo cards & toolbar yg diubah, untuk button continue itu ngikutin component PrimaryButtonAV yg baru" (the promo cards and toolbar were changed; the Continue button follows the new PrimaryButtonAV component, so its look differs on purpose); 4) the report is `visual-diff-report-own-account.html` in the repo root (untracked in git, 2.4 MB, images embedded).
- What the report shows: tooling "Artemis MCP + ADB + UIAutomator + PIL/NumPy Diff"; emulator Pixel_10_Pro_XL (1344x2992 @ 480dpi); an XML vs Compose slider; a side-by-side; a bounds table from `uiautomator dump` with 14 form parts, all within 2.7 dp ("14 / 14 Sections Matched"); a pixel diff (`diff_visual_heatmap.png`, same file as in assets) made by an ad-hoc Python script (PIL + NumPy) before the promo fix, magenta = mean RGB difference > 20, no masking (the clock shows up); summary and receipt comparisons with heatmaps; an E2E tab (Form, Summary, Receipt, "100% Pass").
- Correction: Artemis does compare more than screenshots in this workflow. Artemis MCP + ADB capture the screen and the layout (`uiautomator dump`); the team's script compares element bounds and pixels. The slide 19 speaker note line "it does not compare pixels" is wrong and must change.
- Correction: the Compose screenshot in `side_by_side_own_account_final.png` (clock 12:51) is an earlier capture, before the promo fix: its promo cards are taller (rows 1918 to 2110 vs 1883 to 2049 in XML). The report's final Compose screenshot (clock 12:03) has promo cards the same size as XML (rows 1896 to 2057). Extracted from the report: `assets/report_form_legacy_xml.png` (matches our XML), `assets/report_form_compose_final.png`, `assets/report_form_side_by_side.png` (labels "LEGACY XML / Baseline Production" and "COMPOSE (FIXED) / Pixel-Aligned Promo & Spacing").
- Differences still visible in the report's final pair: dropdown chevrons, the Transfer Amount shadow, the Continue button (on purpose, PrimaryButtonAV), and different promo data (AUTO, RAV8 vs RAV8, PROMOTEST1, FLD).
- Privacy: the report header says "CIMB Niaga" and the E2E tab shows a full account number, a recipient name, a transaction ID and a reference number. Do not show those parts on slides.

### Slide 20: "The full journey: form + summary + receipt" (approved 5 Dec 2026)
- Title was "The full flow: form, summary, receipt" (no "flow"). Heading "End-to-end Transfer Own Account" (Budi's choice, 4 Dec 2026; 34 px so it fits on one line; "E2E" and "Feature" were left out because students may not know "E2E" and "Feature" adds nothing; earlier tries: "End-to-end transaction check", "What each screen must show", "One transfer, three screens").
- Bullets (26 px, width 615, left 1135, tops 305 / 389.9 / 474.8 / 559.7 / 644.6, end 774, above the notch; heading at 1135/240, width 660):
  - Form: enter IDR 50,000 and tap Continue.
  - Summary: check the amount and the destination account.
  - Receipt: shows a success message and the transaction details.
  - The report shows that all 3 screens passed.
  - Artemis ran the transfer in the Pro profile. When its model ran out of quota, Antigravity finished it, using Artemis over MCP. (Budi: matches the team's statement.)
- Bullet wording (Budi, 5 Dec 2026): dropped "both accounts" (the form is the first screen; the user enters IDR 50,000); "recipient" became "destination account" (the bank calls it DoF, Destination of Fund; plain English for students); receipt = success message and transaction details; "marks" became "shows". Later on 5 Dec: Form and Summary bullets are written as steps ("enter … tap", "check …") because Budi wanted "tap"; Receipt uses "shows" (the screen does the work, the user only looks). Title: Budi chose "+" instead of commas, only on this slide, so the audience sees three screens as one journey; sentence case to match other titles; 60px so it fits one line.
- Images: the three end-to-end screenshots from `visual-diff-report-own-account.html` (clock 1:40 to 1:42), saved as `assets/report_e2e_form.png`, `report_e2e_summary.png`, `report_e2e_receipt.png` (Canva MAHcyC2xe8Q, MAHcyLlIvx4, MAHcyDziKHI). Each 296.4 x 660 (slide 19 size) at top 276, left 170 / 490.4 / 810.8, ending at 936, 3 px #1e1e1e border (Budi asked for bigger, 4 Dec 2026); bold 22 px labels Form / Summary / Receipt at top 240 (the Receipt label font fixed to JetBrains Mono in the Canva app). Test account, no blur (Budi). The small "by CIMB Niaga" under the OCTO logo on the receipt stays: Budi, 4 Dec 2026: "that is fine, this is the actual screen".
- Removed: Deni's `artemis_e2e_verified_journey.png` (banner said "Autonomous" and "Verified on Pixel 10 Pro XL (UAT Build)"), the caption "Artemis run on a Pixel 10 Pro XL", the source line, the made-up `e2e_verification_report_own_account.md` name, "Profile: Pro, so a read-only Checker verifies the run", SoF/DoF/SummarySofCard code names.
- Canva speaker note: "We ran the whole transfer on a Pixel 10 Pro XL emulator, with a test account on staging. On the form, the user enters IDR 50,000 and taps Continue. On the summary, the user checks the amount and the destination account. The receipt shows a success message and the transaction details. The report shows that all 3 screens passed. Artemis ran it in the Pro profile on Gemini 3.5 Flash-Lite. When that model ran out of quota, Antigravity finished the journey with its own model: it read each screen through Artemis over MCP and tapped through ADB."

### To fix on later slides (after slide 8 is approved)
- Slide 22: done 5 Dec 2026 (card 2 rewritten; no "parts").
- Slide 23: done 5 Dec 2026 ("four steps", 70+, no "flow", emulator not device).
- Slide 10: done (approved 2 Dec 2026).
- Slide 11: done (approved 2 Dec 2026).
- Later (Budi asked, 2 Dec 2026): teach Budi about Jetpack Glance (the Compose-based library for home screen widgets; docs: https://developer.android.com/develop/ui/compose/glance). The widget on slide 12 was built on Glance 1.1.1.
- Slide 12: done. Slides 13, 15: "OctoInk" -> "OCTO Ink". Slide 13 also names "AmountInputField", which is not in the storybook; check it.
- Slide 16: done (approved 4 Dec 2026).
- Slide 24: match slide 26 wording ("let a human judge the result").
- SPEAKER-NOTES.md line 56: still says 31/59 and names the bank.


### Slide 22: "What we learned from Artemis" (approved 5 Dec 2026)
- Message: Artemis works best as part of a team (Artemis tests, Antigravity helps, the engineer decides).
- Layout (Budi asked to connect the cards, 5 Dec 2026): one round of work as a cycle. Cards follow the story order of slides 19 and 20 (Budi, 5 Dec 2026: read as the audience, the run-check-fix order started with slide 20 and jumped back to 19, and "1. Quota runs out" read like a work step): check, fix, then the full-journey quota; numbered titles; solid black arrows between cards, same shape and size as slide 14 (24x16, fill #1e1e1e) (Budi removed the return arrow under the cards on 5 Dec 2026: not needed and it looked bad; card 3 and the speaker note already say the test runs again). Cards end at 775 (notch).
  1. Artemis checks, Antigravity measures: "Artemis compared the XML and Jetpack Compose screens by looking at them. Antigravity measured the exact position of each component and wrote the report."
  2. Artemis finds, the engineer fixes: "Artemis found the promo cards and toolbar looked different from XML. The engineer fixed them and ran the test again. The Continue button looks different because it is using a different OCTO Ink component, as planned."
  3. Quota runs out, Antigravity finishes: "The Gemini 3.5 Flash-Lite quota ran out (error 429). The team switched to another API key, but the new key hit the same limit. Antigravity then finished the test, using Artemis over MCP."
- Removed: the masking card (team: no masking, no evidence) and "the first diff marked almost the whole screen" (no evidence).
- Wording history (Budi, 5 Dec 2026): "UIAutomator" dropped from the slide (unknown to most of the audience; it is Android's UI test tool, kept in the speaker note); "at first" was unclear, so card 2's title names what differed; "differs on purpose" was vague, so card 2 says why (new OCTO Ink component, as planned).
- Rule (Budi, 5 Dec 2026): do not show the real component name PrimaryButtonAV on slides; say "a different OCTO Ink component" (changed from "new" on 6 Dec 2026: the component already existed in OCTO Ink).
- Budi confirmed card 3 is what his team really went through.
- Card 1 history: "No built-in comparison" was wrong. Budi: Artemis can compare the screens and run the journey (slides 19 and 20). Confirmed fact: Artemis compares by looking at the screenshots; the exact positions came only from Antigravity (UIAutomator over ADB).
- Do not name the second model (OpenAI GPT-4o) on slides: it is a Google event and Budi is a GDE.
- Title and card 1 (Budi, 5 Dec 2026): "Where Artemis needed help" was ambiguous (it can read as "where Artemis helps"), and the "What we learned" kicker never showed in Canva, so the title is now "What we learned from Artemis". Card 2 is a finding (Artemis found the differences), not a limit. Card 1 title is Budi's "Artemis checks, Antigravity measures" ("Artemis does not measure" was rejected: Artemis is a testing tool and reads the screen layout).
- Card 3 now says "switched to another API key" to match slide 18 (Budi, 5 Dec 2026: switching API key and switching model mean the same thing here).

### Slide 23: "Results" (approved for now 5 Dec 2026; point 1 on hold)
- Layout like slide 19: left, the report's receipt pair (assets/report_receipt_xml.png and report_receipt_compose.png, split from the "Receipt Side by Side" image in visual-diff-report-own-account.html, red/green label bars kept), 307.4x684 at 170/276 and 527.4/276, full frame. The two PNGs had white padding from the report (9 rows between the label bar and the screen, 42 rows at the bottom); those padding rows were cut out of the files on 5 Dec 2026 (Budi saw a white line), the screen pixels are unchanged. Bold labels "XML" and "Jetpack Compose" at top 240. Right: heading "What we got from the migration" (34px bold, 890/240) and 5 bullets at 30px, width 870, tops 305/374/482/629/737 (33px gaps so bullets do not crowd each other; bullet 3 is 3 lines; last bullet ends at 812). Budi allowed a smaller size for more space between bullets (5 Dec 2026). Budi asked to use the space down to the notch (5 Dec 2026): the notch's top edge is at page y about 843 (card top 75.75 + path 767.5), so text on the right can end around 810 with a small margin..
- Bullets (Budi agreed 5 Dec 2026; only facts from approved slides 14, 19 and 20):
  - All 70+ unit tests pass.
  - The four steps were built in the development environment, with no merge conflicts.
  - On the receipt, the success message, transaction details and buttons match the XML screen.
  - The full journey (form, summary, receipt) works end to end on an emulator.
  - Old screens still work, behind Firebase Remote Config.
- Removed: the source line (no link, same as slide 19), the old receipt image (not from the report), and the unverified numbers.
- Wording (Budi, 5 Dec 2026): heading "What changed for the team" became "What the migration delivered" (the bullets are results, not team changes), then Budi chose "What we got from the migration" (more casual); "landed" became "were merged ... without conflicts" (new info, from the team's original slide), then "built in the development environment, with no merge conflicts" to use slide 14's term (code merges into a branch, so "merged into the development environment" would sound off); the 3 dp bullet was about the form, so bullet 3 now describes the receipt shown on the slide (report: success banner, ticket card and buttons "Identical"); "passed" became "works end to end" (Budi's wording) so students understand it. "Ticket card" (from the report's "Ticket Perforation Card" row) was never used on a slide, so bullet 3 uses slide 20's words: success message and transaction details. No red boxes on the receipt: the report lists nothing that differs.
- Open, on hold (Budi is asking his team; skip for now): sources for 70% shorter turnaround, zero production incidents, 100% token compliance, 100% coverage, 99.4%+ visual match. Add a number back only with a source. "Zero production incidents" also conflicts with slide 14 (built in a development environment).

- Screenshot edges check (Budi, 5 Dec 2026): no white gaps at the top of any app screenshot (slides 13, 17, 19, 20, 23). The raw 1344x2992 captures end in a light gesture-bar strip (72 rows, about 16px on the slide; a first check counted only 30 and the fix was too small). It only shows against a dark background: slide 20's receipt. Only slide 20's receipt image is enlarged inside its frame (304.5x678 at -4.05/0, 18px hidden at the bottom) so the strip is hidden. Form and summary stay full frame (296.4x660): Budi did not want their Continue/Confirm buttons pushed to the bottom edge (5 Dec 2026). Slides 13, 17 and 19 have white screen backgrounds there, so nothing changed.

- Locking rule (Budi, 5 Dec 2026): only the first and last slides are locked entirely. Other slides do not need their cards or logos locked (this replaces the earlier lock-every-card rule).
- Locking update (Budi, 11 Dec 2026): on slide 1 (title) and slide 20 (thank you) he now leaves some parts unlocked on purpose. Do not report this as a problem and do not lock them.

### Open for the next cities (after 5 Dec 2026)
- Slide 21: live demo, skipped for now.
- Slides 24 and 25: hidden; slide 24 overlaps slide 22; a closing quote may go on slide 25.
- Slide 23 point 1: numbers on hold until the team gives a source (70% turnaround, zero production incidents, 100% token compliance, 100% coverage, 99.4%+ visual match).
- Speaker notes for slides 1 to 12 and 14 are new and only lightly reviewed.

### Team answers for slide 23 point 1 (Budi, 6 Dec 2026, from the team in Bahasa)
- 70%: testing and comparing the screens is faster than doing it by hand, because reviewers only check the report artifacts. (So it is about check/review time, not "turnaround per screen migration".) Still unknown: measured or estimated, and against what baseline.
- 100% token compliance / coverage: (a) the Compose screen uses existing OCTO Ink components instead of new ones; (b) unit tests confirm the Compose behaviour matches the XML and cover every case from the XML screen. (So "coverage" means case parity with XML, not code coverage.) Open conflict: slide 22 card 2 says the Continue button "is using a different OCTO Ink component"; check whether that component already existed in OCTO Ink.
- 99.4%: the accuracy of the XML vs Compose UI diff comparison. Not found in visual-diff-report-own-account.html (the report shows "Matched (dTop <= 2.7dp)", "100% Match" rows and "100% Pass" for E2E). Need the source run or output before it goes on a slide.
- Zero production incidents: no answer; stays off the slides (conflicts with slide 14, built in a development environment).
- Next: Budi will brainstorm vague and duplicated slides in a new session, in Bahasa (6 Dec 2026).

### Slide 23 update (6 Dec 2026, Budi agreed)
- 6 bullets at 26px, tops 305/393.7/482.4/571.1/659.8/748.5 (about 25px gaps, last ends at 812). The sixth bullet is a new text box (LBxmGpn1WTVYr8Pn), font set to JetBrains Mono in the Canva app.
  - Screen checks took about 70% less time: reviewers read the report instead of comparing by hand.
  - Built only with existing OCTO Ink components, no new ones.
  - All 70+ unit tests pass and cover every case from the XML screen.
  - The four steps were built in the development environment, with no merge conflicts.
  - On the receipt, the success message, transaction details and buttons match the XML screen.
  - The full journey (form, summary, receipt) works end to end on an emulator.
- Removed "Old screens still work, behind Firebase Remote Config" (it repeats slides 14 and 17).
- Team answers used: 70% = faster screen checks (reviewers read the report); components = only existing OCTO Ink components (the Continue button's component already existed, so slide 22 card 2 now says "a different OCTO Ink component"); coverage = unit tests cover every XML case.
- 99.4% left out: it comes from the team's experience, not a measurement or the report. Still unknown whether 70% was measured or estimated.
- Budi cannot read speaker notes while presenting; he presents from experience and what is on the screen. For the next session: make each slide carry its own message on screen, and treat notes as backup only.

---

## 🗄️ Archive: START HERE logs before 11 Dec 2026
Slide numbers below are the old ones. Kept for history only.

### Next session: what to do
- **Active wayfinder map (7 Dec 2026): `wayfinder/deck-v2/MAP.md`, "Deck for the next cities (Surabaya first)".** Read it after this section. Next city: Surabaya, 12 Dec 2026 (then Bandung and Bali). Closed: "Talk focus: one story or two", "Time budget for 30 to 35 minutes" (7 Dec 2026: 30 minutes, Q&A outside, 20 content minutes, 5-minute demo slot with transitions, 4-minute buffer; demo app or report decided by the night of 10 Dec). Time budget amended 7 and 8 Dec 2026: minutes, not slide counts, are the limit; 20 content minutes; buffer 4 minutes. No MVI slide and no MVI on slide 13 (team confirmed 8 Dec 2026: the story is the UI migration and the unit tests of the journey); MVI only on the skills slide, as a reference. Closed 8 Dec 2026: "Artemis introduction: slides 3 to 6" (Artemis section = slides 3, 6, 5; slide 4 deleted). Closed 9 Dec 2026: "Where OCTO Ink and the Compose Designer sit in the Artemis story" (OCTO part 2, 8, 10, 9, 16, 13, 14; slide 16 is the OCTO Compose Designer). Closed 9 Dec 2026: "Draft of the new slide order". The agreed order (twenty slides) is in `OUTLINE.md`; every ticket on this map is closed. Next step, outside the map: the Canva edits, following `OUTLINE.md`, one slide at a time. Speaker notes are rewritten after the Canva edits.
- Language for discussion: **Bahasa Indonesia**. Slide text and speaker notes stay in **English**.
- Task: go through the deck and fix every slide that is still **vague or duplicated**.
- Style: a **professional presentation**. Budi cannot read speaker notes while presenting; he speaks from experience and from what is on screen. So:
  - Each title states the point (assertion), not a topic label.
  - One idea per slide.
  - Evidence the audience can see (screenshots, numbers, arrows), not paragraphs.
  - Speaker notes are a backup only (Q&A details).
- Start with grill-me (Budi types it). Then review one slide at a time and stay on that slide until Budi approves it.

### Deck status (6 Dec 2026)
- Canva design: "Google DevFest 2026", id `DAHcIYcDxn0`, 25 slides, 1920x1080. Canva is the source of truth.
- First city talk: done on 5 Dec 2026.
- Approved: slides 1 to 22 and 25.
- Deleted by Budi (6 Dec 2026): the live demo slide (old slide 21). Every slide after it moved up by one: old 22 to 26 are now 21 to 25. Sections further down in this file still use the old numbers.
- Slide 20 to 21 (agreed 7 Dec 2026, in the slide 20 speaker note): explain slide 20, then a live demo (no slide, no backup video, a 5-minute slot including the return to slide 20), then back to slide 20, then the bridge line "All three screens passed, but Artemis did not do it alone." The demo no longer shows visual-diff-report-own-account.html; Budi will build a simple demo app for Artemis and Antigravity (content still open). The demo shows Antigravity driving Artemis, not Artemis alone, so it matches the last bullet of slide 20 and the message of slide 21 (Budi, 7 Dec 2026).
- Time: the first city ran about 30 to 35 minutes; slots in the next cities are about the same (30 minutes). With the demo, slides must be cut by about 8 to 10 minutes.
- Slide order agreed 9 Dec 2026 (see `OUTLINE.md` and the closed ticket "Draft of the new slide order"): slide 23 deleted; slide 24 unhidden as "what we would do differently" (test tags, `btn_continue`).
- Locked by Budi: slides 1 and 25 only. Do not lock other slides. Exception (Budi, 10 Dec 2026): screenshots that sit inside a device mockup (for example the laptop on Canva 3) stay fully locked so they are not moved by accident. Do not unlock an element on another slide without saying so first; lock it fully again once Budi approves the edit. The Canva MCP cannot edit locked elements, so unlocking goes through the Canva app (Position, Layers, then Unlock on the element toolbar; the lock toggle steps through "position only" before the full lock).
- Canva edits following `OUTLINE.md` (started 10 Dec 2026), one slide at a time:
  - New slide 1 (Canva 1): approved and committed 10 Dec 2026. Title illustration redrawn after an Impeccable audit: moon removed; check is a badge on the phone corner; no empty gap on the phone screen; "XML" label about 30 px; `</>` drawn as SVG paths; outlines 4 units (about 3.8 px). Colors from `DESIGN.md`: outline and text `#333333`, tiles `bg/accent/blue/subtle`, `bg/accent/teal/subtle`, `bg/accent/purple/subtle`, `bg/brand/subtle`, button `bg/brand/bolder`, badge `bg/positive/default` with a `#333333` check, arrow `fg/brand/default` (`fg/brand/subtle` failed 3:1). Files: `assets/title_illustration.svg` (viewBox cropped to the drawing, 560x610) and `.png` (1512x1647). On the slide the picture is 756x824 at left 1060, top 52 (about 40% bigger than before; approved 10 Dec 2026): badge about 63 px from the top edge, XML card about 58 px below the globe, phone bottom about 30 px above the GDG logo. Text and speaker note unchanged.
  - New slide 2 (Canva 3): approved 10 Dec 2026. Bullets: "An open-source tool from the google GitHub organization, under the Apache 2.0 license." / "You describe a task in plain language, and it runs on an Android phone or emulator." / "It works with Gemini and other models." / "Checking every screen by hand is slow, and recorded scripts break when layouts change." / "Artemis looks at the screen and decides each step." / "The Artemis team reports 99%+ on AndroidWorld." ("a Google Research benchmark" dropped, Budi 10 Dec 2026; the README calls it Google Research's benchmark). The GDG logo stays where the template puts it. Screenshot: the README annotated image (same as `artemis_console_crop.png`) had labels too small to read, so the laptop now shows README `docs/assets/ui_raw.png` (left 1007 px) with three labels we drew: 1 "You type the task here" (prompt box), 2 "Artemis plans the next step" (the agent's reason line), 3 "Then it swipes and taps" (Swiping/Tapping cards with coordinates). Labels: `bg/brand/bolder` #780000 pills, white JetBrains Mono, #780000 outlines. Files: `assets/artemis/artemis_console_labeled.svg` (source) and `.png`. Screenshot locked again by Budi. Speaker note still names the web console, CLI and SDK and "by the project's own count": rewrite it in the notes pass.
  - New slide 3 (Canva 6): approved 10 Dec 2026. Diagram text unchanged (already the plain-language version of the README diagram; Budi OK with it, including "&" in "Pre-touch pixel gate & Safety Net": "and" does not fit on one line, he says "dan" out loud). Colors moved to DESIGN.md tokens: top band #E0F2FF, engine container #F0F0F0, capability boxes #FBF4ED, device band #ECFBE0, connectors #A7A9AC, MCP pills and "Artemis core engine" #0065B3, outlines and diagram text #333333, subtexts #73767A. Chips, MCP pill text and subtexts at 22 px. The three capability lists stay at 20 px: at 22 px "Local OCR-XML (0 tokens, 85%+ of actions)" wraps and pushes "Sandboxed CV" out of its box (tested and rejected by Budi). Strokes already consistent (3 px containers, 2 px chips/pills). Title, caption and source line keep the template style.
  - New slide 4 (Canva 5): approved 10 Dec 2026. Flash bullet: "Flash: one model in a loop, about 3 to 5 seconds per step." ("no plan or final report" moves to the speaker note). Pro bullet: "Pro: four roles, about 15 to 40 seconds per step. We used Pro." Pro sits right under Flash (top 449, level with "Decide"). Bold (set in the Canva app): "Observe:", "Decide:", "Tap:", "Flash:", "Pro:" and "We used Pro.". Pro role sub-bullets at 28 px (Budi, 10 Dec 2026: sub-bullets stay smaller than the 34 px main bullets, but may grow so the column fills the card; 22.7 px is not a fixed size) so the right column ends about y 797, clear of the template notch.
  - New slide 5 (Canva 2): approved 10 Dec 2026. Bullet 3 is now "No downtime, no broken transactions, same look as the XML screen." (the stakes; slide 8 no longer says this, ticket 0004). New last bullet "That's why we needed Artemis." (the link the OUTLINE asks for; how Artemis checks goes in the speaker note). Bold, set in the Canva app: "No downtime, no broken transactions" and "That's why we needed Artemis" (full stop not bold). The empty line before the new bullet has no bullet marker.
  - New slide 6 (Canva 8): approved 10 Dec 2026; re-review 10 Dec 2026 under the fill rule: all six bullets 34 px (were 32), rows aligned across both columns with 30 px gaps (tops 305, 463.6, 578.2), left column ends about y 751 above the explainer box (y 815). Left bullet 2 is now "The bank needs every screen built on OCTO Ink." (the stakes moved to slide 5). Palette word "grey" replaced by "purple" in #782EB8 (`fg/accent/purple/default`; Budi: grey blended with the text and template in Depok). Explainer box: fill #F0F0F0 (`bg/secondary`), text #333333. Bold, set in the Canva app: "one source of truth" and "AI that has to follow it" (full stop not bold).
  - New slide 7 (Canva 10): approved 10 Dec 2026. Right bullet 1 is now "Skills are step-by-step guides that the AI follows. Every screen they build uses MVI." (the only MVI mention in the deck; no mapping bullet, per OUTLINE). Right bullets 2 to 4 moved down (tops 471, 605, 738; column ends about y 818). Bold, set in the Canva app: "MVI" and "OCTO Ink widgets" (full stop not bold).
  - New slide 8 (Canva 11): approved 10 Dec 2026. Step 5 is now "5. Map colors, typography and sizes to OCTO Ink" (was "Map OCTO Ink tokens: colors, typography, sizes"; Budi found "values to tokens" AI-sounding). The three words follow the OCTO Ink token groups (team via Budi, 10 Dec 2026): colors → `OctoColor` (`OctoColor.Maroon1`, `OctoColor.White5`), typography → `OctoTypography` (`OctoTypography.BodyRegular`), sizing and spacing → `OctoSize` (`OctoSize.Space16dp`, `OctoSize.Space25dp`, `OctoSize.Radius8dp`, `OctoSize.Size24dp`). A non-breaking space keeps "OCTO Ink" on one line. Step 8 is now "8. Toggle screen with Firebase Remote Config" (Budi's wording). Bold, set in the Canva app: "Artemis" in steps 3 and 10. Speaker note still says "map OCTO Ink tokens" and "switch with Remote Config": rewrite it in the notes pass.
  - New slide 9 (Canva 9): approved 10 Dec 2026. Bullet "It needs no ViewModel or anything else from the app." removed (OUTLINE, ticket 0004 point 5). The three bullets left are 36 px (were 34) with 44 px gaps (tops 308, 486.4, 664.8); the left column ends about y 845, the Monokai code block at y 790. Bold, set in the Canva app: "UI state", "test tag" and "btn_continue" (commas not bold; Budi checked). Title, sub-headings and code block unchanged. Speaker note still says "It needs no ViewModel": rewrite it in the notes pass.
  - New slide 10 (Canva 16): approved 10 Dec 2026. Rebuilt as "OCTO Compose Designer" (title, two lines, 44 px). Bullets at 30 px, 40 px gaps, ending about y 809 above the GDG logo (y 864): 1 "Upload a screenshot, an XML layout or a description, and it writes Jetpack Compose code with a preview." (bold "writes Jetpack Compose code", set in the Canva app); 2 "It reads the same OCTO Ink components that our AI skills use."; 3 "No app build needed: its native preview renders in the browser with Kotlin/Wasm." The storybook bullet with "140+" is gone (the screenshot's catalog still shows "41 Atoms · 106 Molecules (147)"; Budi OK with it). Screenshot: Budi updated `assets/contoh_compose_designer.png` (2894x1712) on 10 Dec 2026; `assets/contoh_compose_designer_masked.png` was regenerated from it with black boxes over the API value ("OpenAI-Compatible"), the username and the endpoint URL (no package or import lines in the new shot). Shown whole at 1036.8x613.3 inside the browser frame (frame 1040.8x691.3 at top 200.8; caption moved to top 150). Caption "Code and preview for the own account transfer screen". Source merged into one text box like Canva 5: "Source: " black bold, "rnd-omo-compose-designer.web.app" #EA4335 bold underlined, linked to https://rnd-omo-compose-designer.web.app (checked: the page is the designer, title "OCTO Compose Screen Designer"). Speaker note still describes the Storybook and "140+": rewrite it in the notes pass.
  - New slide 11 (Canva 13): approved 10 Dec 2026. Bullet "Checked by Artemis on an Android emulator." removed (OUTLINE). "Before:" is now "Before: 800+ lines of XML in :app, with layouts nested 5 levels deep." (still 3 lines); "After:" is now "After: Jetpack Compose in its own module, built with the OCTO Ink design system." The module name `:feature:transfer:own-account` stays spoken only (it would make the After bullet 5 lines). Four bullets at 30 px (were 28), 32 px gaps (tops 257, 397, 537, 713; ends y 821, GDG logo at y 864). Bold, set in the Canva app: "Before:" and "After:" (colons bold). Phone mockup and caption unchanged. Speaker note still mentions the emulator check: rewrite it in the notes pass.
  - New slide 12 (Canva 14): approved 10 Dec 2026. Title "How we split the migration into 4 PRs" (Budi's team confirmed PRs is right, 10 Dec 2026; replaces "4 steps" approved 5 Dec). Card titles in sentence case: "Keep the existing screen", "New module", "Toggle old and new screen", "Complete new journey". Card 2 lost "Screen state managed with MVI" (MVI only on slide 7); "All 70+ unit tests pass" moved up to top 520.4. Footer now "Each PR stays small enough to review." (one line, 30 px, clear of the template notch). Card text stays 26 px: at 28 px card 3 would run past the card bottom. Card colors, numbers, arrows and the small sub-labels unchanged (template). Speaker note still says "four steps", MVI and "development environment": rewrite it in the notes pass.
  - New slide 13 (Canva 17): approved 10 Dec 2026. Title "Two ways to toggle the screens" (Budi; "toggle" matches slide 8 step 8 and slide 12 card 3), two lines. Bullets: "Firebase Remote Config, in production: switch back to the XML screen without a new app release." with sub-bullet "Staged rollout: turn on the new screen for a small group of users first." (Budi: as a sub-bullet so it is not read as a third way), then "App Debug Tools, in debug builds only: Artemis taps this switch to open either screen." Main bullets 34 px, sub-bullet 28 px hollow circle; tops 244, 474.6 (14 px under its parent), 613.8 (34 px gap); ends y 830, GDG logo at y 864. Bold, set in the Canva app: "Firebase Remote Config" and "App Debug Tools" (commas not bold). Code block, Debug Tools screenshot and caption unchanged. Speaker note still calls it "the third check" and mentions QA: rewrite it in the notes pass.
  - New slide 14 (Canva 18): approved 10 Dec 2026. Left "Our setup" (width 820, 34 px): "Antigravity, our AI coding assistant, controls Artemis over MCP." ("controls" kept over the OUTLINE's "drives": plainer, matches the speaker note; Canva 4, the only other "drive", is being deleted, so this slide is where the audience meets Antigravity), sub-bullet (level 2, circle, 28 px, JetBrains Mono set in the app) "It reads our code, so its journey test looks for test tags first, then text, then coordinates." (the order belongs to Antigravity's own journey test, Python `uiautomator2`, so it sits under the Antigravity bullet, not under "What we added"), "We ran the Pro profile on an Android emulator." (merged; Canva 5 already gives the four roles and timing), "Artemis reads the screen through its **Accessibility Helper**, so we turned it on in Settings > Accessibility." Right "What we added" (left 1010, width 740, 34 px): "**Test tags** on every button and input, so Artemis can find them." / "The App Debug Tools toggle, so Artemis can open either screen." / "A report for reviewers: screenshots of both screens side by side, in Markdown and HTML." Quota bullet removed (OUTLINE). Bold only "Accessibility Helper" and "Test tags" (Budi: App Debug Tools is already bold on slide 13, two bolds keep it calm). Source line in one box at y 909, Canva 5 style, linked to https://github.com/google/artemis. Left column ends about y 836, right about y 743, clear of the notch (y 843) and logo. Speaker note still says "Debug Tools switch", Gemini Flash-Lite, USB and the 429 fallback: rewrite in the notes pass.
  - Slide 14 (Canva 18) follow-up, 10 Dec 2026: the menu path now reads "*Settings* → *Accessibility*": ">" replaced by the "→" character (not an arrow image: Canva cannot place an image inside a line of text, and the character keeps the layout), menu names in italic (done in the app), arrow and full stop upright (Budi: italic marks the names shown on the phone; the arrow only means "then open"). "Pro profile" stays normal weight (Budi agreed: Canva 5 already bolds "We used Pro"; two bolds on this slide, "Accessibility Helper" and "Test tags").
  - Slide 13 (Canva 17) follow-up, 10 Dec 2026: bullet 2 now "Artemis taps this toggle" (was "switch") to match slide 14. Speaker note ("the same switch in Debug Tools", "that switch") and the screenshot alt text ("…Compose switch turned on") still say switch: change in the notes pass.
  - New slide 15 (Canva 19): approved 10 Dec 2026. Steps 1 and 2 changed outside the OUTLINE's "keep" (Budi agreed): "1. With the App Debug Tools toggle off, Artemis opens the XML screen and takes a screenshot." / "2. With the toggle on, Artemis opens the Jetpack Compose screen and takes a screenshot." (toggle "Transfer Own Account Compose": on = Compose). Steps 3 and 4 unchanged (Budi's 4 Dec wording kept; he chose not to show 14 or 2.7 dp). All four steps 32 px (were 30), 26 px gaps, tops 305 / 450.8 / 596.6 / 701.4, ending about y 821 above the notch (y 843); 34 px would hit the notch. Legend now "Still looks different from XML." at 22 px on one line (was "Components that still look different." at 18 px; Budi wants one line, and the long text only fits one line before the notch at 18 px), text at top 897 left 926 ending about x 1335, red square 24 px at top 899 left 890. Speaker note still says "switch in Debug Tools": rewrite in the notes pass.
  - New slide 16 (Canva 20): approved 10 Dec 2026. Quota bullet removed (OUTLINE; the quota story stays on slide 18 / Canva 21 card 3). Four bullets unchanged in wording, now 34 px (were 26), column width 660 (was 615), 44 px gaps, tops 305 / 433.6 / 562.2 / 734.8, ending about y 819 above the notch. Labels "Form:", "Summary:", "Receipt:" bold with their colons (done in the app; matches Canva 5 and Canva 13 label style). Speaker note still tells the quota story (Gemini 3.5 Flash-Lite ran out, Antigravity finished): rewrite in the notes pass.
  - New slide 17 (Canva 22): approved 10 Dec 2026. Three bullets (OUTLINE): "Screen checks took **about 70% less time**, based on our experience: reviewers read the Artemis report instead of comparing by hand." / "Built **only with existing OCTO Ink components**, no new ones." / "On the receipt, the success message, transaction details and buttons **match the XML screen**." Removed: 70+ unit tests (already on slide 12 card 2), the four steps with no merge conflicts (slide 12 covers the 4 PRs), the full journey (slide 16). "based on our experience" replaces the OUTLINE's "by our team's estimate" (Budi, 10 Dec 2026): the 70% comes from the team's experience, not a measurement; "analysis" was rejected because it suggests counted data the audience could ask for. Bold: one result per bullet (Budi chose option B for bullet 2, with "only" in bold, because the point is "no new components"); commas and full stops not bold, checked through the API. Bullets 36 px, header "What we got from the migration" 40 px, tops 310 / 545 / 686.6, ending about y 821. Speaker note still lists unit tests, the four steps and the full journey: rewrite in the notes pass.
  - New slide 18 (Canva 21): approved 11 Dec 2026. All three cards rewritten; card text stays 34 px bold titles and 28 px bodies on all three cards (Budi chose same size over the fill rule, so cards 1 and 2 leave space at the bottom). Card 1 "1. Artemis compares the screens": "Artemis compared the XML and Jetpack Compose screens by looking at them. For exact positions, we also had Antigravity measure each component and write the report." (Budi: Artemis is the comparison tool; Antigravity must not read as the only way to measure; was "Artemis checks, Antigravity measures"). Card 2 "2. The engineer fixes the differences" (was "Artemis finds, the engineer fixes"; the old pair pattern no longer followed card 1; stresses human in the loop): "Artemis found the promo cards and toolbar looked different from XML. The engineer fixed them and ran the test again." The Continue button sentence was removed (it described a difference left on purpose, against the card title); it goes into the speaker note as the example of the engineer deciding what counts as a pass. Card 3 "3. Run Artemis from Antigravity" (Budi; "Web console stalls, MCP works" rejected as AI slop): "In the web console, Artemis sometimes could not find the Transfer Own Account menu and ran out of quota (error 429). A fallback model did not fix it. So we ran Artemis from Antigravity over MCP. Then, Artemis found and tapped the menu." ("it" replaced by "Artemis"; "Then" chosen over "At the time"; never name the fallback model). Bodies end about y 680 / 572 / 752, inside the cards (bottom 775). Slide 15 step 3 unchanged (Budi). Speaker note still has the old card titles, "it is using", the API-key story and UIAutomator over ADB: rewrite in the notes pass, keeping the Continue button point there.
  - New slide 19 (Canva 24): approved 11 Dec 2026, unhidden by Budi. Replaced "What we would do differently: add automationTestTag…" with the takeaway of the whole talk, chosen in a grill-me session: “Artemis compares the screens, and **the engineer still decides**.” Decisions: takeaway, not a lesson; message is that the human makes the final decision; general statement (no "we"), names Artemis; no label, curly quotes like a quote of the day; at most about 100 characters; "still" chosen over "makes the final call" (plain words for non-native listeners; "still" carries human in the loop). 72 px (was 56), 4 lines, JetBrains Mono kept; bold "the engineer still decides" set in the app, full stop and closing quote not bold, checked through the API. The test-tag lesson and btn_continue were dropped entirely, not moved to the notes (Budi may not read notes).
  - New slide 20 (Canva 25): no edit (OUTLINE "keep (locked)"; Budi's own reference slide, nothing changed today touches it).
  - Reorder and delete done 11 Dec 2026, approved by Budi: pages reordered through the API to the OUTLINE order, then old Canva 4, 7, 12, 15 and 23 (moved to pages 21-25 first, Budi unhid the hidden one) deleted in the Canva app. Canva now has 20 pages (page_count checked through the API) and Canva page N = new slide N, so the old Canva numbers in the OUTLINE "Canva" column and in the entries above are historical.
  - Speaker notes rewritten 11 Dec 2026 (Budi approved): SPEAKER-NOTES.md now holds short backup notes for the 20 slides (time from the OUTLINE plus 2 to 5 sentences; Budi presents from the slides), pushed to the Canva notes of all 20 pages and committed. Fixed: no "switch/Debug Tools" for the toggle, no "second/third check", slide 10 is the OCTO Compose Designer, slide 12 is 4 PRs, quota story only on slide 18 ("a fallback model"), slide 17 without unit tests and the four steps, Continue button point on slide 18, demo marker on slide 16, bridge line at the end of slide 17. Slide 13 screenshot alt text now says "toggle" (the API re-placed the image, a 0.4 px crop shift, kept). Timing: 25 min of slides + 5 min demo = 30:00, no buffer; Budi keeps the OUTLINE checkpoints and demo length as they are.
  - Slide 13 follow-up, 11 Dec 2026 (Budi): "switch back to the XML screen" now "go back to the XML screen" on the slide, in its Canva note and in SPEAKER-NOTES.md; still 4 lines, nothing moved. No "switch" is left on the slides.
  - SLIDES.md synced 11 Dec 2026: slides reordered to the final 20 (markers renumbered 1-20 = Canva pages), the five deleted slides removed, every speaker note comment replaced with the new notes (slide 19 gained one).
  - Cleanup, 11 Dec 2026 (no slide, speaker note or lock changed):
    - Canva uploads: Budi approved the list, and Claude moved 25 unused uploads of this deck to Trash in the Canva app (restorable for 30 days; Trash not emptied). They were: `s01_screens`, `s01_title`, `s03_console`, the four `verified_*_own_account` JPGs, `title_illustration`, the three `side_by_side_*`, `octo_widget_5x2`, `octo_widget_2x2`, `legacy_xml_own_account`, `diff_visual_heatmap`, `debug_tools_toggle_enabled`, `compose_designer_web`, `compose_designer_storybook`, `artemis-ui-showcase-en`, `blueprint_four_parts`, `artemis_e2e_verified_journey`, `artemis-banner`, `artemis_console_crop`, `artemis_architecture_diagram` (two copies). Kept: `octo-logo.png` and `compose_own_account_fixed.png` (on the slides). Checked afterwards with the Canva MCP uploads list. Images uploaded through the API do not appear in the app's Uploads, so there was nothing to delete for them.
    - Repo files: Claude gave Budi the list in chat and deleted nothing; Budi deletes them himself. Safe: `Claude outputs/`, the teach leftovers (rule 5) and the images in `assets/` that `SLIDES.md` does not use, except those under Check first and Keep below. Check first: `reference/mvi-architecture.md` (ticket 0006 keeps it for Q&A), `assets/sample_own_account.png` (keep until Bali if it is part of the demo), `artemis-standalone.png`, `token-usage-compose-designer.png`. Keep: `CONTEXT.md`, `wayfinder/`, the public Markdown files, the report HTML, the images `SLIDES.md` uses, and the SVG sources `assets/title_illustration.svg` and `assets/artemis/artemis_console_labeled.svg`.
    - Sensitive, not masked: `assets/contoh_compose_designer.png` (endpoint URL and username; untracked) and `assets/debug_tools_toggle_enabled.png` (security switches and a vendor name; tracked, also in upstream).
    - Waiting for Budi: (1) how to make the ZIP (a GitHub ZIP would include the committed `CONTEXT.md` and miss untracked files such as `OUTLINE.md`; recommended: build it by hand from the public list in rule 5); (2) remove the bank name now from `DESIGN.md` (line 3 and the package path near line 513) and the unused `.tag-cimb` style in `SLIDES.md` (recommended: yes). The report HTML header also has the name; it stays untouched until after Bali.
  - Prepared overnight 10 Dec 2026 (nothing changed in Canva): proposals for new slides 7 to 13 in `Claude outputs/USULAN-slide-7-13.md`, with three open questions (Q1 template or our own colored boxes on Canva 11 and 14; Q2 keep the Monokai code blocks; Q3 is the designer Kotlin/Wasm). New file `assets/contoh_compose_designer_masked.png`: black boxes over "OpenAI-Compatible", the username, the endpoint URL and every `id.co.cimbniaga` in the code panel; the original stays.

