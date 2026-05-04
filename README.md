# Modern MMO PM
<img src="https://raw.githubusercontent.com/Necrotress/Modern-MMO-PM/main/src/main/resources/ico/mmmopm.png" width="75" alt="Icon Preview">

A modern, MMO-style private-messaging panel.
Replaces the cramped vanilla PM widget with a draggable, resizable overlay that
gives every conversation its own tab, plus a friends roster with world flags,
best-friend pinning, and a hotkey-friendly minimize/maximize bar.

## Screenshots
![Side1 Preview](https://raw.githubusercontent.com/Necrotress/Modern-MMO-PM/main/src/main/resources/ico/Side1.png)
![Side2 Preview](https://raw.githubusercontent.com/Necrotress/Modern-MMO-PM/main/src/main/resources/ico/Side2.png)
![Side3 Preview](https://raw.githubusercontent.com/Necrotress/Modern-MMO-PM/main/src/main/resources/ico/Side3.png)


## Features

- **Per-friend conversation tabs** with unread badges, flash highlights, and
drag-to-scroll when you have more tabs than fit on screen.
- **Friends roster panel** showing online status, world number, server region
flag (US East / US West / GB / AU / DE / BR), and same-world highlighting in
green.
- **Best friends** - pin friends with the star button to the top of the roster.
Online best friends sit at the top of the online group, offline ones at the
top of the offline group. Persists per account via the standard RuneLite
config.
- **Streamer mode** - hides world numbers (`???`), flags, and same-world
highlighting; shuffles the non-best-friend ordering so viewers cannot infer
your world from the panel.
- **Account-type badges** - Ironman, HCIM, UIM, GIM, HCGIM, and Unranked GIM
badges are shown next to the friend's name in the conversation header.
- **Emoji shortcodes** - type `:D`, `<3`, `(Y)`, etc. and the panel renders the
Unicode glyph, scaled to match the chat font size and clipped inside the
message bubble.
- **Customizable look** - chatbox / sender / receiver bubble colors and
opacities, font family, font size, text outline, and tab placement
(top / bottom / left / right).
- **Mouse-wheel scrolling** (opt-in) - scroll wheel scrolls the active chat
history or the friends roster when hovering over them.
- **Configurable minimize hotkey** - bind any key combination to collapse or
expand the panel without leaving the game.

## Configuration


| Setting                     | Notes                                                          |
| --------------------------- | -------------------------------------------------------------- |
| Toggle PM panel hotkey      | Collapse / expand the overlay.                                 |
| Mouse wheel panel scroll    | Scroll the active chat or friends list with the wheel.         |
| Expand panel on outgoing PM | Auto-open the panel when *you* send a PM.                      |
| Tab location                | top / bottom / left / right.                                   |
| Minimize button location    | Position of the minimize / expand button.                      |
| Streamer mode               | Hide world / region info and shuffle non-best-friend ordering. |
| Show timestamps             | Render `HH:mm` inside each bubble.                             |
| Show unread badge           | Red badge with unread count.                                   |
| Enable emojis               | Replace shortcodes with Unicode emojis.                        |


## License

Licensed under the [BSD 2-Clause License](LICENSE).
