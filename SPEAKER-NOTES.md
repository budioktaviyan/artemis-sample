# Speaker notes
## Testing Jetpack Compose Migration with Google Artemis: Lessons from a Mobile Banking App
**Event:** Google DevFest 2026  
**Speaker:** Budi Oktaviyan, Android GDE  
**Length:** 30 minutes, including a 5-minute live demo after slide 16

Rewritten 11 Dec 2026 for the final 20-slide deck (Canva page N = slide N). Reordered 19 Dec 2026: "Why migrating a mobile banking app is hard" moved from slide 5 to slide 2. The slides carry the message; these notes are a short backup. Slide text lives in SLIDES.md. Times come from OUTLINE.md.

---

### Slide 1: Title
* **Time:** 0.5 minutes

> "Hi everyone. I'm Budi, an Android GDE. Today I'll show how we tested a Jetpack Compose migration with Google Artemis, with lessons from a mobile banking app."

---

### Slide 2: Why migrating a mobile banking app is hard
* **Time:** 1.5 minutes

> "Our mobile banking app has millions of active users, serves conventional and sharia banking in one app, and carries heavy traffic every day. A migration can't cause downtime or broken transactions, and the new screen has to look the same as the XML one.
>
> The old XML screens are deeply nested, slow on older phones and full of scattered styles. Comparing every migrated screen with the old one by hand doesn't scale. That's why we needed Artemis: it can open both screens and compare them for us."

---

### Slide 3: What is Artemis, and why try it?
* **Time:** 2 minutes

> "Artemis is an open-source tool from the google GitHub organization. You describe a task in plain language, and it runs the task on an Android phone or emulator. It works with Gemini and other models.
>
> We tried it because checking every screen by hand is slow, and recorded scripts break when a layout changes. Artemis looks at the screen and decides each step. The Artemis team reports 99%+ on AndroidWorld, a benchmark from Google Research."

---

### Slide 4: Inside Artemis: two runners on one engine
* **Time:** 1 minute

> "Inside, one engine has two runners. FlashRunner runs the Flash profile, and GraphRunner runs the Pro profile. AI coding tools such as Antigravity talk to the engine over MCP, and the engine controls the Android device through ADB and UIAutomator2."

---

### Slide 5: How it works: observe, decide, tap
* **Time:** 1.5 minutes

> "It works in a loop. It reads the screen layout and takes a screenshot. A model picks the next action. Then it taps the element by index, or falls back to coordinates if that fails, and looks at the screen again.
>
> Flash is one model, about 3 to 5 seconds per step. Pro splits the work into four roles and takes 15 to 40 seconds per step. We used Pro."

---

### Slide 6: A design system that AI has to follow
* **Time:** 1 minute

> "Back to our migration. Developers want Jetpack Compose with previews and reusable tokens, and the bank wants every screen built on OCTO Ink, our design system. With 500+ screens to move, we give the AI one source of truth for design and make it follow that source.
>
> OCTO Ink has foundation tokens, 40+ atoms such as buttons and icons, and 100+ molecules such as payment cards and receipts."

---

### Slide 7: From raw prompts to executable skills
* **Time:** 1 minute

> "When we only prompted an LLM, it used standard Android widgets, skipped our tokens, let the keyboard cover buttons and missed the XML layout. We ended up rewriting those screens by hand.
>
> So we wrote skills: step-by-step guides in a SKILL.md that the AI follows. They list every OCTO Ink token and component, and every screen they build uses MVI."

---

### Slide 8: XML to Jetpack Compose in 11 steps
* **Time:** 1 minute

> "Our skill moves a screen in 11 steps, grouped into Audit, Plan, Convert, and Test and Release. Artemis appears twice. In step 3 it captures the XML screen as the baseline, and in step 10 it compares the Jetpack Compose screen with that baseline. The old XML screen stays as a fallback."

---

### Slide 9: Screens built to preview and test
* **Time:** 1 minute

> "Each screen takes read-only UI state and callbacks for user actions, so with mock data it previews in Android Studio without a device. One preview function gives us light mode, dark mode and large text. Every button and input also gets a test tag, such as btn_continue, so Artemis can find it."

---

