# Caustics Raytracer

A CPU ray tracer written from scratch in plain Java (no graphics libraries) that renders
an animated ocean scene: a sphere floating on Gerstner waves, with refraction,
reflections and photon-mapped caustics on the sea floor.

![Animated waves](media/waves.webp)

## Techniques

- **Recursive ray tracing.** Primary rays per pixel, recursive reflection and refraction
  rays (Snell's law, refractive index 1.5), closest-hit search over the scene objects.
- **Gerstner waves.** The water surface is a sum of four Gerstner waves with individual
  wavelength, direction and steepness, animated over time. It is tessellated into a
  400 × 400 triangle grid.
- **Accelerated water intersection.** Instead of testing every triangle, a ray is first
  intersected with the flat water plane; only grid cells within the maximum wave
  amplitude around that point are tested.
- **Photon-mapped caustics.** Photons are shot from the light through the wave surface,
  refracted, and stored where they hit the sea floor in a uniform grid. At shading time
  the photon density around a floor point brightens it, which produces the moving light
  patterns typical for shallow water.
- **Shading.** Diffuse and specular lighting per light source, blended with the
  reflected and refracted colors according to material properties.
- **Animation output.** Each frame is written as a JPEG; a JCodec-based video encoder
  (`VideoCreator`) is included as well.

![Close-up of reflections and caustic highlights](media/closeup.jpg)

## Build and run

Requirements: Java 8 or newer, `curl`.

```sh
./run.sh
```

The script downloads the only dependency, JCodec 0.2.3, from Maven Central (verified by
checksum), compiles the sources and renders 120 frames of 1000 × 1000 px into
`output/`. On a single core one frame takes roughly 30 seconds.

Resolution, recursion depth and scene size are set in `src/util/CONST.java`, the scene
in `src/world/World.java`. To turn the frames into a video:

```sh
ffmpeg -framerate 30 -pattern_type glob -i 'output/image*.jpg' -pix_fmt yuv420p waves.mp4
```

## Limitations

This was a learning project, so some things are deliberately simple:

- The photon pass uses a simplified light path: photons are refracted once at the
  surface and are not occluded by the sphere.
- Rendering is single-threaded and uses no bounding volume hierarchy.
