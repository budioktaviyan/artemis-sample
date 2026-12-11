# MVI architecture at OCTO (notes from the team's ClickUp doc)

Read 8 Dec 2026 from the team's engineering doc in ClickUp (workspace 90181331789, doc 2kzkkuud-356838):
- "Architectural & Design Patterns" (page 2kzkkuud-226578): empty parent page. Children: Module: Data; Core Module + Gradle Convention Plugin; Analytics; MVI Architecture.
- "MVI Architecture" (page 2kzkkuud-243798), first version 22 May 2026.
- "MVI Sample - Form" (page 2kzkkuud-347938).

Facts only, no code. Use for the "OCTO background: why Jetpack Compose and why MVI" ticket.

## What the doc says MVI is
- Model-View-Intent: one-way data flow, immutable state, predictable UI.
- User actions become Intents. The ViewModel processes them into a new immutable UI State. The Compose view draws that state.

## The team's building blocks
| Class | Role (from the doc) |
|---|---|
| MviIntent | What the user wants to do |
| MviEffect | One-time event (side effect), for example a loading dialog, an error, opening the camera |
| MviState | The whole UI state of a screen: the single source of truth |
| MviViewModel | Connects Intent, processing, State and Effect; enforces one-way flow |
| MviPresenter | Splits a large screen's logic into parts; each presenter handles its intents and updates its part of the state |
| MviActivity / MviFragment | Containers for a Compose screen; the view only observes state, holds no business logic |

## Samples in the doc
- Single page: ChooseUserId screen.
- Single page with several presenters: Settings screen (one SettingState, seven presenters such as header, account menu, profile, notification).
- Form journeys ("MVI Sample - Form"): one activity with several Compose screens, one combined state that holds each screen's state (FormAState, FormBState), navigation between the screens inside the activity.

## What the doc does not say
- Nothing about VIPER or MVVM, or why the team moved away from them (that history comes from Budi, 7 Dec 2026).
- Nothing about Artemis, testing with Artemis, or UI states as a target list for Artemis runs.
- Unit tests section: "to be added".
- Whether Transfer Own Account follows the "one activity, several Compose screens" form pattern.
