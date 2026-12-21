# Library {uri="https://example.org/library"}

What we mean by the words we use about books and the people who write them.
How long a book is lent for is in the [lending rules](rules.md).

## Book

A work that we lend. We may have many copies of one book.

| Property | Type              | Meaning                |
|----------|-------------------|------------------------|
| title    | text              | The title on the cover |
| pages    | number            | How many pages it has  |
| author   | [Author](#author) | Who wrote it           |

::: {.open-question owner=librarian}

Is an audio book a book? It has minutes, and no pages.

:::

### An example

```yaml
title: Dune
pages: 412
```

## Author

A person who wrote at least one book in our catalog.

| Property | Type   | Meaning               |
|----------|--------|-----------------------|
| name     | text   | The name on the cover |
| born     | number | The year of birth     |
