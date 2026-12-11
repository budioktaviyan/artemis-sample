---
title: "Talk focus: one story or two"
label: wayfinder:grilling
status: closed
blocked-by: []
assignee: claude
---
## Question

What is the one story of this talk? The title promises "Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App", but the deck holds two stories: how the team migrated with AI (slides 8 to 15) and how it verified the result with Artemis (slides 3 to 6, 17 to 21). Options to weigh: Artemis verification as the story with the migration as short background; two equal stories; or the migration as the story with Artemis as one step. The answer decides the fate of slides 8 to 12, 14 and 15.

## Resolution (7 Dec 2026)

Agreed with Budi in chat.

1. One story: introduce Artemis, with the Transfer Own Account migration (XML to Jetpack Compose, built on OCTO Ink and OCTO Storybook) as the use case. The migration is the use case, not a second story.
2. The CFP title and description are locked (published by every city's GDG). The description is the yardstick for the deck. Its seven promises: (1) why checking by hand is slow and scripted UI tests break; (2) what Artemis is; (3) the transfer screen that started as 800+ lines of XML; (4) the remote toggle opens the old and new screens, plus the comparison step we built; (5) the full journey form, summary, receipt, plus the report for the pull request; (6) where Artemis needed help: the three cases on slide 21 (the status bar clock in the report is not used); (7) what we would do differently: slide 24. Plus OCTO Ink and OCTO Storybook (Budi). Any other slide stays only if it supports one of these.
3. Main message of the talk: the description's last sentence, "a practical way to check a UI migration with an AI agent, and a realistic sense of what it can and cannot do today."
4. The four-rung spine "How might we judge the result?" is no longer the skeleton. The order follows the description: problem, Artemis, use case, how Artemis checked it, where Artemis needed help, what we would do differently. Budi fixed the big order after closing (7 Dec 2026): first what Artemis is, then the OCTO use case with Artemis and Antigravity (the selling point); it is never reversed. Where the problem slide (2) sits is open in the map.
5. Slide 13 gets a before/after line (Before: XML + MVVM in `:app`. After: Jetpack Compose + MVI in its own module `:feature:transfer:own-account`), a short phrase that the app mixes VIPER, MVVM and MVI and all screens move to MVI, and that this screen moved the UI and the architecture together while most screens move the UI first. Final wording in the slide order draft, through humanizer, no-ai-slop and stop-slop.
6. Slide 14 (four steps, four PRs) stays in the story as the setup that made the Artemis check possible. It may merge with slide 17.
7. Slides 9, 11, 12 and 15 leave the main story (backup or delete is decided in the slide order draft). Test tags and "Artemis at steps 3 and 10" move to "How we used Artemis".
8. Slides name the remote toggle Firebase Remote Config only.

Facts from Budi's team (7 Dec 2026):
- The change was split into four PRs because one PR was too big to review well. Step 1: unit tests that record the current behaviour, `Old*` prefix on related classes, a feature toggle (Debug Tools or remote toggle). Step 2: new module `:feature:transfer:own-account` with the Jetpack Compose screen, activity and fragment, MVI, and unit tests that check the XML and Jetpack Compose versions behave the same. Step 3: routing to the new module, toggle default set to the new screen, remote config set up to switch back on issues. Step 4: summary and receipt screens in Jetpack Compose.
- The XML layout of the screen is 800+ lines. `FormOwnAccountActivity` (Kotlin) is 1,982 lines; round it on slides (about 2,000).
- Screen history: VIPER, then MVVM (with XML), now MVI with Jetpack Compose. The team picked MVI as the one pattern for all screens.
- Quota error 429 happened twice: in the Artemis test of Transfer Own Account (the story on slides 20 and 21 stays) and while trying OCTO Storybook (they switched models, then used Antigravity with Gemini 4).
- The team also uses Flagr for the remote toggle; slides name only Firebase Remote Config (Google event).

Carried to other tickets:
- Where OCTO Ink and the Compose Designer sit: the quota story in OCTO Storybook.
- Draft of the new slide order: the slide 13 narrative for "800+ lines of XML" was weak in the first city; Q&A answer 1 needs one sentence that this screen moved UI and MVI together; Q&A answer 2 says "It does not compare pixels" but the report has a heatmap from the comparison step we built; Budi checks that slide 14 reads well once the whole draft is done.

## Amendment (8 Dec 2026)

Point 5 changes: slide 13 does not mention MVI, VIPER or MVVM. The before/after line is only "XML in `:app`" to "Jetpack Compose in its own module (`:feature:transfer:own-account`)". MVI appears only on the skills slide, as a reference the skills follow, and in spoken Q&A answers. Reason: Budi's team confirmed the focus is the UI and the unit tests of the journey.


## Correction (9 Dec 2026)

The fact line "Quota error 429 happened twice ... and while trying OCTO Storybook" is wrong (Budi, 9 Dec 2026). The 429 happened only in the Artemis comparison: standalone Artemis ran out of tokens, so the team moved to Antigravity talking to Artemis over MCP. Nothing about 429 goes with OCTO Storybook.

## Amendment 2 (9 Dec 2026)

Point 7 changes for slide 9 only: slide 9 returns to the main story, after slide 10, for UI state and the test tags used in the Artemis diff. Slide 15 stays out. See [Where OCTO Ink and the Compose Designer sit](0004-octo-ink-and-compose-designer.md).
