\# SplitLedger



A REST API for splitting shared expenses within a group, built with Java and Spring Boot.



> \*\*Status: in progress.\*\* Users, groups, group members and equal-split calculation work. Recording expenses and tracking who owes whom are not built yet.



\## Features



\- Create users, with unique email addresses

\- Create groups and fetch them by ID

\- Add members to a group and list them

\- Split an amount equally without losing money to rounding

\- Clear error responses for missing records and duplicates



\## Tech Stack



Java 21, Spring Boot 4, Spring Data JPA (Hibernate), MySQL, Maven, JUnit



\## How It Is Organised



```

Request -> Controller -> Service -> Repository -> MySQL

```



| Package | Responsibility |

|---|---|

| `controller` | Receives HTTP requests |

| `service` | Application rules, such as "a user can join a group only once" |

| `repository` | Database access |

| `entity` | Classes mapped to database tables |

| `dto` | Shapes of request and response data |

| `logic` | Split calculation in plain Java |

| `exception` | Custom errors and a global handler |



\## API Endpoints



| Method | Endpoint | Description |

|---|---|---|

| POST | `/users` | Create a user |

| POST | `/groups` | Create a group |

| GET | `/groups/{id}` | Get a group |

| POST | `/groups/{groupId}/members` | Add a user to a group |

| GET | `/groups/{groupId}/members` | List a group's members |

| GET | `/split?total=\&people=` | Split an amount (in paise) equally |



\### Examples



Create a user:



```http

POST /users

Content-Type: application/json



{ "name": "Asha", "email": "asha@example.com" }

```



Add that user to a group:



```http

POST /groups/1/members

Content-Type: application/json



{ "userId": 1 }

```



Split ₹100 among 3 people:



```http

GET /split?total=10000\&people=3

```



```json

\[3334, 3333, 3333]

```



\## Design Decision: Money in Paise



Amounts are stored as whole numbers of paise (₹100 = `10000`), which avoids floating-point rounding errors. When an amount does not divide evenly, the leftover paise go one each to the first people in the list, so the shares always add up to the total.



\## Errors



| Status | When |

|---|---|

| 400 | Invalid split input, or the user is already in the group |

| 404 | Group or user not found |

| 409 | Email already exists |



```json

{ "error": "Group not found: 9" }

```



\## Run Locally



\*\*You need:\*\* Java 21 and MySQL.



1\. Clone the repository:



&#x20;  ```bash

&#x20;  git clone https://github.com/pranayareddy07/SplitLedger.git

&#x20;  cd SplitLedger/splitledger

&#x20;  ```



2\. Create the database:



&#x20;  ```sql

&#x20;  CREATE DATABASE splitledger;

&#x20;  ```



3\. Set your MySQL password as an environment variable. The app connects as `root`.



&#x20;  ```powershell

&#x20;  # Windows PowerShell

&#x20;  $env:DB\_PASSWORD="your\_password"

&#x20;  ```



&#x20;  ```bash

&#x20;  # macOS / Linux

&#x20;  export DB\_PASSWORD="your\_password"

&#x20;  ```



4\. Start the app:



&#x20;  ```bash

&#x20;  ./mvnw spring-boot:run

&#x20;  ```



The API runs at `http://localhost:8080`.



\## Tests



```bash

./mvnw test

```



The split logic is covered by unit tests in `SplitCalculatorTest`. The full test run also starts the application, so MySQL must be running and `DB\_PASSWORD` set.



\## Next Steps



\- Record expenses in a group

\- Calculate each member's balance

\- Add login with JWT

