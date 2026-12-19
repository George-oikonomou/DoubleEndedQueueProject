# Double-Ended Queue

Generic double-ended queue (deque) in Java, written from scratch on a circular array.

## Features
- Add, read and remove elements at both ends
- The array doubles when full, and halves when a removal leaves it a quarter full or less
- Iterators in both directions, which detect changes made during iteration
- Console menu to try it out

## Code
| File | Contents |
|---|---|
| `DeQueue.java` | Interface |
| `DoubleEndedQueue.java` | Implementation |
| `App.java` | Console menu |
| `DoubleEndedQueueTest.java` | JUnit tests |

## Run
Needs JDK 17 or newer and Maven.

```bash
mvn package
java -jar target/DoubleEndedQueueProject-1.0-SNAPSHOT.jar
```
`mvn package` also runs the tests, and GitHub Actions is set up to run them.

---
[Georgia Vrettakou](https://github.com/VreGeo) and [George Oikonomou](https://github.com/George-oikonomou). Built at Harokopio University of Athens.
