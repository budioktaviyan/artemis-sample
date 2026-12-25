# Slide outline: Testing Jetpack Compose Migration with Google Artemis

Google DevFest 2026, Developer Track, Intermediate. Depok was the first city (5 Dec 2026). The remaining cities use this one deck: Surabaya (12 Dec 2026, done), Bandung (19 Dec 2026, done) and Bali (26 Dec 2026). Surabaya gave about 40 minutes and Bandung gives about 35; the talk stays planned for 30 minutes. Q&A is held by the organizers after the talk. Audience: about 80% college students, 20% professionals.

Order agreed with Budi on 9 Dec 2026 ([Draft of the new slide order](wayfinder/deck-v2/tickets/0005-new-slide-order-draft.md)), changed on 19 Dec 2026 after Surabaya: the migration background moved from slide 5 to slide 2. "New" is the position in the talk; "Canva" is the slide number in the current 25-slide Canva design (`DAHcIYcDxn0`) before the edits. Main points are working wording: final slide text is written during the Canva edits, through humanizer, no-ai-slop and stop-slop. Canva stays the source of truth for slide text; `SLIDES.md` is synced from it.

Story: first why migrating a mobile banking app is hard, then what Artemis is, then the OCTO use case that uses Artemis and Antigravity. Main message: a practical way to check a UI migration with an AI agent, and a realistic sense of what it can and cannot do today.

Timing: Budi keeps the pace in delivery. Checkpoints on the stage timer: slide 6 by 6:30, slide 14 by 15:30, demo by 20:30, back on slide 16 by 25:30. If late, the demo shrinks; no slide is skipped. Since 11 Dec 2026 the Canva page number equals the "New" number; the "Canva" column below shows the old numbers.

## 1. Title and migration background (about 2 min)

| New | Canva | Status | Main points | Min |
|---|---|---|---|---|
| 1 | 1 | keep (locked); illustration redrawn, approved 10 Dec 2026 | Title: Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App. Budi Oktaviyan, Android GDE. | 0.5 |
| 2 | 2 | keep; stakes line and "That's why we needed Artemis" added; layout tidied 11 Dec 2026 | Why migrating a mobile banking app is hard: the stakes, and why we needed Artemis. A banking app cannot ship a screen that looks or works differently after a migration. | 1.5 |

## 2. Artemis (about 4.5 min)

| New | Canva | Status | Main points | Min |
|---|---|---|---|---|
| 3 | 3 | keep, takes the facts of Canva 4; approved 10 Dec 2026 | What Artemis is: open source, in the google GitHub organization, Apache 2.0. You describe a task in plain words and it runs on an Android phone or emulator. Works with Gemini and other models. Why we tried it: hand checks are slow, and recorded scripts break when layouts change; Artemis looks at the screen and decides each step. 99%+ on AndroidWorld, as reported by the Artemis team. Web console screenshot. | 2 |
| 4 | 6 | keep as is; colors from DESIGN.md, approved 10 Dec 2026 | Two runners on one engine: the README diagram "How ARTEMIS is Architected", with its title and source line. | 1 |
| 5 | 5 | keep; Flash shortened, "We used Pro" added, labels bold, approved 10 Dec 2026 | How it works: observe, decide, tap. Flash in one line; Pro with its four roles (Planner, Operator, Checker, Safety Net). We used Pro. Bridge to the OCTO use case. | 1.5 |

## 3. OCTO use case (about 9 min)

