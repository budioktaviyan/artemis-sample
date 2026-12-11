---
title: "Draft of the new slide order"
label: wayfinder:prototype
status: closed
blocked-by: [0001-talk-focus, 0002-time-budget, 0003-artemis-introduction, 0004-octo-ink-and-compose-designer]
assignee: claude
---
## Question

What is the new slide order? Draft it from slide 1 to "Thank you": one message per slide, a status for every current slide (keep, merge, backup or delete), the demo slot after slide 20 with the return to slide 20, and minutes per section within the time budget. Budi reacts to the draft until it is agreed, then it goes into OUTLINE.md. This ticket settles the duplicate groups listed in the map Notes.

Input from [Talk focus](0001-talk-focus.md): use its seven promises as the checklist, and its "Carried to other tickets" list (slide 13 narrative, Q&A answers 1 and 2, Budi checks slide 14 at the end).

Input from [Time budget](0002-time-budget.md): 20 content minutes in five sections, 12 to 13 content slides, slide 2 right after the Artemis part, a 5-minute demo slot (transitions included), and three checkpoints (use case at minute 7, demo at 17.5, back on slide 20 by 22.5) to mark on slides.

Amendment to the time budget (7 Dec 2026): minutes are the only limit, slide counts are not fixed; new "OCTO background" section (slide 2 plus one MVI slide, about 3 minutes, from [OCTO background](0006-octo-background-mvi.md)); buffer now 2.5 minutes; re-time the checkpoints.

Slide 12 (Jetpack Glance widget): delete. Budi's team confirmed on 8 Dec 2026 that it is outside the talk and never used Artemis.

Changes on 8 Dec 2026: the MVI slide is cancelled, so "OCTO background" is slide 2 alone (1.5 minutes) and the buffer is 4 minutes again (Amendment 2 in [Time budget](0002-time-budget.md)); spare time may go to the demo or the Artemis and use case sections. Slide 13: no MVI wording (Amendment in [Talk focus](0001-talk-focus.md)). MVI only on the skills slide, as a reference.

Input from [Artemis introduction](0003-artemis-introduction.md) (8 Dec 2026): Artemis section is slides 3, 6, 5 in that order (slide 4 deleted); slide 18 shows only the team's choices and drops its quota line; slide 21 keeps the "how we got to Artemis over MCP" story, rewritten to the 8 Dec account. See its "Carried to" list.


Input from [Where OCTO Ink and the Compose Designer sit](0004-octo-ink-and-compose-designer.md) (9 Dec 2026): OCTO part in the order 2, 8, 10, 9, 16, 13, 14, then 18; slide 9 back in (UI state and test tags, no ViewModel bullet, no MVI word); slide 16 is the OCTO Compose Designer only, with the masked designer screenshot; MVI named only on slide 10; OCTO Ink explained only on slide 8. Open here: slide 17 own slide or merged into 14, minutes for the OCTO part, and whether slide 9 is "skip if late". See its "Carried to other tickets".

Decided by Budi (9 Dec 2026, after closing the OCTO Ink ticket): slides 14 and 17 stay separate. Slide 14 is how the developers code the migration through to code review (the PRs). Slide 17's screenshot is App Debug Tools, which does almost the same job as Firebase Remote Config, with one difference: Firebase Remote Config works outside debug mode, while App Debug Tools works only in debug builds and is used by developers and QA. Artemis taps the App Debug Tools switch. Still open here: where slide 17 sits (Claude's suggestion: right after 14, so it leads into 18) and the minutes, because the OCTO part now holds seven slides (8, 10, 9, 16, 13, 14, 17) against 5.5 minutes.

Decided by Budi (9 Dec 2026): slide 17's one message is that the team toggles the migrated feature (XML or Jetpack Compose) in two ways: Firebase Remote Config for production (staged rollout and the rollback strategy), App Debug Tools for development and testing, which Artemis also uses for the diff test. So the title and the App Debug Tools screenshot are not a mismatch; the title only has to cover both ways. Order: 14 (the development plan) then 17 (testing and rollback) then 18. The minutes for the OCTO part are still open here.

