# Optional AI task descriptions

The authenticated `POST /api/ai/task-description` endpoint generates a plain-text task description from a title and optional context. It calls OpenAI's Responses API and does not store generated content automatically.

Set `OPENAI_API_KEY` before starting the server. You can optionally set `OPENAI_MODEL`; it defaults to `gpt-5.6`.

```bash
curl -X POST http://localhost:8080/api/ai/task-description \
  -H "Authorization: Bearer TOKEN" -H "Content-Type: application/json" \
  -d '{"title":"Prepare sprint review","context":"Summarise completed work and open blockers."}'
```

Request body:

```json
{"title":"Task title","context":"Optional supporting details"}
```
