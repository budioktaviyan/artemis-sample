---
label: wayfinder:map
created: 2026-12-07
---
# Map: Deck for the next cities (Surabaya first)

Local-markdown tracker. One file per ticket in `tickets/`. A ticket is open until its file says `status: closed` and holds a resolution. The frontier is every open ticket whose `blocked-by` tickets are all closed and whose `assignee` is empty. The map only indexes; each decision lives in its ticket. The earlier map (`../MAP.md`) is the first effort and is finished.

## Destination

A new slide order for one deck used in Surabaya (12 Dec 2026), Bandung and Bali, agreed in `OUTLINE.md`: every slide has one message and a status (keep, merge, backup or delete), and the talk fits 30 to 35 minutes with the demo. Canva edits start only after this order is agreed.

## Notes

- Start every session by reading the START HERE section of `../../CONTEXT.md`, then this map. Budi does not want to explain earlier context again.
- Skills: `anthropic-skills:karpathy-guidelines` first. Grilling tickets: call the Skill tool for `mattpocock-skills:grilling` and `mattpocock-skills:domain-modeling`. Any wording that goes into slides or notes goes through `humanizer:humanizer`, `anthropic-skills:no-ai-slop` and `stop-slop:stop-slop`. `/mattpocock-skills:grill-me` and `/mattpocock-skills:wait-what` can only be typed by Budi.
- Discussion in Bahasa Indonesia. Slide text and notes in English. Ask questions as a numbered list, each with a recommendation.
- One ticket per session. Tickets on the frontier can run in parallel chats.
- Dates: today's work starts 7 Dec 2026. Aim to agree the order by 9 to 10 Dec, so Canva edits and rehearsal fit before 12 Dec. Demo app or report: decided by the night of 10 Dec; rehearse on 11 Dec.
- Fixed constraints:
  - One deck for all remaining cities, about 30 to 35 minutes per city.
  - Big order (Budi, 7 Dec 2026), never reversed: first what Artemis is, then the OCTO use case that uses Artemis and Antigravity. Artemis and Antigravity are the selling point for the event. Amended by Budi on 19 Dec 2026, after Surabaya: the migration background (slide 5) now comes first, as slide 2, before the Artemis slides.
  - The deck must still show the OCTO use case (Transfer Own Account), the OCTO Ink design system and the Compose Designer. Budi's team says they kept following OCTO Ink when they tried Artemis.
  - After slide 20 (the full journey) comes a live demo with no slide and no backup video, then back to slide 20, then the bridge line "All three screens passed, but Artemis did not do it alone." into "What we learned from Artemis". The demo shows Antigravity driving Artemis on a simple demo app, in a 5-minute slot that includes going back to slide 20. If the app is not ready, Budi shows `visual-diff-report-own-account.html` instead.
  - Deck rules in `../../CONTEXT.md` (Rules from Budi) still apply: no "flow", no bank name, no GPT-4o or OpenAI, rounded numbers, "POs", "Jetpack Compose", "OCTO Ink".
- Input for the tickets: Budi's duplicate groups from the first city, with Claude's check (7 Dec 2026, 25-slide numbering):
  1. Slides 3 and 4: duplicate (both list Artemis facts; "real phones and emulators" and "AI coding assistant" appear on both).
  2. Slides 5 and 6: duplicate (slide 6 caption repeats the two profiles; the diagram adds terms the talk never uses and says "Physical Android device").
  3. Slides 7, 11, 14, 22, 23, 24: partly. 7 and 23 repeat the four checks; 11 and 14 look alike (steps in groups, both repeat the Remote Config switch); 22 repeats 14 and 20; 24 is not a duplicate (the only "what we would do differently").
  4. Slides 8, 9, 10: partly. 8 and 10 share one message (AI must follow OCTO Ink); 9 duplicates 15, not 8 or 10.
  5. Slide 12 (widget): no clear role; not the use case and no Artemis; "about 90%" is from experience.
  6. Slides 13, 15 to 20, 22: partly. Repeated facts: the Debug Tools / Remote Config switch (11, 14, 17, 18, 19), quota then Antigravity (18, 20, 21), "checked by Artemis on an emulator" (13, 18, 20, 22). 15 duplicates 9. 13 and 16 have their own role.
  7. Slides 21, 23, 24: 21 and 23 duplicate (both "lessons"); 24 has unique content but is one more lesson in a row.
  - Root cause: the deck kept all 18 old migration slides and added the Artemis slides on top (decision of 27 Nov 2026 in `../MAP.md`), so it holds two stories.

## Decisions so far

<!-- one line per closed ticket: [title](tickets/file.md): gist -->

- [Talk focus: one story or two](tickets/0001-talk-focus.md): one story, Artemis, with the Transfer Own Account migration as the use case; the locked CFP description (seven promises) plus OCTO Ink and OCTO Storybook decide what stays; slide 14 stays, slides 9, 11, 12 and 15 leave the main story.
- [Time budget for 30 to 35 minutes](tickets/0002-time-budget.md): plan for 30 minutes, Q&A outside; minutes, not slide counts, are the limit; 20 content minutes (Artemis 5, OCTO background = slide 2 1.5, OCTO use case 5.5, how Artemis checked 5, closing 3), 5-minute demo slot for app or report (transitions included), 4-minute buffer that may go to the demo or the Artemis and use case sections (amended 7 and 8 Dec 2026), the demo shrinks if late.
- [Artemis introduction: slides 3 to 6](tickets/0003-artemis-introduction.md): three slides in the order 3, 6, 5; slide 4 deleted (facts into 3, GPT-4o and Codex gone); slide 6 keeps the README architecture diagram; slide 5 is the bridge to OCTO with "We used Pro"; the quota and MCP story is a lesson on slide 21, not part of how Artemis checked.
- [Where OCTO Ink and the Compose Designer sit in the Artemis story](tickets/0004-octo-ink-and-compose-designer.md): OCTO part runs 2, 8, 10, 9, 16, 13, 14 (foundation before the screen); OCTO Ink explained once on slide 8; slide 9 back for UI state and test tags; slide 16 is the OCTO Compose Designer only (storybook out, bank names masked); Artemis finds differences, the engineer fixes them with OCTO Ink.
- [Draft of the new slide order](tickets/0005-new-slide-order-draft.md): twenty slides, in `OUTLINE.md`: 1; 3, 6, 5; 2; 8, 10, 11, 9, 16, 13, 14, 17; 18, 19, 20; demo; 22; 21, 24; 25. Slides 4, 7, 12, 15 and 23 deleted, no backup section; slide 22 before 21; the quota and MCP story only on 21.

## Not yet specified

- (none)

## Out of scope

- Building the demo app (separate work; the report is the fallback).
- Editing Canva (after the order is agreed).
- Rewriting speaker notes (after the Canva edits, to match the edited slides).
- [OCTO background: why Jetpack Compose and why MVI](tickets/0006-octo-background-mvi.md): no MVI slide; the team confirmed the story is the UI migration and the unit tests of the journey, not the architecture (8 Dec 2026). MVI is named only on the skills slide.
- Whether the 70% figure was measured or estimated (it changes one bullet on Results, not the slide order). Answered 9 Dec 2026: the team's estimate; the Results bullet says so.
