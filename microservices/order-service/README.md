# LocalStack Setup with Podman for SQS and SNS Testing

## 1. Install Podman
- Download and install Podman from [podman.io](https://podman.io/getting-started/installation).
- Verify installation:
  ```sh
  podman --version
  ```

## 2. Pull LocalStack Image
```sh
podman pull localstack/localstack:latest
```

## 3. Run LocalStack Container
```sh
podman run -d --name localstack \
  -p 4566:4566 -p 4571:4571 \
  -e SERVICES=sqs,sns \
  -e DEBUG=1 \
  -e DOCKER_HOST=unix:///var/run/docker.sock \
  localstack/localstack:latest
```

## 4. Verify LocalStack is Running
```sh
podman ps
```

## 5. Create SQS Queue and SNS Topic (Optional)
Use AWS CLI (configured for LocalStack) or LocalStack Web UI:
```sh
aws --endpoint-url=http://localhost:4566 sqs create-queue --queue-name test-queue
aws --endpoint-url=http://localhost:4566 sns create-topic --name test-topic
```

# 6. Subscribe SQS queue to SNS topic
```shell
aws --endpoint-url=http://localhost:4566 sns subscribe --topic-arn arn:aws:sns:us-east-1:000000000000:test-topic --protocol sqs --notification-endpoint arn:aws:sqs:us-east-1:000000000000:order-queue
```

## 7. Configure Spring Boot to Use LocalStack
Add to your `application.yml`:
```yaml
Spring:
    cloud:
      aws:
        endpoint:
          sqs: http://localhost:4566
          sns: http://localhost:4566
        region:
          static: us-east-1
```

## 8. Test Integration
- Start your Spring Boot app.
- Interact with SQS/SNS using your application code.
- Use AWS CLI or LocalStack Web UI to verify messages and topics.

---
This setup allows you to test AWS SQS and SNS locally using LocalStack and Podman.