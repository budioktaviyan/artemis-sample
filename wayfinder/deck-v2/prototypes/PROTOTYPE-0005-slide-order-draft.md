# PROTOTYPE: draft of the new slide order (v3, 9 Dec 2026)

Throwaway draft for [Draft of the new slide order](../tickets/0005-new-slide-order-draft.md). Budi reacts to it; once agreed, the order goes into `OUTLINE.md` and this file can go. Slide numbers are the current 25-slide Canva numbers. Message lines are working wording (checked with humanizer, no-ai-slop and stop-slop); final slide text is written during the Canva edits.

v2 changes (Budi, 9 Dec 2026): slide 11 back in the main story; slide 15 deleted; slide 22 stays; slide 9 stays with no skip rule; quota line off slide 20; accessibility setup bullet on slide 18; standalone tap failures added to the slide 21 story; 14 then 17 confirmed; OCTO use case may run long, Budi keeps the pace.

v3 changes (Budi, 9 Dec 2026): slide 11 keeps all 11 steps, the Remote Config step included; slide 22 (final result) before slide 21 (lessons learned); slide 21 card 3 tells the full move to running Artemis from Antigravity over MCP; the accessibility bullet on 18 is agreed; timing is Budi's to manage in delivery.

## Main story (20 slides, 30 minutes, no buffer left)

| Clock | # | Status | One message (working wording) | Min |
|---|---|---|---|---|
| 0:00 | 1 | keep (locked) | Title. | 0.5 |
| **Artemis** | | | | **4.5** |
| 0:30 | 3 | keep, takes slide 4's facts | Artemis runs a task you describe in plain words on an Android phone or emulator. Why we tried it: hand checks are slow and recorded scripts break when layouts change. | 2 |
| 2:30 | 6 | keep as is | Artemis has two runners on one engine (README diagram, title, source line). | 1 |
| 3:30 | 5 | keep | Artemis looks at the screen, picks the next step and taps. We used Pro. | 1.5 |
| **OCTO background** | | | | **1.5** |
| 5:00 | 2 | keep | A mobile banking app cannot ship a screen that looks or works differently after a migration. | 1.5 |
| **OCTO use case** (checkpoint: slide 8 by 6:30) | | | | **9** |
| 6:30 | 8 | keep, left card drops "same look as XML, no broken transactions" | AI-written Jetpack Compose has to follow OCTO Ink (tokens, 40+ atoms, 100+ molecules). | 1 |
| 7:30 | 10 | keep, no mapping bullet (Budi, 9 Dec 2026: slide 10 is raw prompts vs skills; the mapping plan is on 11) | Skills give the AI the OCTO Ink rules that raw prompts skip. MVI named here only, as the reference. | 1 |
| 8:30 | 11 | keep, back in, all 11 steps stay (Budi) | Our skill moves a screen in 11 steps: step 5 maps XML components to OCTO Ink atoms and molecules and values to tokens (wording changes, all 11 steps stay), it switches screens with Remote Config, and calls Artemis at step 3 (baseline) and step 10 (compare). | 1 |
| 9:30 | 9 | keep | Each screen takes its UI state from outside and carries the test tags Artemis needs (`btn_continue`). | 1 |
| 10:30 | 16 | keep, rebuilt as the OCTO Compose Designer | The OCTO Compose Designer writes Jetpack Compose code from a design and shows a preview. | 1 |
| 11:30 | 13 | keep, drops "checked by Artemis on an emulator" | Transfer Own Account went from 800+ lines of XML in `:app` to Jetpack Compose in its own module, built with OCTO Ink. | 1.5 |
| 13:00 | 14 | keep | We split the migration into four PRs, each small enough to review. | 1.5 |
| 14:30 | 17 | keep, retitled | We switch between the XML and Jetpack Compose screens two ways: Firebase Remote Config in production, App Debug Tools in testing. | 1 |
| **How Artemis checked it** (checkpoint: slide 18 by 15:30) | | | | **5** |
| 15:30 | 18 | keep, team choices only, no quota line, plus the setup bullet | Antigravity drives Artemis over MCP. It reads our code, so its journey test finds elements by our test tags first. Setup: turn on the Artemis Accessibility Helper on the emulator, or Artemis cannot read the screen. Antigravity's journey test finds elements by our test tags first. Pro, emulator, App Debug Tools switch, report for reviewers. | 1.5 |
| 17:00 | 19 | keep | Every component on the Jetpack Compose screen sits within 3 dp of its XML position. | 2 |
| 19:00 | 20 | keep, quota line removed (covered on 21) | The full journey passed: form, summary and receipt. | 1.5 |
| **Demo** (checkpoint: start by 20:30, back on slide 20 by 25:30) | | | | **5** |
| 20:30 | demo | no slide | Antigravity drives Artemis live on a small app, or the report as fallback. Back to slide 20, then slide 22. | 5 |
| **Closing** | | | | **4** |
| 25:30 | 22 | keep, three bullets: only existing OCTO Ink components; receipt matches XML; "about 70% less time" only if the team confirms it (Budi, 9 Dec 2026) | The final XML and Jetpack Compose screens match (receipt side by side). | 1 |
| 26:30 | 21 | keep, card 3 rewritten; spoken bridge line "All three screens passed, but Artemis did not do it alone." before this slide, tied to the quota story (Budi, 9 Dec 2026) | What we learned from Artemis: it worked best next to Antigravity and the engineer. Card 3 (story only, cause and fix stay on 18): standalone Artemis sometimes could not find the Transfer Own Account menu and ran out of quota (429); another model as fallback did not fix it; so we ran Artemis from Antigravity over MCP, and in our runs the menu tap worked. | 2 |
| 28:30 | 24 | keep, unhide, make it a full slide; says "test tags", not `automationTestTag` (Budi, 9 Dec 2026) | Next time we would add test tags to every component from the first screen, like `btn_continue` on slide 9, which Artemis can read. | 1 |
| 29:30 | 25 | keep (locked) | Thank you. | 0.5 |

