# Design

This page records the design rules and tokens that apply to every screen. The app is built on
[Material Design 3](https://m3.material.io/) (Jetpack Compose `androidx.compose.material3`): it
supplies the component set, the token roles and the accessibility behavior. The rules below decide
how those defaults look. Where a Material default conflicts with a rule, the rule wins, and the
conflict is listed under [Deviations from Material 3](#deviations-from-material-3).

All sizes are dp; the artboards call them px.

## Rules

- Color only where it makes content readable: feed, hints and item names in notifications.
  Settings, navigation and slot selection stay neutral gray.
- No horizontal scrolling. Filters are segmented controls, dropdowns or a bottom sheet.
- Nothing may shift when switching views or filters: use fixed grids.
- Feed rows always have a 4 px gap, highlighted rows included.
- No typical AI look: no pills, badges, status dots, outlined cards or gradients. Lists use divider
  lines. Status is plain text; color only for problems. The one outline is the panel that reports a
  failed connection, drawn in the error tone.
- Shapes: 8 px radius for controls, 12 px for surfaces.
- Type: Geist and Geist Mono. Icons: Material Symbols (outlined).
- Dark neutral theme only.
- Flat surfaces: no shadows and no tonal elevation. Depth comes from the surface roles below.
- Every control a finger can hit is 48 dp high or has a 48 dp touch target.
- Lists and forms are at most 600 dp wide and centered on wider windows. The feed uses the full
  width, as its landscape hints table needs it.

## Tokens

Screens never use a hex value. Surfaces, text, outlines and errors come from
`MaterialTheme.colorScheme`; the tokens below feed that scheme in `ui/theme/Theme.kt`. Every role of
the scheme is set, so no component falls back to the purple Material baseline. Only text tertiary
and warning have no role and are read from `ApColors`.

### Surfaces and text

| Token           | Value     | Use                               | Material role                                     |
| --------------- | --------- | --------------------------------- | ------------------------------------------------- |
| background      | `#141414` | Screen background                 | `background`, `surface`, `surfaceContainerLowest` |
| surface         | `#1E1E1E` | Panels, inputs, segmented control, menus, dialogs, sheets | `surfaceContainer` (also `Low`, `High`, `surfaceVariant`) |
| divider         | `#262626` | List dividers                     | `outlineVariant`                                  |
| input border    | `#2E2E2E` | Text fields, selects              | `outline`                                         |
| segment active  | `#3A3A3A` | Selected segment, switch track off | `surfaceContainerHighest` (also `primaryContainer`, `secondaryContainer`) |
| text primary    | `#EDEDED` | Titles, body, filled buttons      | `onSurface`, `primary`                            |
| text secondary  | `#A8A8A8` | Subtitles, inactive tabs          | `onSurfaceVariant`                                |
| text tertiary   | `#8C8C8C` | Timestamps, labels, hints         | none, `ApColors.TextTertiary`                     |
| warning text    | `#E3B341` | Status "reconnecting"             | none, `ApColors.Warning`                          |
| error           | `#F07C7C` | Failed connection, destructive actions | `error`                                      |
| error container | `#3A2626` | Outline of the failure panel, swipe-to-delete background | `errorContainer`       |

Text on `primary` (filled buttons, the extended button, the send button) is `onPrimary`, the
background color. `surfaceTint` is transparent so nothing lightens with elevation.

### Item types

| Type        | Color     | Weight   |
| ----------- | --------- | -------- |
| Progression | `#B58CFF` | semibold |
| Useful      | `#7AA2F7` | regular  |
| Filler      | `#4FD6D6` | regular  |
| Trap        | `#FF7A50` | semibold |

### Names and places

| Element       | Color     |
| ------------- | --------- |
| Own slot      | `#F06AE8` |
| Other players | `#D6D6D6` |
| Location      | `#6CCB8E` |
| Entrance      | `#A4B4C4` |

Item types, names, places and hint statuses are content colors with a fixed meaning, the app's
extension of the scheme (`ContentColors`). They are the same in every state of the app and have no
Material role.

### Hint status

| Status    | Protocol value | Color     | Note           |
| --------- | -------------- | --------- | -------------- |
| Priority  | 30             | `#E8C35A` |                |
| Open      | 0              | `#B0B0B0` |                |
| Avoid     | 20             | `#F07C7C` |                |
| No need   | 10             | `#8C8C8C` |                |
| Found     | 40             | `#6CCB8E` | Row at 55 % opacity |

### Feed highlight

- Item for one of my slots: background `rgba(240, 106, 232, 0.12)`.
- Item sent by one of my slots: no background.
- Hint: no background; an info icon below the time, centered on the hint and location lines.
- Received items are numbered from 1 in the Items tab.
- Rows: 6 px × 8 px padding, 6 px radius, 4 px gap.

### Shapes

| Material shape | Radius | Used by                                                          |
| -------------- | ------ | ---------------------------------------------------------------- |
| extraSmall     | 6 dp   | Feed row highlight, menus, segments inside their track, item marks |
| small          | 8 dp   | Buttons, text fields, selects, segmented control, extended button |
| medium         | 12 dp  | Panels (`PanelCard`)                                              |
| large, extraLarge | 12 dp | Dialogs, bottom sheets                                         |

Material's defaults for dialogs (28 dp) and sheets would be rounder than the surfaces next to them,
so all surface shapes share 12 dp. Components take their shape from `MaterialTheme.shapes`; no
screen sets a radius of its own.

### Type

Geist for text, Geist Mono for timestamps, host names, slot names and the classic feed. The type
scale keeps the Material roles with the sizes below.

| Role        | Size / line height | Weight   | Use                                          |
| ----------- | ------------------ | -------- | -------------------------------------------- |
| titleLarge  | 22 sp              | semibold | Title of the main screen                     |
| titleMedium | 17 sp              | semibold | Screen titles with a back button, sheet titles |
| titleSmall  | 14 sp              | medium   | Section titles, tabs                         |
| bodyLarge   | 16 sp / 22 sp      | regular  | Multiworld name, field text                  |
| bodyMedium  | 14 sp / 20 sp      | regular  | Item names, selects                          |
| bodySmall   | 13 sp / 18 sp      | regular  | Descriptions, status lines                   |
| labelLarge  | 15 sp              | medium   | Buttons, setting names                       |
| labelMedium | 13 sp              | medium   | Segments, field labels                       |
| labelSmall  | 12 sp              | regular  | Detail lines of feed, hints and items        |

Display and headline roles are not used; they only carry the font.

## Components

| Need                  | Component                                                         |
| --------------------- | ----------------------------------------------------------------- |
| Screen header         | `ScreenHeader`: 64 dp, title with optional subtitle, actions      |
| Main action           | `ExtendedFloatingActionButton`, primary colors, flat, 8 dp corners |
| Buttons               | `Button` (main action), `OutlinedButton` (secondary), `TextButton` (plain, dialogs) |
| Switch                | `Switch` without thumb icon and outline; the whole row toggles    |
| Radio                 | `RadioButton`, as the cell of a group such as notification modes  |
| Text field            | `OutlinedTextFieldDefaults` on a `BasicTextField`, label above the field |
| Select                | `ApSelect`: a field-like anchor with a `DropdownMenu`             |
| Segmented control     | `SegmentedControl`                                                |
| Tabs                  | `Tabs` in the feed                                                |
| Panels                | `PanelCard`: a filled `Card` on the surface color                 |
| Dialogs               | `AlertDialog` with text buttons, destructive action in the error color |
| Item type filter      | `ModalBottomSheet`                                                |
| Progress              | `CircularProgressIndicator`                                       |
| Lists                 | Rows with `HorizontalDivider`, no cards                           |
| Delete                | `SwipeToDelete`                                                   |

## Accessibility

- Screen titles and section titles are headings.
- A field's label is announced with the field; the visible label above it is hidden from screen
  readers.
- A row with a switch is the toggle; the switch itself is not a second target.
- State is never color alone: status is text, hint status has a name, a selected segment or tab is
  announced as selected.
- Text colors keep at least 4.5:1 against the background, except rows of found hints, which are
  dimmed to 55 % on purpose. Known gap: the field border `#2E2E2E` and the divider `#262626` are
  decoration with a low contrast against `#141414`; fields and list rows are identified by their
  label, placeholder and text, not by the outline.

## Deviations from Material 3

| Material default                     | This app                                                  | Why |
| ------------------------------------ | --------------------------------------------------------- | --- |
| Dynamic color, light and dark theme  | One dark neutral scheme                                   | Gray stays out of the way so the content colors keep their meaning. |
| Roboto                               | Geist and Geist Mono                                      | Design decision. |
| Fully rounded buttons and chips      | 8 dp controls, 12 dp surfaces                             | No pills. |
| Tonal elevation, shadows             | Flat surfaces, `surfaceTint` transparent                  | Depth comes from the surface roles. |
| `TopAppBar`                          | `ScreenHeader`                                            | It needs a subtitle line for the status. |
| Floating label in text fields        | Label above the field, `BasicTextField` with the outlined decoration | Fixed row height, same height as the controls next to it. |
| `SingleChoiceSegmentedButtonRow`     | `SegmentedControl`: selected segment inset in a surface track | Design decision; it keeps the filter bar from shifting. |
| `PrimaryTabRow`                      | `Tabs`                                                    | The indicator follows the swipe of the pager. |
| `ListItem`, outlined cards           | Rows with divider lines                                   | Rule: lists use divider lines, no outlined cards. |
| `SwipeToDismissBox`                  | `SwipeToDelete`                                           | Slides back always and asks first; also offered as an accessibility action. |
| Large screens: navigation rail, panes | One column of at most 600 dp, the feed full width        | The app is phone-first; the hints table covers landscape. |

## Screens

| Artboard      | Content                                                                          |
| ------------- | -------------------------------------------------------------------------------- |
| Main          | Multiworld overview: background switch with slot count, list of multiworlds with name, slots ("no slots added" in gray when empty), status text, last item; swipe a row left to delete it (red past 40 % of the width, then a confirmation); extended button "Multiworld" |
| Feed          | Text client: header with multiworld and status, tabs Feed / Hints, filter segments (All, For me, By me, Chat) and item type filter button, log in structured (default) or classic (monospace one line) layout, input with "send as" slot and message field |
| Hints         | Direction segments (For me, To find), slot dropdown, list with item, status (read-only, as set when the hint was created), receiver, finder, location, entrance |
| HintsWide     | Landscape table with sortable columns item, receiver, location, finder, entrance, status |
| MwEdit        | Connection (name, address, port, room password, reachability test), my slots, other slots reported by the server, behavior (connect on start, keep in background, feed retention 1/7/30 days/unlimited), remove |
| SlotSettings  | Slot status, access (slot name; the password is per room), feed highlight, notifications per item type (off / silent / sound), extras (own world items, new hints, chat mentions), synchronization (last reported item index, "count from now"), remove |
| Notifications | Ongoing service notification, grouped item notifications with item name colored, hint notification (no "mark as priority" action, the hint status is read-only) |
| Legende       | Color legend |

## Launcher icon

Motif "Feed": three feed rows, each with an item marker (own slot, progression, filler) on the
background `#141414`. Source: [icon.svg](icon.svg), a 108 dp adaptive icon layer; launchers show
the inner 72 dp and the artwork stays inside the 66 dp safe zone. The app uses the vector
resources `ic_launcher_foreground` and `ic_launcher_monochrome` (themed icons) via
`mipmap-anydpi`. The PNGs in `mipmap-*dpi` and `ic_launcher-playstore.png` (512 px) are rendered
from the SVG; re-render them when the icon changes.
