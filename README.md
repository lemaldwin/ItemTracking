
Pre-requisite:
 - Docker

## Steps to Run the application:
### 1. Create a copy of .env and enter your desired env vars values. Name the new file .env.local
### 2. Run docker compose to start db
  ```bash
    docker compose --env-file .env.local -f docker-compose-db.yaml up -d
  ```

### 3. Run docker compose to start application
  ```bash
    docker compose --env-file .env.local -f docker-compose.yaml up -d
  ```



### To Destroy Objects:
  ```bash
    docker compose --env-file .env.local -f docker-compose.yaml down
  ```
  ```bash
    docker compose --env-file .env.local -f docker-compose-db.yaml down
  ```
  
