# Student Service Center

A Java console app for managing campus service requests. It uses four linked data structures built from scratch. Three hold waiting requests, and a stack records changes so the last one can be undone.

## Try it

Compile and run from the project folder with JDK 17.

```sh
javac -d out src/*.java
java -cp out StudentServiceCenter
```

| Menu | What you can do |
| --- | --- |
| 1–3 | Add, process or list normal requests in arrival order |
| 4–5 | Add or process a priority request |
| 6 | Add, remove or inspect requests at either end of the deque |
| 7–8 | Undo the last change or inspect it |
| 9–10 | View counts or exit |

The queues are independent. Choose which one to process. All data stays in memory for the current session.

## How undo preserves priority

Requests **102** and **103** both have priority 1. They go ahead of **101**, which has priority 3. A lower number means higher priority, and ties keep their arrival order.

```text
                    Next to serve
                         |
Add 101, 102, 103       102  ->  103  ->  101
Process 102             103  ->  101
Undo                    102  ->  103  ->  101
Process twice           101
```

A new request joins **after** others with the same priority. Undo puts a processed request **before** them, so 102 keeps its original place.

Replay [the sample input](example.txt) in PowerShell after compiling.

```powershell
Get-Content example.txt | java -cp out StudentServiceCenter
```

The processed IDs are **102, 102, 103**. The second 102 confirms that undo restored it. The final count is **one waiting request**.

## Implementation and complexity

[StudentServiceCenter.java](src/StudentServiceCenter.java) runs the menu. Each [operation](src/Operation.java) records the [request](src/ServiceRequest.java), queue, action and end used.

| Structure | Constant time · O(1) | Linear time · O(n) worst case |
| --- | --- | --- |
| [Normal queue](src/SimpleQueue.java) | Add at rear, process or restore at front | List requests or undo a rear insertion |
| [Priority queue](src/PriorityQueue.java) | Process or restore the first request | Insert in order or undo an arbitrary insertion |
| [Deque](src/Deque.java) | Add, remove or peek at either end | — |
| [History stack](src/Stack.java) | Push, pop or peek | — |

Here **n** is the number of requests in the affected queue. Popping history takes constant time, but reversing a change can require a scan. For example, the singly linked normal queue must find the node before the rear to undo an insertion.

With **w** waiting requests and **k** recorded changes, storage is **O(w + k)** for fixed-size request data. History retains processed requests so they can be restored.