Fact (Budi, 9 Dec 2026), for slide 18: the team uses Antigravity to drive Artemis over MCP because Antigravity reads the codebase, so the test code it generates matches the test tags that are really in the code. This adds to the slide 21 story (standalone Artemis hit 429, so the team moved to Antigravity over MCP); it does not replace it. It also links slide 9 (where the test tags are placed) to slide 18 (who uses them). Open: what "test code" means here (Artemis steps, UIAutomator over ADB, or both), so the slide 18 wording is exact.

Input (Budi, 9 Dec 2026), for slide 18: "test code" means option (a), the journey test. Budi shared the Python script Antigravity generated to run the Transfer Own Account journey (form, summary, receipt, then a logcat crash check), used with Artemis over MCP. Only an emulator is used, because device access on work machines blocks real phones. What the script does (Claude read it): it uses `uiautomator2` and `adb` against `emulator-5554`; it finds elements by resource id or test tag first (`et_amount`, `btn_continue`, `cv_sof_card`, `cv_summary_info`, `cl_receipt_content`), then by text, then by fixed screen coordinates as a last fallback. Settled (Budi, 9 Dec 2026): ADB to the emulator is fine and is used (for example `adb -s emulator-5554 logcat -c`); only ADB commands to a real phone are blocked. Slide 18 says the tests run on an emulator and never says "without ADB". Honest wording for the test tags: the script uses them first, then text, then coordinates. If the script is ever shown on a slide, mask the package name (bank name) and the user ID.

Prototype v1 (9 Dec 2026): [PROTOTYPE-0005-slide-order-draft.md](../prototypes/PROTOTYPE-0005-slide-order-draft.md). Waiting for Budi's reaction.

Budi's reaction to v1 (9 Dec 2026):
- Slide 11 stays in the main story: it explains the step-by-step SKILL the team wrote, how Artemis is used in it, and the mapping to OCTO Ink components.
- Slide 15: not needed (delete).
- Slide 22 stays: it shows the final result of the XML and Jetpack Compose comparison with Artemis.
- Slide 9 stays (as agreed in [Where OCTO Ink and the Compose Designer sit](0004-octo-ink-and-compose-designer.md)); no "skip if late" rule.
- The quota 429 story leaves slide 20; slide 21 covers it.
- The OCTO use case may take 8 minutes or more; Budi keeps the pace so the talk does not run over.
- Slide 14 goes straight to slide 17.
- New for "How Artemis checked it": a bullet on the accessibility setup on the emulator at Artemis's first setup.
- New fact: standalone Artemis sometimes failed to tap some components. This is part of why the team moved to Antigravity over MCP (slide 21 story).

Prototype v2 (9 Dec 2026): same file, updated with the points above. Waiting for Budi's reaction.

Budi's reaction to v2 (9 Dec 2026):
- Slide 11 keeps all 11 steps; nothing is removed, the Remote Config step included.
- Slide 22 (final result) comes before slide 21 (lessons learned).
- The accessibility setup bullet on slide 18 is fine.
- Slide 21 card 3 must tell the whole move: running Artemis from Antigravity over MCP.
- Timing: no further questions; Budi manages it in delivery so the talk does not run over.
- The remaining open points go to a grill session (Budi types `/mattpocock-skills:grill-me`).

Prototype v3 (9 Dec 2026): same file, updated. Open points listed in its "Carried" section.

Budi (9 Dec 2026): slide 21 card 3 and the slide 18 accessibility bullet are OK. Slide 24 has never been grilled; its content still comes from the original Google Slides draft, so its message is open. Budi asked where the bridge line "All three screens passed, but Artemis did not do it alone." comes from: it is a spoken line in the slide 20 speaker note (SPEAKER-NOTES.md, "Bridge to slide 21"; CONTEXT.md says agreed 7 Dec 2026), not text on any Canva slide. Grill on the open points started.