| New | Canva | Status | Main points | Min |
|---|---|---|---|---|
| 6 | 8 | keep; stakes line dropped (now on slide 2), "grey" now "purple", key phrases bold, approved 10 Dec 2026 | AI-written Jetpack Compose has to follow OCTO Ink. The migration problem from experience, plus a short OCTO Ink definition (tokens, 40+ atoms, 100+ molecules). The left card drops "same look as XML, no broken transactions". The only slide that explains OCTO Ink. | 1 |
| 7 | 10 | keep; MVI named once, approved 10 Dec 2026 | Raw prompts against skills: why raw prompts fail, what a `SKILL.md` gives the AI. MVI named here only, as the reference the skills follow. No mapping bullet (the mapping plan is on Canva 11). | 1 |
| 8 | 11 | keep, all 11 steps stay; approved 10 Dec 2026 | The skill moves a screen in 11 steps (Audit, Plan, Convert, Test and Release). Step 5: "Map colors, typography and sizes to OCTO Ink" (the three token groups `OctoColor`, `OctoTypography`, `OctoSize`). Step 8: "Toggle screen with Firebase Remote Config". Artemis (bold) at step 3 (baseline) and step 10 (compare). | 1 |
| 9 | 9 | keep; approved 10 Dec 2026 | UI state and test tags: each screen takes its UI state from outside and carries test tags such as `btn_continue` that Artemis can read. No ViewModel bullet, no MVI word. | 1 |
| 10 | 16 | keep, rebuilt; approved 10 Dec 2026 | The OCTO Compose Designer (https://rnd-omo-compose-designer.web.app) writes Jetpack Compose code from a design and shows a preview. Masked designer screenshot (`assets/contoh_compose_designer_masked.png`); no Figma input on the slide. In the live demo, Budi uploads `assets/compose_own_account_fixed.png` (11 Dec 2026). The storybook page and "140+ components" leave the deck. | 1 |
| 11 | 13 | keep; approved 10 Dec 2026 | Transfer Own Account: ±2k lines of Kotlin classes in `:app` became Jetpack Compose in its own module (`:feature:transfer:own-account`), built with OCTO Ink. No MVI wording; drops "checked by Artemis on an emulator". | 1.5 |
| 12 | 14 | keep; approved 10 Dec 2026 | The migration was split into four PRs, each small enough to review: keep the existing screen, new module, toggle old and new screen, complete new journey. | 1.5 |
| 13 | 17 | keep, retitled; approved 10 Dec 2026 | Two ways to switch between the XML and Jetpack Compose screens: Firebase Remote Config in production (staged rollout, rollback), App Debug Tools in development and testing (debug builds only; Artemis taps this toggle for the comparison). App Debug Tools screenshot. | 1 |

## 4. How Artemis checked it (about 5 min, then the demo)

| New | Canva | Status | Main points | Min |
|---|---|---|---|---|
| 14 | 18 | keep, team choices only; approved 10 Dec 2026 | Our setup: Antigravity, our AI coding assistant, controls Artemis over MCP; sub-bullet: it reads our code, so its journey test looks for test tags first, then text, then coordinates. Pro profile on an Android emulator. Artemis reads the screen through its Accessibility Helper, so we turned it on in Settings > Accessibility. What we added: test tags (so Artemis can find them), the App Debug Tools toggle, a report for reviewers. Source line to the Artemis README (github.com/google/artemis). No quota line. | 1.5 |
| 15 | 19 | keep; approved 10 Dec 2026 | Same screen, XML against Jetpack Compose: every component sits within 3 dp of its XML position (largest move 2.7 dp). Red boxes on the components that still look different. Steps 1 and 2 say "With the App Debug Tools toggle off/on" (matches slides 13 and 14). Legend: "Still looks different from XML." | 2 |
| 16 | 20 | keep, quota line removed; approved 10 Dec 2026 | The full journey passed: form, summary and receipt, from the report. | 1.5 |
| demo | none | no slide | As in Depok: show `visual-diff-report-own-account.html` and the OCTO Compose Designer. Bandung (19 Dec 2026) and Bali (26 Dec 2026): live demo, Antigravity runs Artemis on the sample app in `demo/`. Then back to slide 16. | 5 |

## 5. Result and closing (about 4 min)

| New | Canva | Status | Main points | Min |
|---|---|---|---|---|
| 17 | 22 | keep, three bullets; approved 10 Dec 2026 | Results: the receipt, XML against Jetpack Compose, side by side. Screen checks took about 70% less time, based on our experience: reviewers read the Artemis report (`visual-diff-report-own-account.html`) in place of comparing by hand without Artemis. Built only with existing OCTO Ink components. The receipt matches the XML screen. | 1 |
| spoken | none | bridge line | "All three screens passed, but Artemis did not do it alone." Leads into the quota and MCP lesson. | |
| 18 | 21 | keep, cards 1 to 3 rewritten; approved 11 Dec 2026 | What we learned from Artemis: it worked best next to Antigravity and the engineer. Card 1 "Artemis compares the screens": Artemis compared the XML and Jetpack Compose screens by looking at them; for exact positions, Antigravity measured each component and wrote the report (Artemis is the comparison tool, Antigravity is not the only way to measure). Card 2 "The engineer fixes the differences" (human in the loop): Artemis found the promo cards and toolbar looked different from XML; the engineer fixed them and ran the test again. The Continue button sentence moved to the speaker note. Card 3 "Run Artemis from Antigravity", story only: in the web console Artemis sometimes could not find the Transfer Own Account menu and ran out of quota (429); a fallback model did not fix it; so we ran Artemis from Antigravity over MCP, then Artemis found and tapped the menu. | 2 |
| 19 | 24 | rewritten as the takeaway quote, unhidden; approved 11 Dec 2026 | Takeaway of the whole talk, as a quote of the day: “Artemis compares the screens, and **the engineer still decides**.” (human in the loop). No label, curly quotes, 72 px JetBrains Mono. The test-tag lesson and `btn_continue` were dropped (test tags are already on slide 14). | 1 |
| 20 | 25 | keep (locked) | Thank you, Questions and discussion, OCTO logo on the right. | 0.5 |

## Deleted

| Canva | Why |
|---|---|
| 4 | Its facts moved to Canva 3 (general) and Canva 18 (accessibility helper); GPT-4o and Codex go. |
| 7 | The four-checks spine is gone; Canva 3 says why hand checks are slow. |
| 12 | Outside the talk (Jetpack Glance widget, no Artemis). |
| 15 | Duplicates the preview part of Canva 9. |
| 23 | Repeats Canva 21. |

No backup section after "Thank you".

## Open points for the team

- None. "About 70% less time" on Canva 22 is the team's estimate (Budi, 9 Dec 2026), against a manual comparison without Artemis; the slide says "by our team's estimate".
