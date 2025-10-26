# Candidate task: Repair the Task Processor

**Time limit: 10 minutes**

You have inherited a small function that prepares a list of tasks for a dashboard. The function currently produces incorrect results.

## Create your working branch.

```bash
git checkout -b #branch_name
```


## Required behavior

Implement `process_tasks(tasks)` (or the equivalent function in your selected language) so it:

1. Keeps only tasks whose `completed` value is `false`.
2. Ignores tasks whose `title` is empty or contains only whitespace.
3. Removes duplicate IDs, keeping the **first valid task** for each ID.
4. Sorts the remaining tasks by `id` in ascending numeric order.
5. Does not mutate the input list/array.

A task has this shape:

```json
{"id": 3, "title": "Deploy API", "completed": false}
```

Assume IDs are unique identifiers represented as integers, titles are strings, and `completed` is a boolean.

## Example

Input:

```json
[
  {"id": 3, "title": "Deploy API", "completed": false},
  {"id": 1, "title": "Fix bug", "completed": true},
  {"id": 2, "title": "Build UI", "completed": false},
  {"id": 3, "title": "Duplicate", "completed": false},
  {"id": 4, "title": "   ", "completed": false}
]
```

Expected output:

```json
[
  {"id": 2, "title": "Build UI", "completed": false},
  {"id": 3, "title": "Deploy API", "completed": false}
]
```

The recruiter will tell you when the 10-minute timer starts.
