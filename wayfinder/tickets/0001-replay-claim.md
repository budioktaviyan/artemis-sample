---
type: grilling (HITL)
status: closed
blocked-by: []
assignee: claude
---
## Question

Slide 7 says Artemis "generates deterministic test scripts without LLM lag". The repo page does not say this. Does our setup save a finished run and replay the same steps later with no AI model call?

## Resolution (27 Nov 2026)

No. The model is needed at every run. Drop the claim from slide 7. The repo description supports the framing instead: Artemis turns natural-language instructions into Android automation and works with AI coding assistants such as Antigravity, Codex and Claude Code. Those assistants are the harness, and a harness needs a model to run.
