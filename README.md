# Software Development Course Labs

Java coursework for Labs 2–9. Requires **JDK 17**.

| Folder | Topics |
| --- | --- |
| `Lab2-Java` | Basic Java exercises and arrays |
| `Lab3-Java` | Arrays, matrices, and classes |
| `Lab4-Java` | Inheritance, records, and strings |
| `Lab5-Java` | Composition, inheritance, and shopping carts |
| `Lab6-Java` | ArrayList, LinkedList, stacks, and queues |
| `Lab7-Java` | Interfaces and linked data structures |
| `Lab8-Java` | Generics, lambdas, and collections |
| `Lab9-Java` | JDBC, MySQL orders, and transactions |

## Run

Open the repository in IntelliJ IDEA, select JDK 17, let the Gradle projects
sync, and run the exercise's `main` method.

For Lab 8, you can also run from the repository root:

```bash
bash Lab8-Java/run.sh exercise1
```

Use `exercise1` through `exercise5`, or one of these collections challenges:
`collections.cardgame`, `collections.setoperations`, `collections.theatre`,
`collections.adventure`, or `collections.inventory`.

For Lab 9, follow [the database setup instructions](Lab9-Java/README.md), then run
`bash Lab9-Java/run.sh` and choose insert or delete from the menu.

Assignment PDFs are kept in the lab folders. Generated `out/` folders are ignored
by Git.

The configured pre-push hook syncs Labs 2, 4, and 6 to their fork remotes before
pushing to `origin/main`.
