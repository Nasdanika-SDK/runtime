---
name: nasdanika-meta
description: Write, review and change business vocabularies and domain models in Nasdanika Meta's text syntax (.nmeta files), with every term documented, and validate them with the build. Use when the user works on a .nmeta file; asks for a vocabulary, a glossary, business terminology, a data dictionary or a domain model; or wants terms from a glossary, a spreadsheet extract, a document or meeting notes turned into a model.
---

# Nasdanika Meta vocabularies

Meta is a language-neutral type system. A `.nmeta` file is one package of terms: classes,
their attributes and references, enumerations and data types, each with a Markdown definition.
The same file is read by developers in a pull request, and by business owners as a generated
glossary. Write it for both audiences: precise structure, plain-language definitions.

## Workflow

1. **Find the project.** A vocabulary project has `.nmeta` files under `src/main/meta` and a
   build that validates them (`mvn -q test`). If there is none and the user wants one, copy
   `assets/vocabulary-project/` into the place they choose and tell them what was created.
2. **Read an example before writing.** `examples/bank.nmeta` is the reference for style:
   imports, data types, enumerations, documented classes and features, keys and opposites.
   `examples/party.nmeta` is a package another team owns, imported by its id.
   `examples/library.nmeta` is a small vocabulary. For the full syntax, read
   `references/syntax.md`.
3. **Ask for what you cannot infer**: the package's id, a URI (it identifies the
   vocabulary, so it belongs to the organization, never invented under someone else's domain),
   and which terms other teams already own and publish.
4. **Draft.** One package per file. Declare every type you use; order does not matter.
5. **Validate and fix until there are no errors.** Run `mvn -q test` in the project. Problems
   are printed one per line:

   ```text
   src/main/meta/bank.nmeta:70:5: error: Unknown type Custmer
   src/main/meta/bank.nmeta:71:28: warning: Unknown dimension province, so @occupancy.Occupancy stays an annotation
   ```

   Fix every error at its line and column, then run again. Report warnings to the user rather
   than silencing them: a facet with a name that nothing declares is a typo, or something that
   the user still has to declare. A run without errors also writes a glossary for each file,
   `target/glossary/<file>.md`. It is generated: change the `.nmeta` file, not the glossary.
6. **Review** against the conventions below, and summarize what changed in terms of the business:
   terms added, renamed or redefined, and anything you were unsure of.
7. **Read the rules back.** The people who own the words can judge the definitions as prose, but
   the rules are in the structure, and you often guessed them, because sources rarely say whether
   an account can have no holder. After every draft or change, say them without the notation, as
   in "Read the rules back" below, the guessed ones first, and ask about those. The validator
   cannot check any of this. Point the user to the glossary, whose Rule column states the same
   rules, so that they can check the whole vocabulary. Change the file for what they correct, and
   validate again.

If there is no build and no Maven, still write valid syntax by following the examples, say that
the file has not been validated and that there is no glossary, and read the rules back all the
same.

## Read the rules back

One plain statement for each relationship and each required or identifying attribute, in the
words of the business, with the question it raises when you guessed it. Do not show the notation
unless the user asks for it.

| In the file | Read back as |
|---|---|
| `refers Customer[+] holders` in `Account` | An account has at least one holder. I guessed this: can an account ever have none? |
| `contains Statement[*] statements` in `Account` | A statement is part of its account, and does not exist without it. Do you keep statements after an account is closed? |
| `refers Product[1] product` in `Account` | An account has exactly one product, and products exist without accounts. Can an account move to another product? |
| `CurrencyCode[1] currency` in `Account` | An account is in exactly one currency. Is there a multi-currency account? |
| `id string[1] accountNumber` in `Account` | The account number identifies the account. Is a number ever reused? |

Say so when your sources use two words for one thing, or one word for two, and which you chose.

## Conventions

- **Every class, data type, enumeration and feature has a documentation comment**, `/** ... */`,
  placed before the element and before its annotations. Define the term for a business reader:
  what it is and what it means here, starting with one sentence that could stand alone in a
  glossary. Not how it is stored, not "the X of the Y".
