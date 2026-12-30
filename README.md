<img src="screenshots/icon-512.png" width="96" alt="">

# Abacus

A calculator with scientific and programmer modes, a graph, a unit and currency converter and a date calculator, with big plain keys. For the [Mudita Kompakt](https://mudita.com/products/kompakt/) and other E Ink devices with Android 12 or later.

| | | | |
|---|---|---|---|
| ![The calculator](screenshots/1-calculate.png) | ![A function on the graph](screenshots/2-graph.png) | ![Converting a length](screenshots/3-convert.png) | ![Time between two days](screenshots/4-dates.png) |

## Features

- **Calculate:** type a whole sum and see the answer as you go, with fractions where simple.
- **Scientific:** trigonometry, logs, powers, roots and factorials.
- **Programmer:** HEX, DEC, OCT and BIN at once, with bit operations.
- **Graph:** up to three functions, with roots, peaks, crossings and a table.
- **Convert:** 24 kinds of unit, currency included.
- **Dates:** the time between two days, or the day so long from another.
- **Tape:** your last hundred sums, ready to use again.

Everything it does, in detail: [the guide](docs/GUIDE.md).

## Good to know

- Exchange rates are only as new as the app, and are not what a bank or card will charge.

## Install

Download [soroban.apk](https://github.com/wanderwildwood/soroban/releases/latest/download/soroban.apk) and open it on the phone. For updates, use [InkWell](https://github.com/kongeskog/inkwell) or [Obtainium](https://github.com/ImranR98/Obtainium).

## Privacy

No internet permission and no permissions to ask for. No account, no ads and no tracking. Exchange rates come inside the app. The full list is in the [privacy policy](PRIVACY.md).

## Building

```
./gradlew assembleRelease
```

Without a signing key of your own in `signing/`, the APK comes out unsigned.

## Credits and license

A fork of [Unitto](https://github.com/sadellie/unitto) by Elshan Agaev (GPL-3.0-or-later), whose calculator engine, units, conversions and tests these are. Exchange rates are from [Fawaz Ahmed's currency API](https://github.com/fawazahmed0/exchange-api). More math by [big-math](https://github.com/eobermuhlner/big-math) (MIT). Icons are [Material Symbols](https://fonts.google.com/icons) (Apache 2.0). Interface with Mudita's [MMD](https://github.com/mudita/MMD).

[GPL-3.0-only](LICENSE) for what is written here; Unitto's own files stay GPL-3.0-or-later. Questions and ideas: [Discord](https://discord.gg/UMW8yJg7dQ).
