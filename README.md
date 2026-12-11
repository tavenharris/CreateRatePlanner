# Create: Rate Planner

A client-focused utility mod for **Create 6.0** on **Minecraft 1.21.1 (NeoForge)** that adds live **Engineer's Goggles** throughput readouts and an interactive in-game **Production Rate Planner** GUI, with optional **JEI** and **CreateResourceNode** integration.

## Features

### 1. Engineer's Goggles Live Throughput Readouts
While wearing Create's Engineer's Goggles, looking at belts, logistics blocks, or processing machines appends live rate information to the hover tooltip:

- **Mechanical Belts**: Displays maximum capacity (`stacks/min` at the current RPM), current belt saturation (`0%–100%` and `occupied/length` slots) with color-coded load indicators, and a warning when load reaches `>= 85%`.
- **Belt Tunnels**: Displays the number of output lanes and estimated `stacks/min` split per lane from the belt underneath.
- **Funnels**: Displays current mode (`Extracting` or `Inserting`) plus the underlying belt's throughput readout.
- **Processing Machines**: Displays live RPM-scaled throughput (`items/min` or `ops/min`) for:
  - Millstone
  - Mechanical Press
  - Mechanical Mixer
  - Crushing Wheels
  - Mechanical Saw
  - Encased Fan (`8.0 ops/min`, up to 16 items/op)

### 2. Production Rate Planner GUI
Press **`P`** (configurable under **Controls → Create: Rate Planner**) to open the interactive rate planner:

- **Hover-to-Plan**: Press **`P`** while hovering over any item in an inventory container or JEI's ingredient/bookmark overlay to open the planner pre-selected for that item.
- **Target Rate & Shaft RPM**: Enter any target output rate (`items/min`) or pick quick presets (`15`, `30`, `60`, `120`), and switch shaft RPM presets (`16`, `32`, `64`, `128`, `256`).
- **Multi-Step Recipe Chain Solver**: Recursively breaks down items into a full production tree (up to 8 levels deep with cycle protection), reporting for each step:
  - Required output rate (`/min`)
  - Machine type and integer machine count
  - Stress Units (`SU`) required at the selected RPM
  - Minimum belt RPM needed for that step's throughput
- **Recipe Alternative Cycling**: Steps with multiple recipes display a `1/N` button to cycle between alternative machines/recipes (Create processing recipes are prioritized over generic crafting).
- **Plan Summary**: Totals the required machines, total Stress Units (`SU @ RPM`), and aggregated raw inputs per minute.

Supported recipe types include Create Milling, Crushing, Pressing, Compacting, Mixing, Cutting, Splashing, Haunting, Deploying, Filling, Mechanical Crafting, as well as vanilla Smoking, Blasting, and Crafting.

### 3. Optional Integrations
- **JEI (`jei`)**:
  - Hover over an item in JEI and press **`P`** to open the planner for that item.
  - Click any step row inside the Production Rate Planner to open JEI's recipe view for that item.
- **CreateResourceNode (`createresourcenode`)**:
  - Automatically indexes Mechanical Drill extraction recipes for resource nodes (`iron_node`, `copper_node`, `zinc_node`, `gold_node`, `coal_node`, `redstone_node`, `lapis_node`, `emerald_node`, `quartz_node`) using CreateResourceNode's configured hardness and drop counts.

## Requirements

- **Minecraft**: `1.21.1`
- **NeoForge**: `21.1.219` (`[21,)`)
- **Create**: `6.0.9+` (`[6.0.9,6.1.0)`)
- **Java**: `21`
- **Optional**: JEI (`19.21.0.247`), CreateResourceNode

## Building & Testing

```bash
# Run unit tests
./gradlew test

# Build mod JAR (outputs to build/libs/createrateplanner-0.1.0.jar)
./gradlew build

# Launch Minecraft client for development
./gradlew runClient

# Launch dedicated server for development
./gradlew runServer
```

## Project Layout

```text
src/
├── main/
│   ├── java/com/example/createrateplanner/
│   │   ├── CreateRatePlanner.java                  # Mod entrypoint & resource helper
│   │   ├── client/
│   │   │   ├── ModKeyMappings.java                 # Keybind (P) & JEI/slot hover trigger
│   │   │   └── ProductionPlannerScreen.java        # In-game rate planner GUI
│   │   ├── compat/
│   │   │   ├── JeiCompat.java                      # Safe optional JEI wrapper
│   │   │   └── RatePlannerJeiPlugin.java           # JEI hover & recipe lookup plugin
│   │   ├── goggles/
│   │   │   ├── GoggleThroughputHelper.java         # Tooltip formatting for belts & machines
│   │   │   ├── RecipeChainSolver.java              # Recursive rate/machine/SU chain solver
│   │   │   ├── ResourceNodeCompat.java             # Optional CreateResourceNode drill rates
│   │   │   └── ThroughputCalculator.java           # Pure RPM & belt rate math
│   │   └── mixin/
│   │       └── GoggleOverlayRendererMixin.java     # Hooks Create's GoggleOverlayRenderer
│   ├── resources/
│   │   ├── assets/createrateplanner/lang/en_us.json
│   │   └── createrateplanner.mixins.json
│   └── templates/META-INF/neoforge.mods.toml
└── test/
    └── java/com/example/createrateplanner/goggles/
        ├── RecipeChainSolverTest.java
        └── ThroughputCalculatorTest.java
```

## License

This project is licensed under the [MIT License](LICENSE).
