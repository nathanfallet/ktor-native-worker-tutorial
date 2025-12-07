# Ktor native worker tutorial

> ⚠️ This is a work in progress. Project and tutorials are not ready yet.

Here is the full project of my Ktor native worker tutorial.

## Run the project

To run the project, use the following command:

```bash
./gradlew jvmRun # For JVM (yeah we support it too, but it's not necessary)
./gradlew runDebugExecutableMacosArm64 # For macOS
./gradlew runDebugExecutableLinuxX64 # For Linux
./gradlew runDebugExecutableMingwX64 # For Windows (yeah we do too)
```

## Build the native executable

To build the native executable:

```bash
./gradlew build
```

Then you can find it in the `build/bin/{platform}/releaseExecutable/` folder.

## Try it out!

You can use `curl` to test the server: (replace `xxx` with your FCM token)

```bash
curl -X POST http://localhost:8080/api/notifications \
  -H "Content-Type: application/json" \
  -d '{"token": "xxx", "title": "Hello", "body": "This is a test notification"}'
```

You should get a `200` and the event will be sent to RabbitMQ
so that the worker will consume and send the notification via FCM.
