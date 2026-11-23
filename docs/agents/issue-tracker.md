# Issue tracker: GitHub

Issues and specs live in joeytomoyama/tea9 on GitHub.
Use the gh CLI from this repository.

## Operations

- Read: gh issue view <number> --json number,title,body,labels,comments
- List: gh issue list --state open, adding label filters as needed.
- Create: gh issue create --title "..." --body-file <file>
- Comment: gh issue comment <number> --body-file <file>
- Label: gh issue edit <number> --add-label "..." or --remove-label "..."
- Close: post the explanation first, then run gh issue close <number>.

Before creating an issue, verify the target with:
gh repo view --json nameWithOwner

Publish tickets only to joeytomoyama/tea9.

Use native GitHub sub-issues and blocking dependencies when supported.
Otherwise, record "Part of #<parent>" and "Blocked by: #<number>"
at the top of the child issue body. A ticket is unblocked when
every blocker is closed.

## Pull requests as a triage surface

PRs as a request surface: no.

## Skill terminology

"Publish to the issue tracker" means create a GitHub issue.
"Fetch the relevant ticket" means read the GitHub issue.

## Wayfinding

A map is an issue labelled wayfinder:map.
Link child tickets as sub-issues, or list them in the map body.
Use wayfinder:research, wayfinder:prototype, wayfinder:grilling,
or wayfinder:task for child types.

The next ticket is the first open child in map order with
no open blockers and no assignee. Claim it by assigning yourself.
Resolve it by commenting with the answer, closing it, and adding
a concise finding and link to the map's Decisions-so-far.
