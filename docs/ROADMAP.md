# VeloBlur development roadmap

## Milestone 1 — Project foundation
- [x] Clean Fabric 26.2 project layout
- [x] Java 25 toolchain
- [x] Client-only mod entrypoint
- [ ] Compile and launch test

## Milestone 2 — Settings
- [ ] Persistent JSON config
- [ ] 0–100% blur setting
- [ ] `/imotionblur <percentage>`
- [ ] In-game settings screen

## Milestone 3 — Clean PvP visuals
- [ ] Particle categories and toggles
- [ ] Suppress selected block particles
- [ ] Suppress selected explosion particles
- [ ] Preserve important hit/damage feedback

## Milestone 4 — Temporal frame blending
- [ ] Inspect the exact 26.2 Blaze3D GPU API
- [ ] Allocate history textures through supported GPU abstractions
- [ ] Blend current and previous frames
- [ ] Reset history on resize, world changes and resource reload
- [ ] Skip all work at 0%
- [ ] Keep HUD/crosshair sharp
- [ ] Test OpenGL and Vulkan independently

## Performance principles
- No per-frame object allocation in the render path.
- No history texture updates when blur is disabled.
- No raw OpenGL calls.
- Keep render work on the render thread.
- Measure frame time before and after each feature.
