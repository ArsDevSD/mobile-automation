# Mobile Test Automation Execution Guide

This document describes how to execute the mobile automation test suite for Android and iOS platforms using Maven.

## Prerequisites

Before running the tests, ensure that:

* Java is installed and configured.
* Maven is installed and available in the system path.
* Required mobile devices/emulators/simulators are running.
* Appium server is started (for local execution).
* BrowserStack credentials are configured (for BrowserStack execution).

---

## Test Execution Commands

### 1. Run Android Smoke Tests on Local Environment

Executes only the test scenarios tagged with `@smoke` on a local Android device or emulator.

```bash
mvn clean test -Dplatform=android -DrunOn=local -Dtags=@smoke
```

**Parameters**

| Parameter | Value   | Description                         |
| --------- | ------- | ----------------------------------- |
| platform  | android | Executes tests on Android platform  |
| runOn     | local   | Runs tests on local device/emulator |
| tags      | @smoke  | Executes only smoke test scenarios  |

---

### 2. Run Complete iOS Test Suite on Local Environment

Executes all available iOS test scenarios on a local iOS simulator or physical device.

```bash
mvn clean test -Dplatform=ios -DrunOn=local
```

**Parameters**

| Parameter | Value | Description                          |
| --------- | ----- | ------------------------------------ |
| platform  | ios   | Executes tests on iOS platform       |
| runOn     | local | Runs tests on local simulator/device |

---

### 3. Run Android Tests on BrowserStack

Executes Android test scenarios on BrowserStack cloud devices.

```bash
mvn clean test -Dplatform=android -DrunOn=browserstack
```

**Parameters**

| Parameter | Value        | Description                              |
| --------- | ------------ | ---------------------------------------- |
| platform  | android      | Executes tests on Android platform       |
| runOn     | browserstack | Runs tests on BrowserStack cloud devices |

---

## Examples

Run Android smoke tests locally:

```bash
mvn clean test -Dplatform=android -DrunOn=local -Dtags=@smoke
```

Run all iOS tests locally:

```bash
mvn clean test -Dplatform=ios -DrunOn=local
```

Run Android tests on BrowserStack:

```bash
mvn clean test -Dplatform=android -DrunOn=browserstack
```

---

## Notes

* The `platform` parameter supports:

  * `android`
  * `ios`

* The `runOn` parameter supports:

  * `local`
  * `browserstack`

* The `tags` parameter is optional and can be used to execute specific tagged scenarios.

* Test reports are generated after execution and can be found in the project's report directory.
