---
title: "Artemis introduction: slides 3 to 6"
label: wayfinder:grilling
status: closed
blocked-by: []
assignee: claude
---
## Question

How many slides introduce Artemis, and what does each carry? Slides 3 and 4 both list Artemis facts, and slide 6 repeats the two profiles from slide 5. Decide what the audience must know about Artemis before the use case (for example: what it does, why the team tried it, how it works, that Antigravity drives it over MCP, Gemini support) and which facts move to backup or go. Note: slide 4 still names GPT-4o, which breaks the deck rule.

Budget (from [Time budget](0002-time-budget.md)): at most 5 minutes, about 3 slides.

## Notes from the session (8 Dec 2026)

- Budi agreed: slide A (slide 3 as the first explanation of Artemis, with the general facts from slide 4) and slide B (slide 5, the bridge to the OCTO use case). Slide 4 goes: its architecture facts are covered by the slide 6 diagram.
- Slide 6 stays with the original diagram from the README section "How ARTEMIS is Architected" (Claude checked `assets/artemis/artemis_architecture_diagram.png`; the Canva version copies it). Its numbers are the project's claims, sourced on the slide. Claude's earlier advice to simplify or redraw it was wrong.
- Correction from Budi: the quota and fallback story is the team's own experience of how they came to run Artemis over MCP (standalone on Gemini, then a fallback SKILL to another model, then MCP driven by Antigravity), not part of how Artemis checked the screens. Details and open conflicts in START HERE of `../../../CONTEXT.md`.
- Agreed (Budi, 8 Dec 2026): order 3, 6, 5 (slide 5 is the last Artemis slide, the bridge to OCTO); slide 4 is deleted. The "how we got to MCP" story stays on slide 21 as a lesson, rewritten to the 8 Dec account. Slide 6 keeps the original README diagram, title and source line, with no extra line (Budi: the MCP choice is told on slide 21); the "more reliable than standalone" line goes on slide 21 once the team gives a concrete example.
- Agreed (Budi, 8 Dec 2026): slide 5 keeps Flash (one line) and Pro, with "We used Pro" on the Pro line; slide 3 says "Works with Gemini and other models" (GPT-4o gone with slide 4); "google GitHub organization, Apache 2.0" moves to slide 3; Python 3.12+ and the accessibility helper are deleted; iOS is a spoken Q&A answer only; slide 18 lists only the team's choices in one line each, and its quota line goes (the story is on slide 21).
- Agreed (Budi, 8 Dec 2026): the 99%+ AndroidWorld line says who claims it, along the lines of "as reported by the Artemis team" (final wording through humanizer, no-ai-slop and stop-slop).

## Resolution (8 Dec 2026)

Agreed with Budi in chat. Three slides, about 5 minutes, in this order:

1. **Slide 3: what Artemis is, and why we tried it** (about 2 minutes). Open source, from the google GitHub organization, Apache 2.0. You describe a task in plain language and it runs on an Android phone or emulator. Why we tried it: checking every screen by hand is slow, and recorded scripts break when layouts change; Artemis looks at the screen and decides each step. 99%+ on AndroidWorld, with who claims it ("as reported by the Artemis team", polished later). "Works with Gemini and other models." The web console screenshot stays. The line "web console, command line, Python SDK or an AI coding assistant" goes.
2. **Slide 6: how Artemis is architected** (about 1.5 minutes). The original diagram from the README section "How ARTEMIS is Architected", as it is in Canva, with title and source line. No extra line about MCP.
3. **Slide 5: how it works, observe, decide, tap** (about 1.5 minutes). The last Artemis slide, the bridge to the OCTO use case. Flash in one line, Pro with its four roles and "We used Pro".

Deleted: slide 4 (its general facts move to slide 3; its architecture facts are in the slide 6 diagram; GPT-4o and Codex go with it; Python 3.12+ and the accessibility helper go; iOS is a spoken Q&A answer only).

Carried to [Draft of the new slide order](0005-new-slide-order-draft.md):
- Slide 18 lists only the team's choices (Pro, emulator, Antigravity, test tags, Debug Tools switch, report), one line each, no repeat of the four roles; its quota line goes.
- Slide 21 keeps the "how we got to Artemis over MCP" story as a lesson, rewritten to the 8 Dec account (standalone on `gemini-3.5-flash-lite`, then the fallback to another model through `artemis.jsonc` plus the team SKILL, then MCP driven by Antigravity). "Better over MCP" is written as our experience, not as a README claim; add "more reliable than standalone" only with a concrete example from the team.
- The ">70% token reduction" on the slide 6 diagram is the project's number; do not mix it up with the team's "about 70% less time" on Results.
- All slide wording here is working wording; final text goes through humanizer, no-ai-slop and stop-slop.

