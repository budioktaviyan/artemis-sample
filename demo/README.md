# Transfer Demo

A small Android app with the same transfer screen built twice: once in XML and once in Jetpack Compose. The switch on the Debug Tools screen picks which one opens. All data is fake.

## Run it

1. Open this folder (`demo/`) in Android Studio and let Gradle sync.
2. Start an emulator and run `app`.
3. Open this folder in Antigravity, with the Artemis MCP server on.

## Prompt for Antigravity (with Artemis over MCP)

```text
Compare the XML and Jetpack Compose versions of the Transfer screen in the app com.example.transferdemo. Use the Artemis MCP tools on the running emulator.

1. Call mobile_run_task with model "Flash" and this task: "Open the Transfer Demo app. On the Debug Tools screen, make sure the switch 'Use Jetpack Compose for Transfer' is off, then tap 'Open Transfer'. Stop when the Transfer screen is visible. Do not type anything."
2. When it finishes, call mobile_get_device_state with view_type "screenshot". Copy the image to /tmp/transfer_xml.jpg right away, because the next screenshot overwrites it. Then call it again with view_type "hierarchy" and keep the result.
3. Call mobile_run_task with model "Flash" and this task: "Go back to the Debug Tools screen, turn the switch 'Use Jetpack Compose for Transfer' on, then tap 'Open Transfer'. Stop when the Transfer screen is visible. Do not type anything."
4. Repeat step 2 for this screen, and copy the image to /tmp/transfer_compose.jpg.
5. Open both images and compare them from top to bottom: text, position, spacing, color and shape. Use the two hierarchy results to check positions.
6. Show the differences in a table with three columns: component, XML, Jetpack Compose. Use one row per difference and at most 12 words per cell, without coordinates. Put the Transfer amount label and its input in one row. Leave out the status bar and any position shift smaller than 3 dp.

Use only the screenshots and the hierarchy results. Do not read the source code and do not change any code.
```

## Prompt for Artemis on its own (web console)

```text
Open the Transfer Demo app (com.example.transferdemo) and compare two versions of its Transfer screen. Do not type anything into the app.

1. On the Debug Tools screen, make sure the switch "Use Jetpack Compose for Transfer" is off, then tap "Open Transfer". This is the XML version.
2. Before you leave this screen, describe it from top to bottom: every line of text, the space between sections, and the shape and color of every box and button.
3. Go back, turn the switch on, then tap "Open Transfer". This is the Jetpack Compose version. Describe it in the same way.
4. Finish with a list of every visible difference between the two versions. For each one, name the component, how it looks in XML and how it looks in Jetpack Compose.
```
