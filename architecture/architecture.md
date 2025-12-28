                           +-----------------------+
                           |     Eureka Server     |
                           |   (Service Registry)  |
                           |     Port: 8761        |
                           +-----------+-----------+
                                       |
                     ------------------------------------------------
                     |                      |                      |
                     |                      |                      |
          +----------v----------+   +--------v---------+   +--------v---------+
          |   Account-Service   |   | Transaction Svc  |   | Notification Svc |
          |  Ports: 8081        |   | Port: 8082       |   | Port: 8083       |
          |  CRUD Accounts      |   | Deposits,        |   | Sends mock        |
          |  Mongo: accounts_db |   | Withdraw, Transfer|  | notifications     |
          +----------+----------+   +---------+---------+   +--------+---------+
                     |                        |                       |
                     |                        |                       |
                     --------------------------                       |
                                |                                      |
                               +v--------------------------------------+
                               |
                     +---------+----------+
                     |     API Gateway    |
                     |   Port: 8080       |
                     |   Routes to all    |
                     |   services         |
                     +---------+----------+
                               |
                               |
                        +------v-------+
                        |   Clients    |
                        | Postman UI   |
                        | Browser etc  |
                        +--------------+
