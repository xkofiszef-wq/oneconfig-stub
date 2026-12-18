# oneconfig-stub (unofficial)

Experimental. A tiny stand-in for the few OneConfig classes that [Polydium](https://modrinth.com/mod/polydium) calls, so Polydium can start without the real OneConfig and its GUI.

This is an independent, clean implementation of those class and method signatures (about 80 lines). It contains no code from OneConfig or Polydium, and it is **not affiliated with or endorsed by Polyfrost**. OneConfig and Polydium belong to Polyfrost and have their own licenses. This repository does not include or distribute either of them.

## What you need

- Polydium, which you get yourself from its own page (this mod depends on it)
- Fabric Loader 0.16 or newer, Fabric API, Fabric Language Kotlin
- Do not install the real OneConfig next to this: the mod declares that it breaks with it

## Limits

- Polydium's settings cannot be changed (no menu, no settings file). What Polydium turns on by default works.
- A new Polydium version may call other OneConfig classes. Then the game crashes with `NoClassDefFoundError` or `NoSuchMethodError`.
- Checked with Polydium 1.4.25 on Minecraft 1.21.11. On 26.x it starts, but Polydium itself crashed on one machine with `VK_ERROR_DEVICE_LOST`.

## Build

```
bash build.sh
```

Plain `javac` and `jar`, no Gradle. Edit the JDK path in `build.sh` first. The jar ends up in `build/oneconfig-stub.jar`.

## License

MIT, see `LICENSE`. Polydium is under the PolyForm Shield License: read it before you use it.
