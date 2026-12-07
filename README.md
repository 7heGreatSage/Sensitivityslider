# Precise Sensitivity (Fabric 1.21.11)

A lightweight client-side Minecraft Fabric mod that updates the Mouse Sensitivity slider to display and snap to **0.1% decimal increments** (e.g., `10.1%`, `50.4%`, `100.0%`, up to `200.0%`) instead of whole numbers.

## Features
- **0.1% Decimal Precision**: Displays sensitivity as `10.1%`, `10.2%`, etc., and snaps slider values cleanly to `0.1%` steps.
- **Arrow Key Fine Control**: Click/focus the sensitivity slider in **Options -> Controls -> Mouse Settings** and use:
  - **Left / Right Arrow**: Adjust by `0.1%`
  - **Shift + Left / Right Arrow**: Adjust by `1.0%`
- **No Fabric API Required**: Only requires Fabric Loader (`>=0.18.0`) and Java 21.

## How to Build the `.jar`
1. Install **Java 21** (JDK 21) and **Gradle** (or open this folder in **IntelliJ IDEA**, which downloads Gradle automatically).
2. Extract this zip folder and open a terminal inside the project directory.
3. Run:
   ```bash
   gradle build
   ```
4. Grab the compiled mod from `build/libs/precise-sensitivity-1.0.0.jar` (not the `-sources.jar`).
5. Drop it into your `.minecraft/mods` folder and launch Minecraft 1.21.11 with Fabric.
