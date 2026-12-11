---
title: "Time budget for 30 to 35 minutes"
label: wayfinder:grilling
status: closed
blocked-by: []
assignee: claude
---
## Question

How do the 30 to 35 minutes split between slides, the demo (at least 5 minutes, or the report as fallback) and Q&A? The first city ran about 30 to 35 minutes with only a short report demo. The speaker-note timings of the 22 visible slides add up to about 34.5 minutes. The answer sets the minutes per section and how many slides the new order can hold.

## Resolution (7 Dec 2026)

Agreed with Budi in chat.

1. Plan for 30 minutes. Q&A is outside the 30 minutes (the organizers hold it after the talk), so no Q&A time inside the deck.
2. Budget:

| Part | Minutes |
|---|---|
| Title + "Thank you" | 1 |
| Content slides | 20 |
| Demo (into the demo, demo, back to slide 20) | 5 |
| Total | 26 |
| Buffer | 4 |

3. Content minutes per section, in the locked big order:

| Section | Minutes | About |
|---|---|---|
| Artemis (what, why, how it works, Antigravity over MCP) | 5 | 3 slides |
| Bridge: slide 2 "Why migrating a mobile banking app is hard", right after the Artemis part, opening the use case | 1.5 | 1 slide |
| OCTO use case: Transfer Own Account, four steps + Firebase Remote Config, OCTO Ink, OCTO Storybook | 5.5 | 3 to 4 slides |
| How Artemis checked it: slides 18, 19, 20 | 5 | 3 slides |
| Closing: "What we learned from Artemis" + "what we would do differently" | 3 | 2 slides |
| Total | 20 | 12 to 13 slides |

The slide counts are estimates; the slide order draft fixes them.
4. Demo: 5 minutes including going into the demo and back to slide 20 (changed from 8 by Budi, 7 Dec 2026, for safety), so the demo itself is about 4 minutes and the demo app shows one short task: Antigravity running Artemis on one screen. It is the same slot for the demo app and the report fallback, so the slide order does not change either way. The demo app needs internet (Antigravity and Artemis call Gemini); the report is a local file. Rule: if the internet still fails at minute 1 of the demo, open `visual-diff-report-own-account.html` (already open in a browser tab before going on stage). A phone hotspot is the backup connection. Budi's experience: demos run 5 to 10 minutes because of venue internet. The report alone took 3 to 5 minutes in the first city (Budi, 7 Dec 2026); that fits the 5-minute slot. Budi decides demo app or report by the night of 10 Dec 2026, so 11 Dec is rehearsal with the final choice and the slide 20 speaker note matches it. There is no Antigravity log from the real Transfer Own Account run, so with the report Budi says before opening it that Antigravity drove Artemis over MCP and wrote this report.
5. Budi's pace is uneven (1 to 3 minutes per slide), so time is kept per section, not per slide. Three checkpoints on a timer visible from the stage: start the OCTO use case at minute 7; start the demo at minute 17.5; back on slide 20 after the demo at minute 22.5 at the latest; the closing ends at about minute 26, and the 4-minute buffer absorbs slides that run long.
6. If late at a checkpoint, the demo shrinks (switch to the report earlier, or show one screen). The closing keeps its full 3 minutes, because "what we would do differently" is the last promise of the CFP description. A demo that ends early adds to the buffer.

Carried to other tickets:
- Artemis introduction: at most 5 minutes, about 3 slides.
- Where OCTO Ink and the Compose Designer sit: the whole use case section (with slides 13, 14, 17) has 5.5 minutes, about 3 to 4 slides.
- Draft of the new slide order: 20 content minutes, 12 to 13 content slides; mark the checkpoint slides; slide 2 sits right after the Artemis part.

## Amendment (7 Dec 2026, from the Artemis introduction session)

Agreed with Budi in chat.

1. Minutes are the only limit. The slide counts in the tables above were estimates and are dropped; the slide order draft sets the count, as long as each slide has one message and each section stays within its minutes. Budi's habit before AI help: 20 to 25 slides per 30-minute talk, without a demo.
2. New section "OCTO background" between the Artemis part and the OCTO use case: slide 2 ("Why migrating a mobile banking app is hard") plus one slide on the architecture path VIPER, then MVVM, then MVI. About 3 minutes. The extra 1.5 minutes come from the buffer, so the buffer is now 2.5 minutes. The talk stays 30 minutes.
3. Updated content minutes: Artemis 5, OCTO background 3, OCTO use case 5.5, how Artemis checked it 5, closing 3: 21.5 content minutes. Checkpoints still to be re-timed in the slide order draft (the use case now starts at about minute 8.5).

## Amendment 2 (8 Dec 2026)

The MVI slide is cancelled (see [OCTO background](0006-octo-background-mvi.md)). The "OCTO background" section is slide 2 alone again, 1.5 minutes, and the 1.5 minutes go back to the buffer: 20 content minutes, 4-minute buffer. Budi would rather spend spare time on the demo or on explaining Artemis and the OCTO use case (the XML to Jetpack Compose migration that Artemis checked and compared); the slide order draft decides that. Point 1 of the first amendment (minutes, not slide counts, are the limit) still stands.

