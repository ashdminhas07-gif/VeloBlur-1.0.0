# VeloBlur

A client-side Fabric mod project for Minecraft 26.2.

## Project status

This is a clean, minimal starter project with verified 26.2-era toolchain versions. It intentionally starts with a tiny entrypoint instead of unverified rendering mixins or GUI code.

Planned features:
- Frame-blending motion blur, adjustable from 0% to 100%.
- `/imotionblur <percentage>` command and an in-game settings screen.
- Configurable reduction of block and explosion particles.
- PvP-friendly visuals and FPS-conscious rendering.
- OpenGL and Vulkan compatibility through Minecraft's Blaze3D abstraction.

**Motion blur is not implemented in this starter.** Temporal frame blending needs a version-specific GPU pipeline and history-texture lifecycle. It must be implemented and tested rather than represented by a fake overlay. The first build milestone is a clean compile of this starter.

## Toolchain

- Minecraft 26.2
- Java 25
- Fabric Loader 0.20.1
- Fabric API 0.161.1+26.2
- Fabric Loom 1.19.7

## Build

Use Java 25 and Gradle 9.8 or newer compatible with Loom 1.19. From the project root:

```bash
gradle build
```

The resulting mod jar will be in `build/libs/`.

## Important rendering rule

Minecraft 26.2 supports an experimental Vulkan backend alongside OpenGL. Rendering code must use Blaze3D abstractions and must not call raw OpenGL functions directly.