### Slide 10: OCTO Compose Designer
* **Time:** 1 minute

> "To write the Jetpack Compose code faster, we use the OCTO Compose Designer. You upload a screenshot, an XML layout or a description, and it writes the code with a preview. It reads the same OCTO Ink components as our AI skills, and the preview runs in the browser with Kotlin/Wasm, so nobody has to build the app."

---

### Slide 11: Use case: Transfer Own Account
* **Time:** 1.5 minutes

> "Our use case is Transfer Own Account, moving money between your own accounts. Before, it was around 2,000 lines of Kotlin classes in the app module, with layouts nested five levels deep, and showing or hiding a section made the screen flicker.
>
> Now it's Jetpack Compose in its own module, built from OCTO Ink components such as the account picker and the amount input."

---

### Slide 12: How we split the migration into 4 PRs
* **Time:** 1.5 minutes

> "We split the work into four PRs, each small enough to review. The first kept the existing screen and put the old and new screens behind Firebase Remote Config. The second added a new module with the input screen in Jetpack Compose, with all 70+ unit tests passing. The third added the toggle that opens either screen. The fourth built the summary and receipt, so the whole journey stays in the new screens."

---

### Slide 13: Two ways to toggle the screens
* **Time:** 1 minute

> "We can toggle the screens in two ways. In production, Firebase Remote Config lets us go back to the XML screen without a new release, and turn the new screen on for a small group of users first. In debug builds, App Debug Tools has a toggle, and Artemis taps it to open either screen."

---

### Slide 14: How we used Artemis
* **Time:** 1.5 minutes

> "Antigravity, our AI coding assistant, controls Artemis over MCP. It reads our code, so its journey test looks for test tags first, then text, then coordinates. We ran the Pro profile on an Android emulator, with the Artemis Accessibility Helper turned on.
>
> Around Artemis we added test tags, the App Debug Tools toggle, and a report that puts screenshots of both screens side by side for reviewers."

---

### Slide 15: Same screen: XML vs Jetpack Compose
* **Time:** 2 minutes

> "With the toggle off, Artemis opens the XML screen and takes a screenshot. With the toggle on, it does the same for the Jetpack Compose screen. Antigravity then measures 10+ components, and each one sits within 3 dp of its XML position. That measurement covers position only.
>
> The red boxes mark what still looks different. Another app engineer reviews the report, and the engineer who migrated the screen fixes the differences and runs the test again."

---

### Slide 16: The full journey: form + summary + receipt
* **Time:** 1.5 minutes, then the demo

> "Then we ran the whole transfer, end to end. On the form we enter IDR 50,000 and tap Continue. On the summary we check the amount and the destination account. The receipt shows a success message and the transaction details. The report shows that all three screens passed."

> "Now let me show you Antigravity and Artemis live, on a small app. Our team used Pro. For this demo I'm using Flash, because it's faster."

*[Live demo, about 5 minutes. Then come back to this slide.]*

> "Now back to our transfer journey."

---

### Slide 17: Results
* **Time:** 1 minute

> "Screen checks took about 70% less time, based on our experience, because reviewers read the Artemis report instead of comparing by hand. We built the screen only with existing OCTO Ink components. And on the receipt you see here, the success message, the transaction details and the buttons match the XML screen."

*Bridge to slide 18:* "All three screens passed, but Artemis did not do it alone."

---

### Slide 18: What we learned from Artemis
* **Time:** 2 minutes

> "First, Artemis compared the screens by looking at them, and for exact positions we had Antigravity measure each component.
>
> Second, the engineer fixed what Artemis found, the promo cards and the toolbar. The Continue button still looks different, and that was the engineer's call: it uses a different OCTO Ink component on purpose.
>
> Third, in the web console Artemis sometimes missed the Transfer Own Account menu and ran out of quota. A fallback model didn't help. Once we ran Artemis from Antigravity over MCP, it found and tapped the menu."

---

### Slide 19: Takeaway quote
* **Time:** 1 minute

*[Read the quote, then pause.]*

> "Artemis gives you a report. You still decide what counts as a pass."

---

### Slide 20: Thank you
* **Time:** 0.5 minutes

> "Thank you for listening. I'm happy to take your questions now."
