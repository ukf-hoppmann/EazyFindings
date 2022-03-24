docker compose -f docker/docker-compose_dev_mssql.yml down

docker volume rm eazydb_ms
docker volume create eazydb_ms

docker compose -f docker/docker-compose_dev_mssql.yml up --build

#docker compose -f docker/docker-compose_dev.yml up
