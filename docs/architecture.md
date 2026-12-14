# Architecture

The local Android host owns input, physics, collision masks, level generation and the game loop. It calls Java extensions under `scoring/` in the `com.onesoldier.mygame` package. The directory name predates the graphics work.

## State and persistence

| Component | Lifetime | Responsibility |
| --- | --- | --- |
| RunScore | Run | Accumulates points from aircraft events. Wave callbacks preserve the total. |
| LocalScore | Run and device | Reads and writes `local_points/best_<difficulty>` through SharedPreferences. Caches bitmap labels until the score changes. |
| Vitality | Run | Holds health, rescue reserve, damage feedback and timed smoke areas. The host supplies simulation ticks. |
| LifeDisplay | Frame | Draws the percentage and excess health separately. |
| Landscapes | Process and device | Persists the selected theme in `landscape/theme`. Random selects a different map when a run begins. |

## Rendering order

1. Landscapes loads the atlas and lunar image from the host. DisplayScale sharpens mutable images once at load.
2. A cached scene combines the theme, horizon gradient, offset terrain silhouette and tinted foreground. A new size, map or terrain generation invalidates the scene. The collision bitmap remains unchanged.
3. Fleet draws themed aircraft. LocalScore and LifeDisplay render their respective indicators.
4. On menu screens, HomeIcons generates tiles at the resource density. The host caches them and retains its input rectangles. TitleScreen handles the startup transition.

The renderer assumes serialized drawing on the host render thread. Shared paints and cached bitmaps should stay on that thread. The Android SDK supplies compile-time types only. Real resources and device behavior require an integrated build.

## Controls guide

The host supplies the layout, four touch lessons, the survival page and Android string resources. ControlsGuide displays one sampled screenshot at a time, scales touch markers with the screenshot and resets the reading position on page changes. Keep the original 20:9 frame when replacing a diagram and check marker placement against the new capture. The separate gamepad view uses text labels.