Grill round 1 (Budi, 9 Dec 2026):
- Bridge line: Budi says it to back the point with the team's own experience, tied to the model quota problem (slide 21 card 3).
- Accessibility and tap failures: the team knows about that problem, and it is a strong reason why they ran Artemis over MCP in Antigravity.
- Concrete tap failure: standalone Artemis trying to tap the "Transfer Own Account" menu item to open the form.
- Slide 10 explains raw prompts against skills only; the mapping plan belongs to slide 11. No mapping bullet on slide 10 (replaces point 4 of [Where OCTO Ink and the Compose Designer sit](0004-octo-ink-and-compose-designer.md) on this bullet).
- Slide 22: agreed, three bullets (only existing OCTO Ink components; receipt matches XML; "about 70% less time" only if the team confirms), receipt image stays; the unit tests, four steps and full journey bullets go.
- Slide 24: agreed. Say "test tags", not `automationTestTag`; the example is `btn_continue` from slide 9, a test tag Artemis can read. The MCP lesson stays on slide 21 only.

Grill round 2 (Budi, 9 Dec 2026):
- Bridge line: spoken after slide 22, right before slide 21; stays off the slides.
- Accessibility and tap failures, the team's analysis: the AI agent could not read the screen unless the accessibility helper was turned on (option a: the helper was sometimes not on, so Artemis could not read the "Transfer Own Account" menu and missed the tap). On slides this is "our analysis", not a proven cause.
- Over MCP the menu tap worked: Antigravity wrote the Python journey test from the OCTO codebase, using its test tags, so it found the intended component without ambiguity. This is the concrete example that allows "more reliable than standalone, in our runs" on slide 21 (team experience, not a measurement).
- Slide 11 step 5 names the components: XML components map to OCTO Ink atoms and molecules (and values to tokens). Wording only; all 11 steps stay.

Grill round 3 (Budi, 9 Dec 2026): option (a). Slide 18 holds the how: turn on the Artemis Accessibility Helper on the emulator, and Antigravity's journey test finds elements by test tags first. Slide 21 card 3 holds only the story and the outcome. Cause, in Budi's words: the team had not turned on the Artemis Accessibility Helper, so the standalone version (the Artemis web console) failed to find components as expected. Grill done; waiting for Budi to confirm v3 as the agreed order.

Budi (9 Dec 2026): the "about 70% less time" bullet stays on slide 22. Baseline: reviewers reading the Artemis report (`visual-diff-report-own-account.html`) against a manual comparison without Artemis. Measured or estimated is still open (out of scope of this map).

## Resolution (9 Dec 2026)

Agreed with Budi in chat (prototype v3, grill rounds 1 to 3). The full order, with main points and minutes per slide, is in `../../../OUTLINE.md`.

1. Order (Canva numbers): 1; Artemis 3, 6, 5; OCTO background 2; OCTO use case 8, 10, 11, 9, 16, 13, 14, 17; how Artemis checked it 18, 19, 20; demo (no slide), back to 20; result 22; spoken bridge line "All three screens passed, but Artemis did not do it alone."; closing 21, 24; 25. Twenty slides.
2. Deleted: 4, 7, 12, 15, 23. No backup section after "Thank you".
3. Timing: about 30 minutes; the 4-minute buffer went to the OCTO use case (9 minutes, slide 11 included) and slide 22. Budi keeps the pace in delivery; if late, the demo shrinks; no slide is skipped.
4. Slide 11 keeps all 11 steps; step 5 names OCTO Ink atoms and molecules. Slide 10 is raw prompts against skills, with no mapping bullet.
5. Slide 18 holds the how (Antigravity over MCP, test tags first, turn on the Artemis Accessibility Helper); slide 21 card 3 holds the story and outcome (standalone missed the Transfer Own Account menu and hit 429, fallback model, then Artemis from Antigravity over MCP, the tap worked in our runs). The quota story is on slide 21 only.
6. Slide 22 keeps three bullets and the receipt image; slide 24 says "test tags" with `btn_continue` as the example.

Prototype: [PROTOTYPE-0005-slide-order-draft.md](../prototypes/PROTOTYPE-0005-slide-order-draft.md) (throwaway; superseded by `OUTLINE.md`).

After closing (Budi, 9 Dec 2026): "about 70% less time" is the team's analysis or estimate, not a measurement. Slide 22 says "by our team's estimate" (`OUTLINE.md` updated).