- **Names.** Classes, data types and enumerations: `UpperCamelCase`, singular (`Account`, not
  `Accounts`). Features and operations: `lowerCamelCase`; plural for many-valued features
  (`accounts`). Enumeration literals: `UPPER_SNAKE_CASE`, with `as "wire-value"` when systems
  exchange a different spelling.
- **Multiplicity says the business rule.** Required is `[1]`, at least one is `[+]`, any number
  is `[*]`; no multiplicity means optional and single-valued.
- **Identity.** Mark the attribute that identifies an entity with `id`. For a contained list,
  name the attribute that identifies an item within it with `keys`.
- **`contains` versus `refers`.** `contains` means the target is part of this object and does
  not exist without it (an account's statements). `refers` points to something with a life of
  its own (an account's product, its holders).
- **Pair two-way relationships** with `opposite` on both ends.
- **Money and identifiers are data types, not numbers.** Declare `type Amount as string wraps
  java.math.BigDecimal` so that no projection turns money into floating point. Codes and
  numbers that are not quantities (account numbers, postal codes) are `string`.
- **Stay language-neutral.** Use Meta's primitive kinds (`string`, `number`, `boolean`,
  `date`, `dateTime`, ...). Source-language types appear only after `wraps`, as provenance.
- **Do not copy terms another team owns.** Import their package by its id and refer to
  `alias.Name`. If their package is not available, the reference is kept unresolved and the
  file still validates.
- **Derived values** are `derived readonly`. Operations are signatures only: Meta has no bodies.
- **Facets** (`@occupancy.Occupancy { ... }`, `@role.Role { ... }`) record ownership,
  jurisdiction and similar data about an element. Add them only when the user asks, and never
  guess who an owner is.

## Syntax at a glance

```nmeta
/** Documentation of the package, Markdown. */
package bank id "https://example.org/vocabulary/bank" prefix "bank" version "1.0.0"

import "https://example.org/vocabulary/party" as party       // party.Party is a class there
annotation "urn:org.nasdanika" as Nasdanika                  // then @Nasdanika(icon = "bi-bank")

/** An amount in its account's currency. */
type Amount as string wraps java.math.BigDecimal

/** The kind of product. */
enum ProductCategory { CHECKING, SAVINGS, CREDIT_CARD as "credit-card" }

/** A party the bank has a relationship with. */
class Customer {
    /** Who the customer is, as the party vocabulary defines it. */
    refers party.Party[1] party

    /** The accounts the customer holds. */
    refers Account[*] accounts opposite holders
}

/** A movement of money posted to an account. */
class Transaction {
    /** Identifies the transaction within its account. */
    id string[1] transactionId
}

/** An arrangement through which money moves. */
@Nasdanika(icon = "bi-bank")
class Account {
    /** Identifies the account. */
    id string[1] accountNumber

    /** The customers who own the account. */
    refers Customer[+] holders opposite accounts

    /** Every transaction posted to the account. */
    contains Transaction[*] transactions keys transactionId

    /** The language of the contract. */
    string contractLanguage = "fr"

    /** The sum of posted transactions. */
    derived readonly Amount balance

    /** The balance at the end of a day. */
    op Amount balanceAt(date day)

    /** The product category. */
    ProductCategory[1] category
}
```

`//` comments are ignored and are not kept when a file is written back; only `/** */`
documentation is part of the model.

## Pitfalls

- A documentation comment must come immediately before the element, before its annotations.
  Elsewhere it is ignored silently.
- Every type must be declared in the file, imported, or a primitive kind. There are no
  predefined classes: `throws Error` needs a declared `Error`.
- Strings are quoted, including default values of enumeration type (`Status status = "DRAFT"`).
  Numbers and `true`/`false` are not.
- The multiplicity follows the type, not the name: `Account[*] accounts`.
- `id` is for attributes only; `opposite` and `keys` are for references only.
- Only the last parameter of an operation can be variadic (`string... codes`).
- Keywords such as `type`, `version` and `id` can be feature names. A type name that is a keyword
  is escaped with `^`, as in `class ^Package`.
