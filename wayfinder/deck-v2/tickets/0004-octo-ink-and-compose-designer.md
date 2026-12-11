---
title: "Where OCTO Ink and the Compose Designer sit in the Artemis story"
label: wayfinder:grilling
status: closed
blocked-by: [0001-talk-focus]
assignee: claude
---
## Question

The deck must still show the OCTO use case, the OCTO Ink design system and the Compose Designer, and Budi's team says they kept following OCTO Ink when they tried Artemis. How exactly did OCTO Ink guide the Artemis runs, and where in the new story do OCTO Ink (now slides 8 and 10) and the Compose Designer (now slide 16) appear, so each is said once?

Name (Budi, 7 Dec 2026): the tool is "OCTO Storybook", described as "a Jetpack Compose Designer", as in the slide 16 title.
Correction (Budi, 9 Dec 2026): quota error 429 never happened with OCTO Storybook. It happened only in the Artemis comparison: standalone Artemis ran out of tokens (HTTP 429), so the team moved to Antigravity talking to Artemis over MCP. That story stays on slide 21. (Replaces the 7 Dec line that put a 429 in OCTO Storybook.)

Budget (from [Time budget](0002-time-budget.md)): the whole OCTO use case section, including slides 13, 14 and 17, has 5.5 minutes, about 3 to 4 slides.

Input (Budi, 8 Dec 2026): MVI is mentioned on the skills slide (now slide 10, "From raw prompts to executable skills") as a reference the skills follow, nowhere else on the slides.

## Working notes (grilling, 9 Dec 2026)

Settled with Budi in chat (round 1):

1. How OCTO Ink and Artemis meet: most XML screens do not follow OCTO Ink (much of the old UI predates the design system guidelines). The Jetpack Compose version always follows OCTO Ink, wherever the component already exists in OCTO Ink. Artemis does not know OCTO Ink: it finds the visual differences, and the engineer fixes them. Evidence in `visual-diff-report-own-account.html`: Summary fixes use OCTO Ink tokens and components (`OctoSize.Space25dp` for the XML `@dimen/margin_25`, `TextAV CaptionSemiBold`, `SummarySofCard`).
2. Slides 8 and 10 stay separate, in the order 8, 10, then 9. Slide 8: the migration problem from experience plus a short definition of OCTO Ink. Slide 10: why skills instead of raw prompts. Slide 9: a sample of UI state in Jetpack Compose.
3. OCTO Storybook (slide 16) stays its own slide: OCTO Ink has a storybook that developers use as a reference and the product team (non-developers) can use too.
4. The 429 story belongs only to the Artemis comparison (see Correction above). It does not go on slide 16.
5. OCTO Ink is explained once (tokens, atoms, molecules) on slide 8. Other slides name it only as proof. Slide 13 keeps "built with the OCTO Ink design system" to say the new screen was updated to match the design system.

Settled with Budi in chat (round 2):

6. Slide 9 stays in the main story, after slide 10, as an optional slide. It shows how the team writes UI state in Jetpack Compose and links to the Artemis comparison through test tags, for example `btn_continue`. This reverses point 7 of [Talk focus](0001-talk-focus.md) for slide 9 only (slide 15 stays out).
7. Order: foundation before the screen. 2, 8, 10, 9, 16, then 13, then 14, then the Artemis check (18). Slide 14 is how the developers split the work into PRs for code review.
8. XML and OCTO Ink: most XML screens have no OCTO Ink components, and the XML stays as it is. During the migration the skills map the XML components to OCTO Ink and fix them. The Jetpack Compose version must follow the OCTO Ink guidelines. Some XML screens already use OCTO Ink components, but less completely than Jetpack Compose.
9. Two pages on the same web app (Budi): https://rnd-omo-compose-designer.web.app is the designer, a code generator for developers and non-developers; https://rnd-omo-compose-designer.web.app/storybook is the list of OCTO Ink components, the foundation of the design system.

Settled with Budi in chat (round 3):

10. Slides 2 and 8 stay separate and sit next to each other, so the talk runs straight from one to the other. Slide 2 speaks to everyone (why the stakes are high, why we needed Artemis); slide 8 speaks to developers. The overlap leaves slide 8: its left card drops "same look as XML, no broken transactions" and keeps the developer view plus "500+ screens, one source of truth, AI that has to follow it".
11. Rule when Artemis finds a difference (Budi confirmed): Jetpack Compose must follow OCTO Ink; where an OCTO Ink token matches the XML value, use it (`margin_25` to `OctoSize.Space25dp`); where the OCTO Ink component looks different from the XML, OCTO Ink wins (the Continue button). The skills do the XML-to-OCTO Ink mapping during the migration. Told on slide 21 card 2; slide 10 gets one bullet that the skills map XML components to OCTO Ink.
12. Slide 16 shows only the designer (code generator), at https://rnd-omo-compose-designer.web.app. The storybook page leaves slide 16, because the skills already cover the mapping to OCTO Ink components. This replaces round 1 point 3. Fact: the app's own header reads "OCTO Compose Designer"; the old screenshot `assets/compose_designer_web.png` (13 Nov 2026) shows an empty chat with the UI in Bahasa and model "Gemini 2.5 Flash".

Settled with Budi in chat (round 4):

