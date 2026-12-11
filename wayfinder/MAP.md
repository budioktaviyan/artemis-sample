# Map: DevFest Bandung talk journey

Local-markdown tracker. One file per ticket in `tickets/`. A ticket is open until its file says `status: closed` and holds a resolution. The map only indexes.

## Destination

A final `SLIDES.md` with all content and a consistent journey, ready to move into Canva. Journey spine: "How might we judge the result?" Artemis 5W1H comes first, then the use case from our mobile banking app.

## Notes

- This map carries execution: the last tickets draft and polish `SLIDES.md`. Everything before them is a decision.
- English only. No "Act" labels on slides. Plain section names.
- Every line of slide text goes through `humanizer:humanizer` and `no-ai-slop` before it lands in `SLIDES.md`.
- Artemis claims must be on the repo page (github.com/google/artemis) or labelled "we built". See `reference/artemis-at-a-glance.html`.
- No bank name or OCTO in anything that goes into the CFP. The slides may use the use-case names the user chose to keep.
- Decisions made in chat before this map existed are listed below without a ticket. Later decisions get a closed ticket.
- Make short, targeted edits. Do not rewrite whole files.

## Decisions so far

- Source of truth: `SLIDES.md` first, then Canva (edited in Canva). `SLIDES.pdf` is for comparison only. Decided 27 Nov 2026.
- Keep all 18 existing slides. Add new ones for Artemis 5W1H, our setup, and where Artemis needed help. Time is about 30 minutes in total. Not a cut criterion.
- Spine: "How might we judge the result?" with four rungs: IDE previews, browser storybook, remote toggle, Artemis on a real phone.
- Slide 8 (widget) is the first build story. It sets up the question "how might we judge the result with Artemis?".
- Fallback chain, heatmap diff, and `automationTestTag` locators are our own use-case work. Label them "we built". Keep them out of the Artemis introduction.
- Gemini and Antigravity are a selling point for a Google audience. Use only what the repo page supports: Gemini among supported models, Antigravity as an IDE target over MCP. A live Antigravity demo may come later.
- Slide 7: drop "deterministic test scripts without LLM lag". Our setup needs the model on every run. [Replay claim](tickets/0001-replay-claim.md)
- Slide 6: use the PDF version, with Artemis at steps 3 and 10.
- Slide 17: remove repeated lines. Keep the team's numbers as given.
- Slide 18: split. One summary slide of what we learned, then a short thank-you slide.
- Slide 9: drop the "Pixel 8" caption. Slide 16: data is already dummy in the test environment.
- Journey outline lives in `SLIDES.md` (23 slides, five sections). No separate outline file. [Journey outline](tickets/0003-journey-outline.md)
- Slide 20 (where Artemis needed help): three cases drafted from our own files, to be confirmed. [Cases](tickets/0002-where-artemis-needed-help.md)
- Slide 18 tells the before and after story (diff image = first run, side-by-side = after fixes). [Slide 18 story](tickets/0005-slide-15-story.md)
- Slide 22 "what we would do differently": add `automationTestTag` from the first screen. [Differently](tickets/0008-what-we-would-do-differently.md)
- Slide 21 numbers stay as the team gave them. No Q&A answers prepared, because the room is about 80% students.
- Slides 2 and 4 get one plain line each for Compose, XML and MCP.
- Slide 19 and 17: the Transfer Own Account runs used `--profile pro` (confirmed by the team, 27 Nov 2026).
- Slide 20 case 2: the first Compose capture was off from the XML screen. The team then adjusted promo cards, toolbar, Continue button and more. The clock moved into case 1. Confirmed by the user, 27 Nov 2026.
- Speaker notes wait until `SLIDES.md` is final. Canva comes after that.

## Not yet specified

- Q&A cheat sheet changes once the slides settle.
- Which slides move to backup, if any, once the real running time is known.

## Out of scope

- Speaker notes rewrite (later effort).
- Canva build (later effort).
- iOS and general Android testing tools.

## Round 3 decisions
- Slide 13 blueprint redrawn as an English diagram (`assets/blueprint_four_parts.png`, SVG kept). Content unchanged.
- Slide 17 keeps the Antigravity wording (AG is the agent that runs Artemis).
- Optional live demo added as slide 20 (ticket 0004 closed). Deck is now 24 slides.
- OctoInk counts settled by the team: 39 atoms, 91 molecules, 130 components. Slides 7 and 9 updated.