Minutes check: 1 (title and thank you) + 24 content + 5 demo = 30. The 4-minute buffer went to the OCTO use case (slide 11 included) and slide 22. Budi keeps the talk within time through his delivery (9 Dec 2026). No slide is skipped.

## Slides out of the main story

| # | Status | Why |
|---|---|---|
| 4 | delete | Decided in [Artemis introduction](../tickets/0003-artemis-introduction.md). The accessibility helper fact moves to slide 18. |
| 7 | delete | The four-checks spine is gone ([Talk focus](../tickets/0001-talk-focus.md)); slide 3 says why hand checks are slow; remote toggle is on 17, Artemis on 18. |
| 12 | delete | Decided by the team (8 Dec 2026): outside the talk, no Artemis. |
| 15 | delete | Budi (9 Dec 2026): not needed. Duplicates the preview part of slide 9. |
| 23 | delete | Repeats 21 and the dropped four-checks recap. |

No backup section after "Thank you": every slide is either in the main story or deleted.

## Duplicate groups from the map, settled

1. Slides 3 and 4: 4 deleted, its facts in 3 (the accessibility helper in 18).
2. Slides 5 and 6: both stay, order 6 then 5; 6 is the README diagram, 5 carries the profiles.
3. Slides 7, 11, 14, 22, 23, 24: 11, 14, 22 and 24 stay with one message each (11 the skill's steps, 14 the four PRs, 22 the final comparison, 24 what we would do differently); 7 and 23 deleted. Slide 11 keeps all 11 steps; 17 is where the switch gets explained.
4. Slides 8, 9, 10: each has its own message (OCTO Ink once on 8, skills on 10, UI state and test tags on 9); 15 deleted.
5. Slide 12: deleted.
6. Slides 13, 15 to 20, 22: the switch is explained once on 17 (11, 14 and 18 name it, 19 uses it); "on an emulator" stays on 18 only; the quota story lives only on 21 (18 and 20 drop it); 22 keeps only the comparison result.
7. Slides 21, 23, 24: 21 and 24 stay, 23 deleted.

## The seven promises, checked

1. Hand checks slow, scripts break: slide 3.
2. What Artemis is: slides 3, 6, 5.
3. The 800+ line XML screen: slide 13.
4. Remote toggle and the comparison step: slides 17 and 19.
5. Full journey and the report for the PR: slides 18, 20, 22 and the demo.
6. Where Artemis needed help: slide 21.
7. What we would do differently: slide 24.
Plus OCTO Ink (8, then 10, 11, 13, 21, 22 as proof) and the OCTO Compose Designer (16).

## Carried, not settled here

- Q&A answer 2 ("It does not compare pixels" against the heatmap from our comparison step): speaker-note rewrite, after the Canva edits.
- Grill on the open points: done (9 Dec 2026), see the ticket.
- Final wording of every slide: during the Canva edits, through humanizer, no-ai-slop and stop-slop.
