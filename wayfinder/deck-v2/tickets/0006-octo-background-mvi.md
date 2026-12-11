---
title: "OCTO background: why Jetpack Compose and why MVI"
label: wayfinder:grilling
status: closed
blocked-by: []
assignee: claude
---
## Question

What does the one MVI slide in the "OCTO background" section say? The screen history is VIPER, then MVVM (with XML), now MVI with Jetpack Compose, and the team picked MVI as the one pattern for all screens. The slide must link to Artemis: Transfer Own Account moved the UI and the architecture together, so the regression risk was higher and the Artemis check mattered. Decide the message, the evidence the audience sees, and how it sits next to slide 2.

Agreed (Budi, 7 Dec 2026): one slide, not a section of its own; about 3 minutes for slide 2 plus this slide. See the amendment in [Time budget](0002-time-budget.md).

Input: Budi's ClickUp doc on the architecture (workspace 90181331789, doc 2kzkkuud-356838, page 2kzkkuud-226578). Access denied on 7 Dec 2026, readable on 8 Dec 2026: the facts are in `reference/mvi-architecture.md` (the named page is an empty parent; the content is in its child pages "MVI Architecture" and "MVI Sample - Form"). The doc covers what MVI is and the team's building blocks; it says nothing about VIPER, MVVM or Artemis.

Open question for the team (pairing, 8 Dec 2026): did the MVI UI state (for example `TransferUiState`) play any part in the Artemis runs, such as listing the states Artemis had to reach? In the repo, UI state is linked only to Android Studio previews (slides 9 and 15), and test tags are the link to Artemis. Until the team confirms, the slide claims only the risk link (UI and architecture moved together).

Second question for the team (pairing, 8 Dec 2026): does Transfer Own Account (form, summary, receipt) follow the "one activity, several Compose screens, one combined state" pattern from "MVI Sample - Form"?

Insight candidates from the ClickUp doc (Claude, agreed to keep for this ticket by Budi, 8 Dec 2026; not yet decided):
1. A simple redrawn diagram of the team's own definition: Intent, then ViewModel, then one immutable UI State, then the Compose view; one-way flow. The doc has an image at the top that nobody has looked at yet.
2. "The view holds no business logic": links to slide 9 (a screen gets read-only UI state and callbacks), so every state can be checked one by one.
3. Before and after, only if the team confirms: about 2,000 lines in `FormOwnAccountActivity` before; with MVI the logic sits in the ViewModel and presenters and the screen only draws state.
Leave out: the Settings and ChooseUserId code samples, internal class names, and the form pattern unless Transfer Own Account uses it. Budi decides whether internal diagrams or class names may appear at a public event; the default is to redraw the concept without class names.

## Closed as out of scope (8 Dec 2026)

Budi's team confirmed that the Artemis story is about the UI migration to Jetpack Compose and the unit tests of the journey, not the architecture. No MVI slide (Budi, 8 Dec 2026). MVI is mentioned only on the skills slide, as a reference the skills follow. `reference/mvi-architecture.md` stays as Q&A material.