13. Slide 9's job: how the team builds UI state in Jetpack Compose (tied to the pattern move from VIPER and MVVM to MVI), and how test tags are placed so Artemis can diff the screens (`btn_continue`). Whether slide 9 is "skip if late" is left to the slide order draft.
14. Name for slide 16: the app at https://rnd-omo-compose-designer.web.app, "OCTO Compose Designer" (its own header). "Storybook" is no longer a slide name.
15. No storybook source line on slide 8: the skills already cover the OCTO Ink components.
16. Slide 16 screenshot for now: `assets/contoh_compose_designer.png` (Budi, 9 Dec 2026), a sample home address form, until the team sends a Transfer Own Account capture. It shows OCTO Ink tokens (`OctoTypography`, `OctoColor`, `OctoSize.Space8dp`, `SwitchAV`) and `automationTestTag` in the generated code. Before it goes on a slide it must be cropped: the top bar shows "OpenAI-Compatible", a third-party endpoint URL and Budi's username, plus the browser and macOS chrome.
17. Update (Budi, 9 Dec 2026), replaces the screenshot in point 16: `assets/contoh_compose_designer.png` is now an OCTO Compose Designer run on Transfer Own Account. Input: a Figma capture, `assets/sample_own_account.png` (form with sample accounts, "Lanjut" button). Output: Jetpack Compose code plus a preview. The preview uses the designer's instant HTML/CSS renderer ("Legacy (HTML/CSS)"), not a real Jetpack Compose render. What blocks it from a slide as it is: the top bar ("OpenAI-Compatible", third-party endpoint URL, Budi's username), and the code panel, which shows the bank's package name in `package id.co.cimbniaga...` and every `import id.co.cimbniaga.core.ui...` line.

## Resolution (9 Dec 2026)

Agreed with Budi in chat. Where the working notes above disagree, this wins.

1. How OCTO Ink and Artemis meet. Most XML screens have no OCTO Ink components and stay as they are. During the migration the skills map the XML components to OCTO Ink, and the Jetpack Compose version must follow OCTO Ink. Artemis does not know OCTO Ink: it finds the visual differences, and the engineer fixes them by one rule. Where an OCTO Ink token matches the XML value, use it (`margin_25` to `OctoSize.Space25dp`). Where the OCTO Ink component looks different from the XML, OCTO Ink wins (the Continue button).
2. Order of the OCTO part, foundation before the screen: 2, 8, 10, 9, 16, 13, 14, then the Artemis check (18). Where slide 17 goes (own slide or merged into 14) is for the slide order draft.
3. Slides 2 and 8 stay separate and sit next to each other. Slide 2 is for everyone: the stakes, and why we needed Artemis. Slide 8 is for developers: the migration problem from experience, plus a short OCTO Ink definition (tokens, 40+ atoms, 100+ molecules). Its left card drops "same look as XML, no broken transactions" (said on slide 2). No storybook source line.
4. Slide 10: why skills instead of raw prompts. It is the only slide that names MVI, as the reference the skills follow. It gets one bullet that the skills map XML components to OCTO Ink.
5. Slide 9 returns to the main story (reverses point 7 of [Talk focus](0001-talk-focus.md) for slide 9 only). Priority: UI state in Jetpack Compose, and how test tags (`btn_continue`) are placed for the Artemis diff. The bullet "It needs no ViewModel or anything else from the app." is removed. No MVI, VIPER or MVVM on the slide; Budi says the MVI link out loud. Whether slide 9 is "skip if late" is for the draft.
6. Slide 16 is the OCTO Compose Designer (https://rnd-omo-compose-designer.web.app), the code generator for developers and non-developers. The storybook page leaves the deck, because the skills already cover the OCTO Ink components, so the "140+ OCTO Ink components" bullet goes too. Image: `assets/contoh_compose_designer.png`, the designer run on Transfer Own Account. Next to it, if the layout has room, the Figma input `assets/sample_own_account.png`; it is the first thing to drop if the slide gets tight, since Budi explains it in the demo. Image preparation before Canva: no crop; solid black boxes over every bank name in the code panel (`package` and `import id.co.cimbniaga...` lines) and over the top bar's "OpenAI-Compatible", endpoint URL and username. The preview is the designer's HTML/CSS renderer, not a native Jetpack Compose render, so the slide keeps "writes Jetpack Compose code with a preview" and claims no exact match with Figma.
7. OCTO Ink is explained once, on slide 8. Elsewhere it appears only as proof: slide 13 ("built with the OCTO Ink design system", to show the screen was updated to the design system), slide 21 card 2 (the rule in point 1), and Results.
8. Quota error 429 belongs only to the Artemis comparison story on slide 21, never to the Designer.

Facts (Budi, 9 Dec 2026):
- The preview is HTML because of a restriction in the OCTO codebase: some Gradle dependencies (jar) cannot be reached from the hosted app. Seeing it natively means updating the OCTO project directly.
- Hard-coded strings in the generated code are on purpose: engineers swap them for the project's own resources by hand. The full generated code is in the designer's conversation "sample own account transfer".
- Budi may use the Transfer Own Account designer sample in the demo, as a fallback if there is no time to build a demo app outside the OCTO use case. For the demo decision on the night of 10 Dec (outside this map).

Carried to other tickets:
- [Draft of the new slide order](0005-new-slide-order-draft.md): the order in point 2; slide 17 own slide or merged into 14; the OCTO part now holds 8, 10, 9, 16, 13, 14 (and maybe 17) against 5.5 minutes, so it needs buffer minutes or a merge; whether slide 9 is "skip if late"; slide 18 keeps only a short "test tags" phrase so it still reads if slide 9 is skipped.
