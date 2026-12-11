# OCTO Design Foundation

CIMB Niaga · v0.1.0-beta.2 (beta) · Figma export 2026-11-03

> **Local change (2026-11-24):** typography was switched from Open Sans to JetBrains Mono Nerd Font Mono for the DevFest slide template (Canva uses the glyph-compatible built-in JetBrains Mono). Sizes and line heights in the Typography table were reduced by about 10% for monospace width. If OCTO regenerates this file from Figma, re-apply this change.

> **Local change (2026-12-10):** added the "Code blocks (slides)" section, Budi's preference for code on DevFest slides. It is not in the OCTO Figma file; if OCTO regenerates this file, re-apply it.

The foundation covers the colors, typography, spacing, radius, shadows, and gradients shared by Design, Android, iOS, and Web. Names and values are the same everywhere, so teams no longer have to translate between them.

## Principles

1. **Use semantic, not raw values.** Color is applied by role (`fg/primary`, `bg/brand/default`), not by hex or palette. The role stays; the value may change.
2. **One name on every platform.** Token names match the codeSyntax in Figma Dev Mode. Android `octoFgPrimary`, iOS `OCTO.fgPrimary`, Web `var(--octo-fg-primary)`.
3. **Names contain no numbers.** Space and radius use t-shirt sizes (`space/md`, `radius/lg`), not `16` or `12`. Values can be tuned without changing code.
4. **Figma is the source.** Changes are made in Figma, then the code files are regenerated. Do not edit generated files.

## Inventory

| Area | Count |
|---|---|
| Primitive colors | 121 |
| Semantic colors | 99 |
| Radius | 12 |
| Space | 19 |
| Elevation (shadows) | 6 |
| Text styles | 13 |
| Gradients | 7 |

Token naming per platform (examples):

| Platform | Pattern | Example |
|---|---|---|
| Web | `var(--octo-<name>)` | `var(--octo-fg-primary)` |
| Android | `octo<Name>` | `octoFgPrimary` |
| iOS | `OCTO.<name>` | `OCTO.fgPrimary` |

## Color

Two layers. **Semantic** is what products use. **Primitive** is the raw palette beneath it, for the foundation only. Semantic has one mode so far (Light).

### Semantic

#### fg (28)

| Token | Alias (primitive) | Value | Use | Web | Android | iOS |
|---|---|---|---|---|---|---|
| `fg/primary` | `neutral/800` | `#333333` | Default text and icon color. | `var(--octo-fg-primary)` | `octoFgPrimary` | `OCTO.fgPrimary` |
| `fg/secondary` | `neutral/500` | `#73767A` | Secondary text and icon color. | `var(--octo-fg-secondary)` | `octoFgSecondary` | `OCTO.fgSecondary` |
| `fg/muted` | `neutral/200` | `#A7A9AC` | Muted text and icon color. | `var(--octo-fg-muted)` | `octoFgMuted` | `OCTO.fgMuted` |
| `fg/placeholder` | `neutral/100` | `#B2B2B2` | Placeholder text in input fields. | `var(--octo-fg-placeholder)` | `octoFgPlaceholder` | `OCTO.fgPlaceholder` |
| `fg/disabled` | `neutral/300` | `#959595` | Text and icons of disabled elements. | `var(--octo-fg-disabled)` | `octoFgDisabled` | `OCTO.fgDisabled` |
| `fg/inverse` | `neutral/0` | `#FFFFFF` | Text and icons on dark or strongly colored backgrounds. | `var(--octo-fg-inverse)` | `octoFgInverse` | `OCTO.fgInverse` |
| `fg/brand/subtle` | `red/300` | `#F55753` | Lighter brand emphasis for text and icons. | `var(--octo-fg-brand-subtle)` | `octoFgBrandSubtle` | `OCTO.fgBrandSubtle` |
| `fg/brand/default` | `red/700` | `#780000` | Brand emphasis for text and icons. | `var(--octo-fg-brand-default)` | `octoFgBrandDefault` | `OCTO.fgBrandDefault` |
| `fg/negative/subtle` | `red/50` | `#FCDCD9` | Lighter text and icons for error or destructive meaning. | `var(--octo-fg-negative-subtle)` | `octoFgNegativeSubtle` | `OCTO.fgNegativeSubtle` |
| `fg/negative/default` | `red/500` | `#CC0000` | Text and icons that convey error or destructive meaning. | `var(--octo-fg-negative-default)` | `octoFgNegativeDefault` | `OCTO.fgNegativeDefault` |
| `fg/warning/subtle` | `orange/50` | `#FBE7D4` | Lighter text and icons for warning. | `var(--octo-fg-warning-subtle)` | `octoFgWarningSubtle` | `OCTO.fgWarningSubtle` |
| `fg/warning/default` | `orange/300` | `#F7901E` | Text and icons that convey warning. | `var(--octo-fg-warning-default)` | `octoFgWarningDefault` | `OCTO.fgWarningDefault` |
| `fg/positive/subtle` | `green/50` | `#D9F7BF` | Lighter text and icons for success. | `var(--octo-fg-positive-subtle)` | `octoFgPositiveSubtle` | `OCTO.fgPositiveSubtle` |
| `fg/positive/default` | `green/300` | `#83C048` | Text and icons that convey success. | `var(--octo-fg-positive-default)` | `octoFgPositiveDefault` | `OCTO.fgPositiveDefault` |
| `fg/info/subtle` | `blue/50` | `#E0F2FF` | Lighter text and icons for informational meaning. | `var(--octo-fg-info-subtle)` | `octoFgInfoSubtle` | `OCTO.fgInfoSubtle` |
| `fg/info/default` | `blue/600` | `#0065B3` | Text and icons that convey informational meaning. | `var(--octo-fg-info-default)` | `octoFgInfoDefault` | `OCTO.fgInfoDefault` |
| `fg/accent/orange/subtle` | `orange/50` | `#FBE7D4` | Lighter Orange accent text and icons. | `var(--octo-fg-accent-orange-subtle)` | `octoFgAccentOrangeSubtle` | `OCTO.fgAccentOrangeSubtle` |
| `fg/accent/orange/default` | `orange/300` | `#F7901E` | Orange accent text and icons. | `var(--octo-fg-accent-orange-default)` | `octoFgAccentOrangeDefault` | `OCTO.fgAccentOrangeDefault` |
| `fg/accent/green/subtle` | `green/50` | `#D9F7BF` | Lighter Green accent text and icons. | `var(--octo-fg-accent-green-subtle)` | `octoFgAccentGreenSubtle` | `OCTO.fgAccentGreenSubtle` |
| `fg/accent/green/default` | `green/300` | `#83C048` | Green accent text and icons. | `var(--octo-fg-accent-green-default)` | `octoFgAccentGreenDefault` | `OCTO.fgAccentGreenDefault` |
| `fg/accent/teal/subtle` | `teal/50` | `#D0E7E3` | Lighter Teal accent text and icons. | `var(--octo-fg-accent-teal-subtle)` | `octoFgAccentTealSubtle` | `OCTO.fgAccentTealSubtle` |
| `fg/accent/teal/default` | `teal/600` | `#0C6460` | Teal accent text and icons. | `var(--octo-fg-accent-teal-default)` | `octoFgAccentTealDefault` | `OCTO.fgAccentTealDefault` |
| `fg/accent/blue/subtle` | `blue/50` | `#E0F2FF` | Lighter Blue accent text and icons. | `var(--octo-fg-accent-blue-subtle)` | `octoFgAccentBlueSubtle` | `OCTO.fgAccentBlueSubtle` |
| `fg/accent/blue/default` | `blue/600` | `#0065B3` | Blue accent text and icons. | `var(--octo-fg-accent-blue-default)` | `octoFgAccentBlueDefault` | `OCTO.fgAccentBlueDefault` |
| `fg/accent/purple/subtle` | `purple/50` | `#F2E5FC` | Lighter Purple accent text and icons. | `var(--octo-fg-accent-purple-subtle)` | `octoFgAccentPurpleSubtle` | `OCTO.fgAccentPurpleSubtle` |
| `fg/accent/purple/default` | `purple/600` | `#782EB8` | Purple accent text and icons. | `var(--octo-fg-accent-purple-default)` | `octoFgAccentPurpleDefault` | `OCTO.fgAccentPurpleDefault` |
| `fg/accent/magenta/subtle` | `magenta/50` | `#FDE2F6` | Lighter Magenta accent text and icons. | `var(--octo-fg-accent-magenta-subtle)` | `octoFgAccentMagentaSubtle` | `OCTO.fgAccentMagentaSubtle` |
| `fg/accent/magenta/default` | `magenta/500` | `#C1179D` | Magenta accent text and icons. | `var(--octo-fg-accent-magenta-default)` | `octoFgAccentMagentaDefault` | `OCTO.fgAccentMagentaDefault` |

#### bg (43)

| Token | Alias (primitive) | Value | Use | Web | Android | iOS |
|---|---|---|---|---|---|---|
| `bg/primary` | `neutral/0` | `#FFFFFF` | Default page and surface background. | `var(--octo-bg-primary)` | `octoBgPrimary` | `OCTO.bgPrimary` |
| `bg/secondary` | `neutral/25` | `#F0F0F0` | Secondary surface background. | `var(--octo-bg-secondary)` | `octoBgSecondary` | `OCTO.bgSecondary` |
| `bg/muted` | `neutral/500` | `#73767A` | Muted background. | `var(--octo-bg-muted)` | `octoBgMuted` | `OCTO.bgMuted` |
| `bg/disabled` | `neutral/25` | `#F0F0F0` | Background of disabled elements. | `var(--octo-bg-disabled)` | `octoBgDisabled` | `OCTO.bgDisabled` |
| `bg/overlay` | `alpha-black/50` | `#00000080` | Scrim behind modals and overlays. | `var(--octo-bg-overlay)` | `octoBgOverlay` | `OCTO.bgOverlay` |
| `bg/neutral/default` | `neutral/0` | `#FFFFFF` | Neutral background. | `var(--octo-bg-neutral-default)` | `octoBgNeutralDefault` | `OCTO.bgNeutralDefault` |
| `bg/neutral/bold` | `neutral/25` | `#F0F0F0` | Neutral background, one step darker. | `var(--octo-bg-neutral-bold)` | `octoBgNeutralBold` | `OCTO.bgNeutralBold` |
| `bg/neutral/bolder` | `neutral/50` | `#DBDCDE` | Neutral background, two steps darker. | `var(--octo-bg-neutral-bolder)` | `octoBgNeutralBolder` | `OCTO.bgNeutralBolder` |
| `bg/brand/subtler` | `red/25` | `#FEEDED` | Lightest brand emphasis background. | `var(--octo-bg-brand-subtler)` | `octoBgBrandSubtler` | `OCTO.bgBrandSubtler` |
| `bg/brand/subtle` | `red/100` | `#FFCCCC` | Light brand emphasis background. | `var(--octo-bg-brand-subtle)` | `octoBgBrandSubtle` | `OCTO.bgBrandSubtle` |
| `bg/brand/default` | `red/300` | `#F55753` | Brand emphasis background. | `var(--octo-bg-brand-default)` | `octoBgBrandDefault` | `OCTO.bgBrandDefault` |
| `bg/brand/bold` | `red/600` | `#AB0000` | Strong brand emphasis background. | `var(--octo-bg-brand-bold)` | `octoBgBrandBold` | `OCTO.bgBrandBold` |
| `bg/brand/bolder` | `red/700` | `#780000` | Strongest brand emphasis background. | `var(--octo-bg-brand-bolder)` | `octoBgBrandBolder` | `OCTO.bgBrandBolder` |
| `bg/negative/subtle` | `red/50` | `#FCDCD9` | Light background for error or destructive meaning messages and tags. | `var(--octo-bg-negative-subtle)` | `octoBgNegativeSubtle` | `OCTO.bgNegativeSubtle` |
| `bg/negative/default` | `red/500` | `#CC0000` | Solid background for error or destructive meaning elements. | `var(--octo-bg-negative-default)` | `octoBgNegativeDefault` | `OCTO.bgNegativeDefault` |
| `bg/warning/subtle` | `orange/25` | `#FBF4ED` | Light background for warning messages and tags. | `var(--octo-bg-warning-subtle)` | `octoBgWarningSubtle` | `OCTO.bgWarningSubtle` |
| `bg/warning/default` | `orange/400` | `#FF8000` | Solid background for warning elements. | `var(--octo-bg-warning-default)` | `octoBgWarningDefault` | `OCTO.bgWarningDefault` |
| `bg/positive/subtle` | `green/25` | `#ECFBE0` | Light background for success messages and tags. | `var(--octo-bg-positive-subtle)` | `octoBgPositiveSubtle` | `OCTO.bgPositiveSubtle` |
| `bg/positive/default` | `green/300` | `#83C048` | Solid background for success elements. | `var(--octo-bg-positive-default)` | `octoBgPositiveDefault` | `OCTO.bgPositiveDefault` |
| `bg/info/subtle` | `blue/50` | `#E0F2FF` | Light background for informational meaning messages and tags. | `var(--octo-bg-info-subtle)` | `octoBgInfoSubtle` | `OCTO.bgInfoSubtle` |
| `bg/info/default` | `blue/500` | `#0076D0` | Solid background for informational meaning elements. | `var(--octo-bg-info-default)` | `octoBgInfoDefault` | `OCTO.bgInfoDefault` |
| `bg/alpha/subtle` | `alpha-black/5` | `#0000000D` | Light translucent dark overlay. | `var(--octo-bg-alpha-subtle)` | `octoBgAlphaSubtle` | `OCTO.bgAlphaSubtle` |
| `bg/alpha/default` | `alpha-black/10` | `#0000001A` | Translucent dark overlay. | `var(--octo-bg-alpha-default)` | `octoBgAlphaDefault` | `OCTO.bgAlphaDefault` |
| `bg/alpha/inverse-subtle` | `alpha-white/10` | `#FFFFFF1A` | Light translucent white overlay for dark surfaces. | `var(--octo-bg-alpha-inverse-subtle)` | `octoBgAlphaInverseSubtle` | `OCTO.bgAlphaInverseSubtle` |
| `bg/alpha/inverse-default` | `alpha-white/20` | `#FFFFFF33` | Translucent white overlay for dark surfaces. | `var(--octo-bg-alpha-inverse-default)` | `octoBgAlphaInverseDefault` | `OCTO.bgAlphaInverseDefault` |
| `bg/accent/orange/subtle` | `orange/25` | `#FBF4ED` | Light Orange accent background. | `var(--octo-bg-accent-orange-subtle)` | `octoBgAccentOrangeSubtle` | `OCTO.bgAccentOrangeSubtle` |
| `bg/accent/orange/default` | `orange/400` | `#FF8000` | Solid Orange accent background. | `var(--octo-bg-accent-orange-default)` | `octoBgAccentOrangeDefault` | `OCTO.bgAccentOrangeDefault` |
| `bg/accent/green/subtle` | `green/25` | `#ECFBE0` | Light Green accent background. | `var(--octo-bg-accent-green-subtle)` | `octoBgAccentGreenSubtle` | `OCTO.bgAccentGreenSubtle` |
| `bg/accent/green/default` | `green/300` | `#83C048` | Solid Green accent background. | `var(--octo-bg-accent-green-default)` | `octoBgAccentGreenDefault` | `OCTO.bgAccentGreenDefault` |
| `bg/accent/teal/subtle` | `teal/50` | `#D0E7E3` | Light Teal accent background. | `var(--octo-bg-accent-teal-subtle)` | `octoBgAccentTealSubtle` | `OCTO.bgAccentTealSubtle` |
| `bg/accent/teal/default` | `teal/600` | `#0C6460` | Solid Teal accent background. | `var(--octo-bg-accent-teal-default)` | `octoBgAccentTealDefault` | `OCTO.bgAccentTealDefault` |
| `bg/accent/blue/subtle` | `blue/50` | `#E0F2FF` | Light Blue accent background. | `var(--octo-bg-accent-blue-subtle)` | `octoBgAccentBlueSubtle` | `OCTO.bgAccentBlueSubtle` |
| `bg/accent/blue/default` | `blue/500` | `#0076D0` | Solid Blue accent background. | `var(--octo-bg-accent-blue-default)` | `octoBgAccentBlueDefault` | `OCTO.bgAccentBlueDefault` |
| `bg/accent/purple/subtle` | `purple/50` | `#F2E5FC` | Light Purple accent background. | `var(--octo-bg-accent-purple-subtle)` | `octoBgAccentPurpleSubtle` | `OCTO.bgAccentPurpleSubtle` |
| `bg/accent/purple/default` | `purple/600` | `#782EB8` | Solid Purple accent background. | `var(--octo-bg-accent-purple-default)` | `octoBgAccentPurpleDefault` | `OCTO.bgAccentPurpleDefault` |
| `bg/accent/magenta/subtle` | `magenta/50` | `#FDE2F6` | Light Magenta accent background. | `var(--octo-bg-accent-magenta-subtle)` | `octoBgAccentMagentaSubtle` | `OCTO.bgAccentMagentaSubtle` |
| `bg/accent/magenta/default` | `magenta/500` | `#C1179D` | Solid Magenta accent background. | `var(--octo-bg-accent-magenta-default)` | `octoBgAccentMagentaDefault` | `OCTO.bgAccentMagentaDefault` |
| `bg/product/preferred/default` | `red/700` | `#780000` | Background for the Preferred product theme. | `var(--octo-bg-product-preferred-default)` | `octoBgProductPreferredDefault` | `OCTO.bgProductPreferredDefault` |
| `bg/product/preferred/bold` | `red/900` | `#450000` | Deeper background for the Preferred product theme. | `var(--octo-bg-product-preferred-bold)` | `octoBgProductPreferredBold` | `OCTO.bgProductPreferredBold` |
| `bg/product/private-wealth/default` | `neutral/800` | `#333333` | Background for the Private Wealth product theme. | `var(--octo-bg-product-private-wealth-default)` | `octoBgProductPrivateWealthDefault` | `OCTO.bgProductPrivateWealthDefault` |
| `bg/product/private-wealth/bold` | `neutral/1000` | `#000000` | Deeper background for the Private Wealth product theme. | `var(--octo-bg-product-private-wealth-bold)` | `octoBgProductPrivateWealthBold` | `OCTO.bgProductPrivateWealthBold` |
| `bg/product/private-banking/default` | `neutral/800` | `#333333` | Background for the Private Banking product theme. | `var(--octo-bg-product-private-banking-default)` | `octoBgProductPrivateBankingDefault` | `OCTO.bgProductPrivateBankingDefault` |
| `bg/product/private-banking/bold` | `neutral/1000` | `#000000` | Deeper background for the Private Banking product theme. | `var(--octo-bg-product-private-banking-bold)` | `octoBgProductPrivateBankingBold` | `OCTO.bgProductPrivateBankingBold` |

#### border (27)

| Token | Alias (primitive) | Value | Use | Web | Android | iOS |
|---|---|---|---|---|---|---|
| `border/primary` | `neutral/50` | `#DBDCDE` | Default border and divider. | `var(--octo-border-primary)` | `octoBorderPrimary` | `OCTO.borderPrimary` |
| `border/secondary` | `neutral/200` | `#A7A9AC` | Stronger border. | `var(--octo-border-secondary)` | `octoBorderSecondary` | `OCTO.borderSecondary` |
| `border/tertiary` | `neutral/800` | `#333333` | Strongest neutral border. | `var(--octo-border-tertiary)` | `octoBorderTertiary` | `OCTO.borderTertiary` |
| `border/disabled` | `neutral/50` | `#DBDCDE` | Border of disabled elements. | `var(--octo-border-disabled)` | `octoBorderDisabled` | `OCTO.borderDisabled` |
| `border/inverse` | `neutral/0` | `#FFFFFF` | Border on dark or strongly colored backgrounds. | `var(--octo-border-inverse)` | `octoBorderInverse` | `OCTO.borderInverse` |
| `border/brand/subtle` | `red/200` | `#FBB5B3` | Light brand emphasis border. | `var(--octo-border-emphasis-subtle)` | `octoBorderEmphasisSubtle` | `OCTO.borderEmphasisSubtle` |
| `border/brand/default` | `red/700` | `#780000` | Brand emphasis border. | `var(--octo-border-emphasis-default)` | `octoBorderEmphasisDefault` | `OCTO.borderEmphasisDefault` |
| `border/negative/subtle` | `red/50` | `#FCDCD9` | Light border for error or destructive meaning. | `var(--octo-border-negative-subtle)` | `octoBorderNegativeSubtle` | `OCTO.borderNegativeSubtle` |
| `border/negative/default` | `red/500` | `#CC0000` | Border for error or destructive meaning. | `var(--octo-border-negative-default)` | `octoBorderNegativeDefault` | `OCTO.borderNegativeDefault` |
| `border/warning/subtle` | `orange/50` | `#FBE7D4` | Light border for warning. | `var(--octo-border-warning-subtle)` | `octoBorderWarningSubtle` | `OCTO.borderWarningSubtle` |
| `border/warning/default` | `orange/300` | `#F7901E` | Border for warning. | `var(--octo-border-warning-default)` | `octoBorderWarningDefault` | `OCTO.borderWarningDefault` |
| `border/positive/subtle` | `green/50` | `#D9F7BF` | Light border for success. | `var(--octo-border-positive-subtle)` | `octoBorderPositiveSubtle` | `OCTO.borderPositiveSubtle` |
| `border/positive/default` | `green/300` | `#83C048` | Border for success. | `var(--octo-border-positive-default)` | `octoBorderPositiveDefault` | `OCTO.borderPositiveDefault` |
| `border/info/subtle` | `blue/50` | `#E0F2FF` | Light border for informational meaning. | `var(--octo-border-info-subtle)` | `octoBorderInfoSubtle` | `OCTO.borderInfoSubtle` |
| `border/info/default` | `blue/600` | `#0065B3` | Border for informational meaning. | `var(--octo-border-info-default)` | `octoBorderInfoDefault` | `OCTO.borderInfoDefault` |
| `border/accent/orange/subtle` | `orange/50` | `#FBE7D4` | Light Orange accent border. | `var(--octo-border-accent-orange-subtle)` | `octoBorderAccentOrangeSubtle` | `OCTO.borderAccentOrangeSubtle` |
| `border/accent/orange/default` | `orange/300` | `#F7901E` | Orange accent border. | `var(--octo-border-accent-orange-default)` | `octoBorderAccentOrangeDefault` | `OCTO.borderAccentOrangeDefault` |
| `border/accent/green/subtle` | `green/50` | `#D9F7BF` | Light Green accent border. | `var(--octo-border-accent-green-subtle)` | `octoBorderAccentGreenSubtle` | `OCTO.borderAccentGreenSubtle` |
| `border/accent/green/default` | `green/300` | `#83C048` | Green accent border. | `var(--octo-border-accent-green-default)` | `octoBorderAccentGreenDefault` | `OCTO.borderAccentGreenDefault` |
| `border/accent/teal/subtle` | `teal/50` | `#D0E7E3` | Light Teal accent border. | `var(--octo-border-accent-teal-subtle)` | `octoBorderAccentTealSubtle` | `OCTO.borderAccentTealSubtle` |
| `border/accent/teal/default` | `teal/600` | `#0C6460` | Teal accent border. | `var(--octo-border-accent-teal-default)` | `octoBorderAccentTealDefault` | `OCTO.borderAccentTealDefault` |
| `border/accent/blue/subtle` | `blue/50` | `#E0F2FF` | Light Blue accent border. | `var(--octo-border-accent-blue-subtle)` | `octoBorderAccentBlueSubtle` | `OCTO.borderAccentBlueSubtle` |
| `border/accent/blue/default` | `blue/600` | `#0065B3` | Blue accent border. | `var(--octo-border-accent-blue-default)` | `octoBorderAccentBlueDefault` | `OCTO.borderAccentBlueDefault` |
| `border/accent/purple/subtle` | `purple/50` | `#F2E5FC` | Light Purple accent border. | `var(--octo-border-accent-purple-subtle)` | `octoBorderAccentPurpleSubtle` | `OCTO.borderAccentPurpleSubtle` |
| `border/accent/purple/default` | `purple/600` | `#782EB8` | Purple accent border. | `var(--octo-border-accent-purple-default)` | `octoBorderAccentPurpleDefault` | `OCTO.borderAccentPurpleDefault` |
| `border/accent/magenta/subtle` | `magenta/50` | `#FDE2F6` | Light Magenta accent border. | `var(--octo-border-accent-magenta-subtle)` | `octoBorderAccentMagentaSubtle` | `OCTO.borderAccentMagentaSubtle` |
| `border/accent/magenta/default` | `magenta/500` | `#C1179D` | Magenta accent border. | `var(--octo-border-accent-magenta-default)` | `octoBorderAccentMagentaDefault` | `OCTO.borderAccentMagentaDefault` |

#### effect (1)

| Token | Alias (primitive) | Value | Use | Web | Android | iOS |
|---|---|---|---|---|---|---|
| `effect/elevation` | `alpha-black/10` | `#0000001A` | Shadow color for elevated surfaces. | `var(--octo-effect-elevation)` | `octoEffectElevation` | `OCTO.effectElevation` |

### Primitive

Do not use primitives in product code (`OctoColorPrimitives`, `--octo-red-700`).

#### alpha-black

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 5 | `#0000000D` | `var(--octo-alpha-black-5)` | `OctoColorPrimitives.AlphaBlack5` | `OctoColorPrimitives.alphaBlack5` |
| 10 | `#0000001A` | `var(--octo-alpha-black-10)` | `OctoColorPrimitives.AlphaBlack10` | `OctoColorPrimitives.alphaBlack10` |
| 15 | `#00000026` | `var(--octo-alpha-black-15)` | `OctoColorPrimitives.AlphaBlack15` | `OctoColorPrimitives.alphaBlack15` |
| 20 | `#00000033` | `var(--octo-alpha-black-20)` | `OctoColorPrimitives.AlphaBlack20` | `OctoColorPrimitives.alphaBlack20` |
| 25 | `#00000040` | `var(--octo-alpha-black-25)` | `OctoColorPrimitives.AlphaBlack25` | `OctoColorPrimitives.alphaBlack25` |
| 30 | `#0000004D` | `var(--octo-alpha-black-30)` | `OctoColorPrimitives.AlphaBlack30` | `OctoColorPrimitives.alphaBlack30` |
| 40 | `#00000066` | `var(--octo-alpha-black-40)` | `OctoColorPrimitives.AlphaBlack40` | `OctoColorPrimitives.alphaBlack40` |
| 50 | `#00000080` | `var(--octo-alpha-black-50)` | `OctoColorPrimitives.AlphaBlack50` | `OctoColorPrimitives.alphaBlack50` |
| 60 | `#00000099` | `var(--octo-alpha-black-60)` | `OctoColorPrimitives.AlphaBlack60` | `OctoColorPrimitives.alphaBlack60` |
| 70 | `#000000B3` | `var(--octo-alpha-black-70)` | `OctoColorPrimitives.AlphaBlack70` | `OctoColorPrimitives.alphaBlack70` |
| 80 | `#000000CC` | `var(--octo-alpha-black-80)` | `OctoColorPrimitives.AlphaBlack80` | `OctoColorPrimitives.alphaBlack80` |
| 90 | `#000000E6` | `var(--octo-alpha-black-90)` | `OctoColorPrimitives.AlphaBlack90` | `OctoColorPrimitives.alphaBlack90` |

#### alpha-white

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 5 | `#FFFFFF0D` | `var(--octo-alpha-white-5)` | `OctoColorPrimitives.AlphaWhite5` | `OctoColorPrimitives.alphaWhite5` |
| 10 | `#FFFFFF1A` | `var(--octo-alpha-white-10)` | `OctoColorPrimitives.AlphaWhite10` | `OctoColorPrimitives.alphaWhite10` |
| 15 | `#FFFFFF26` | `var(--octo-alpha-white-15)` | `OctoColorPrimitives.AlphaWhite15` | `OctoColorPrimitives.alphaWhite15` |
| 20 | `#FFFFFF33` | `var(--octo-alpha-white-20)` | `OctoColorPrimitives.AlphaWhite20` | `OctoColorPrimitives.alphaWhite20` |
| 25 | `#FFFFFF40` | `var(--octo-alpha-white-25)` | `OctoColorPrimitives.AlphaWhite25` | `OctoColorPrimitives.alphaWhite25` |
| 30 | `#FFFFFF4D` | `var(--octo-alpha-white-30)` | `OctoColorPrimitives.AlphaWhite30` | `OctoColorPrimitives.alphaWhite30` |
| 40 | `#FFFFFF66` | `var(--octo-alpha-white-40)` | `OctoColorPrimitives.AlphaWhite40` | `OctoColorPrimitives.alphaWhite40` |
| 50 | `#FFFFFF80` | `var(--octo-alpha-white-50)` | `OctoColorPrimitives.AlphaWhite50` | `OctoColorPrimitives.alphaWhite50` |
| 60 | `#FFFFFF99` | `var(--octo-alpha-white-60)` | `OctoColorPrimitives.AlphaWhite60` | `OctoColorPrimitives.alphaWhite60` |
| 70 | `#FFFFFFB3` | `var(--octo-alpha-white-70)` | `OctoColorPrimitives.AlphaWhite70` | `OctoColorPrimitives.alphaWhite70` |
| 80 | `#FFFFFFCC` | `var(--octo-alpha-white-80)` | `OctoColorPrimitives.AlphaWhite80` | `OctoColorPrimitives.alphaWhite80` |
| 90 | `#FFFFFFE6` | `var(--octo-alpha-white-90)` | `OctoColorPrimitives.AlphaWhite90` | `OctoColorPrimitives.alphaWhite90` |

#### neutral

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 0 | `#FFFFFF` | `var(--octo-neutral-0)` | `OctoColorPrimitives.Neutral0` | `OctoColorPrimitives.neutral0` |
| 25 | `#F0F0F0` | `var(--octo-neutral-25)` | `OctoColorPrimitives.Neutral25` | `OctoColorPrimitives.neutral25` |
| 50 | `#DBDCDE` | `var(--octo-neutral-50)` | `OctoColorPrimitives.Neutral50` | `OctoColorPrimitives.neutral50` |
| 100 | `#B2B2B2` | `var(--octo-neutral-100)` | `OctoColorPrimitives.Neutral100` | `OctoColorPrimitives.neutral100` |
| 200 | `#A7A9AC` | `var(--octo-neutral-200)` | `OctoColorPrimitives.Neutral200` | `OctoColorPrimitives.neutral200` |
| 300 | `#959595` | `var(--octo-neutral-300)` | `OctoColorPrimitives.Neutral300` | `OctoColorPrimitives.neutral300` |
| 400 | `#7F7F7F` | `var(--octo-neutral-400)` | `OctoColorPrimitives.Neutral400` | `OctoColorPrimitives.neutral400` |
| 500 | `#73767A` | `var(--octo-neutral-500)` | `OctoColorPrimitives.Neutral500` | `OctoColorPrimitives.neutral500` |
| 600 | `#595959` | `var(--octo-neutral-600)` | `OctoColorPrimitives.Neutral600` | `OctoColorPrimitives.neutral600` |
| 700 | `#424345` | `var(--octo-neutral-700)` | `OctoColorPrimitives.Neutral700` | `OctoColorPrimitives.neutral700` |
| 800 | `#333333` | `var(--octo-neutral-800)` | `OctoColorPrimitives.Neutral800` | `OctoColorPrimitives.neutral800` |
| 900 | `#1A1A1A` | `var(--octo-neutral-900)` | `OctoColorPrimitives.Neutral900` | `OctoColorPrimitives.neutral900` |
| 1000 | `#000000` | `var(--octo-neutral-1000)` | `OctoColorPrimitives.Neutral1000` | `OctoColorPrimitives.neutral1000` |

#### red

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#FEEDED` | `var(--octo-red-25)` | `OctoColorPrimitives.Red25` | `OctoColorPrimitives.red25` |
| 50 | `#FCDCD9` | `var(--octo-red-50)` | `OctoColorPrimitives.Red50` | `OctoColorPrimitives.red50` |
| 100 | `#FFCCCC` | `var(--octo-red-100)` | `OctoColorPrimitives.Red100` | `OctoColorPrimitives.red100` |
| 200 | `#FBB5B3` | `var(--octo-red-200)` | `OctoColorPrimitives.Red200` | `OctoColorPrimitives.red200` |
| 300 | `#F55753` | `var(--octo-red-300)` | `OctoColorPrimitives.Red300` | `OctoColorPrimitives.red300` |
| 400 | `#FF0000` | `var(--octo-red-400)` | `OctoColorPrimitives.Red400` | `OctoColorPrimitives.red400` |
| 500 | `#CC0000` | `var(--octo-red-500)` | `OctoColorPrimitives.Red500` | `OctoColorPrimitives.red500` |
| 600 | `#AB0000` | `var(--octo-red-600)` | `OctoColorPrimitives.Red600` | `OctoColorPrimitives.red600` |
| 700 | `#780000` | `var(--octo-red-700)` | `OctoColorPrimitives.Red700` | `OctoColorPrimitives.red700` |
| 800 | `#660000` | `var(--octo-red-800)` | `OctoColorPrimitives.Red800` | `OctoColorPrimitives.red800` |
| 900 | `#450000` | `var(--octo-red-900)` | `OctoColorPrimitives.Red900` | `OctoColorPrimitives.red900` |
| 950 | `#120000` | `var(--octo-red-950)` | `OctoColorPrimitives.Red950` | `OctoColorPrimitives.red950` |

#### orange

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#FBF4ED` | `var(--octo-orange-25)` | `OctoColorPrimitives.Orange25` | `OctoColorPrimitives.orange25` |
| 50 | `#FBE7D4` | `var(--octo-orange-50)` | `OctoColorPrimitives.Orange50` | `OctoColorPrimitives.orange50` |
| 100 | `#FFCC99` | `var(--octo-orange-100)` | `OctoColorPrimitives.Orange100` | `OctoColorPrimitives.orange100` |
| 200 | `#F9A84F` | `var(--octo-orange-200)` | `OctoColorPrimitives.Orange200` | `OctoColorPrimitives.orange200` |
| 300 | `#F7901E` | `var(--octo-orange-300)` | `OctoColorPrimitives.Orange300` | `OctoColorPrimitives.orange300` |
| 400 | `#FF8000` | `var(--octo-orange-400)` | `OctoColorPrimitives.Orange400` | `OctoColorPrimitives.orange400` |
| 500 | `#A95C06` | `var(--octo-orange-500)` | `OctoColorPrimitives.Orange500` | `OctoColorPrimitives.orange500` |
| 600 | `#994D00` | `var(--octo-orange-600)` | `OctoColorPrimitives.Orange600` | `OctoColorPrimitives.orange600` |
| 700 | `#663300` | `var(--octo-orange-700)` | `OctoColorPrimitives.Orange700` | `OctoColorPrimitives.orange700` |
| 800 | `#4F2600` | `var(--octo-orange-800)` | `OctoColorPrimitives.Orange800` | `OctoColorPrimitives.orange800` |
| 900 | `#331700` | `var(--octo-orange-900)` | `OctoColorPrimitives.Orange900` | `OctoColorPrimitives.orange900` |
| 950 | `#190800` | `var(--octo-orange-950)` | `OctoColorPrimitives.Orange950` | `OctoColorPrimitives.orange950` |

#### green

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#ECFBE0` | `var(--octo-green-25)` | `OctoColorPrimitives.Green25` | `OctoColorPrimitives.green25` |
| 50 | `#D9F7BF` | `var(--octo-green-50)` | `OctoColorPrimitives.Green50` | `OctoColorPrimitives.green50` |
| 100 | `#B6EE81` | `var(--octo-green-100)` | `OctoColorPrimitives.Green100` | `OctoColorPrimitives.green100` |
| 200 | `#97D260` | `var(--octo-green-200)` | `OctoColorPrimitives.Green200` | `OctoColorPrimitives.green200` |
| 300 | `#83C048` | `var(--octo-green-300)` | `OctoColorPrimitives.Green300` | `OctoColorPrimitives.green300` |
| 400 | `#649834` | `var(--octo-green-400)` | `OctoColorPrimitives.Green400` | `OctoColorPrimitives.green400` |
| 500 | `#57832D` | `var(--octo-green-500)` | `OctoColorPrimitives.Green500` | `OctoColorPrimitives.green500` |
| 600 | `#466A24` | `var(--octo-green-600)` | `OctoColorPrimitives.Green600` | `OctoColorPrimitives.green600` |
| 700 | `#35511A` | `var(--octo-green-700)` | `OctoColorPrimitives.Green700` | `OctoColorPrimitives.green700` |
| 800 | `#243A10` | `var(--octo-green-800)` | `OctoColorPrimitives.Green800` | `OctoColorPrimitives.green800` |
| 900 | `#152407` | `var(--octo-green-900)` | `OctoColorPrimitives.Green900` | `OctoColorPrimitives.green900` |
| 950 | `#071002` | `var(--octo-green-950)` | `OctoColorPrimitives.Green950` | `OctoColorPrimitives.green950` |

#### teal

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#EFF7F6` | `var(--octo-teal-25)` | `OctoColorPrimitives.Teal25` | `OctoColorPrimitives.teal25` |
| 50 | `#D0E7E3` | `var(--octo-teal-50)` | `OctoColorPrimitives.Teal50` | `OctoColorPrimitives.teal50` |
| 100 | `#51EBE3` | `var(--octo-teal-100)` | `OctoColorPrimitives.Teal100` | `OctoColorPrimitives.teal100` |
| 200 | `#3BD7CF` | `var(--octo-teal-200)` | `OctoColorPrimitives.Teal200` | `OctoColorPrimitives.teal200` |
| 300 | `#16C0B7` | `var(--octo-teal-300)` | `OctoColorPrimitives.Teal300` | `OctoColorPrimitives.teal300` |
| 400 | `#13A19A` | `var(--octo-teal-400)` | `OctoColorPrimitives.Teal400` | `OctoColorPrimitives.teal400` |
| 500 | `#108680` | `var(--octo-teal-500)` | `OctoColorPrimitives.Teal500` | `OctoColorPrimitives.teal500` |
| 600 | `#0C6460` | `var(--octo-teal-600)` | `OctoColorPrimitives.Teal600` | `OctoColorPrimitives.teal600` |
| 700 | `#0A534F` | `var(--octo-teal-700)` | `OctoColorPrimitives.Teal700` | `OctoColorPrimitives.teal700` |
| 800 | `#063734` | `var(--octo-teal-800)` | `OctoColorPrimitives.Teal800` | `OctoColorPrimitives.teal800` |
| 900 | `#032523` | `var(--octo-teal-900)` | `OctoColorPrimitives.Teal900` | `OctoColorPrimitives.teal900` |
| 950 | `#01110F` | `var(--octo-teal-950)` | `OctoColorPrimitives.Teal950` | `OctoColorPrimitives.teal950` |

#### blue

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#ECF7FF` | `var(--octo-blue-25)` | `OctoColorPrimitives.Blue25` | `OctoColorPrimitives.blue25` |
| 50 | `#E0F2FF` | `var(--octo-blue-50)` | `OctoColorPrimitives.Blue50` | `OctoColorPrimitives.blue50` |
| 100 | `#99D3FF` | `var(--octo-blue-100)` | `OctoColorPrimitives.Blue100` | `OctoColorPrimitives.blue100` |
| 200 | `#85C5F9` | `var(--octo-blue-200)` | `OctoColorPrimitives.Blue200` | `OctoColorPrimitives.blue200` |
| 300 | `#52ABFA` | `var(--octo-blue-300)` | `OctoColorPrimitives.Blue300` | `OctoColorPrimitives.blue300` |
| 400 | `#0090FF` | `var(--octo-blue-400)` | `OctoColorPrimitives.Blue400` | `OctoColorPrimitives.blue400` |
| 500 | `#0076D0` | `var(--octo-blue-500)` | `OctoColorPrimitives.Blue500` | `OctoColorPrimitives.blue500` |
| 600 | `#0065B3` | `var(--octo-blue-600)` | `OctoColorPrimitives.Blue600` | `OctoColorPrimitives.blue600` |
| 700 | `#004173` | `var(--octo-blue-700)` | `OctoColorPrimitives.Blue700` | `OctoColorPrimitives.blue700` |
| 800 | `#00345E` | `var(--octo-blue-800)` | `OctoColorPrimitives.Blue800` | `OctoColorPrimitives.blue800` |
| 900 | `#00203D` | `var(--octo-blue-900)` | `OctoColorPrimitives.Blue900` | `OctoColorPrimitives.blue900` |
| 950 | `#000E1F` | `var(--octo-blue-950)` | `OctoColorPrimitives.Blue950` | `OctoColorPrimitives.blue950` |

#### purple

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#F9F2FE` | `var(--octo-purple-25)` | `OctoColorPrimitives.Purple25` | `OctoColorPrimitives.purple25` |
| 50 | `#F2E5FC` | `var(--octo-purple-50)` | `OctoColorPrimitives.Purple50` | `OctoColorPrimitives.purple50` |
| 100 | `#E2C6F8` | `var(--octo-purple-100)` | `OctoColorPrimitives.Purple100` | `OctoColorPrimitives.purple100` |
| 200 | `#D3AAF5` | `var(--octo-purple-200)` | `OctoColorPrimitives.Purple200` | `OctoColorPrimitives.purple200` |
| 300 | `#C187F0` | `var(--octo-purple-300)` | `OctoColorPrimitives.Purple300` | `OctoColorPrimitives.purple300` |
| 400 | `#B36CEC` | `var(--octo-purple-400)` | `OctoColorPrimitives.Purple400` | `OctoColorPrimitives.purple400` |
| 500 | `#914ACF` | `var(--octo-purple-500)` | `OctoColorPrimitives.Purple500` | `OctoColorPrimitives.purple500` |
| 600 | `#782EB8` | `var(--octo-purple-600)` | `OctoColorPrimitives.Purple600` | `OctoColorPrimitives.purple600` |
| 700 | `#6716A9` | `var(--octo-purple-700)` | `OctoColorPrimitives.Purple700` | `OctoColorPrimitives.purple700` |
| 800 | `#4B107C` | `var(--octo-purple-800)` | `OctoColorPrimitives.Purple800` | `OctoColorPrimitives.purple800` |
| 900 | `#300A4F` | `var(--octo-purple-900)` | `OctoColorPrimitives.Purple900` | `OctoColorPrimitives.purple900` |
| 950 | `#140226` | `var(--octo-purple-950)` | `OctoColorPrimitives.Purple950` | `OctoColorPrimitives.purple950` |

#### magenta

| Step | Value | Web | Android | iOS |
|---|---|---|---|---|
| 25 | `#FEF0FB` | `var(--octo-magenta-25)` | `OctoColorPrimitives.Magenta25` | `OctoColorPrimitives.magenta25` |
| 50 | `#FDE2F6` | `var(--octo-magenta-50)` | `OctoColorPrimitives.Magenta50` | `OctoColorPrimitives.magenta50` |
| 100 | `#F9C5ED` | `var(--octo-magenta-100)` | `OctoColorPrimitives.Magenta100` | `OctoColorPrimitives.magenta100` |
| 200 | `#F5AFE6` | `var(--octo-magenta-200)` | `OctoColorPrimitives.Magenta200` | `OctoColorPrimitives.magenta200` |
| 300 | `#EB53CB` | `var(--octo-magenta-300)` | `OctoColorPrimitives.Magenta300` | `OctoColorPrimitives.magenta300` |
| 400 | `#DC41BB` | `var(--octo-magenta-400)` | `OctoColorPrimitives.Magenta400` | `OctoColorPrimitives.magenta400` |
| 500 | `#C1179D` | `var(--octo-magenta-500)` | `OctoColorPrimitives.Magenta500` | `OctoColorPrimitives.magenta500` |
| 600 | `#9E1381` | `var(--octo-magenta-600)` | `OctoColorPrimitives.Magenta600` | `OctoColorPrimitives.magenta600` |
| 700 | `#7A0F64` | `var(--octo-magenta-700)` | `OctoColorPrimitives.Magenta700` | `OctoColorPrimitives.magenta700` |
| 800 | `#660C53` | `var(--octo-magenta-800)` | `OctoColorPrimitives.Magenta800` | `OctoColorPrimitives.magenta800` |
| 900 | `#38072E` | `var(--octo-magenta-900)` | `OctoColorPrimitives.Magenta900` | `OctoColorPrimitives.magenta900` |
| 950 | `#1C0216` | `var(--octo-magenta-950)` | `OctoColorPrimitives.Magenta950` | `OctoColorPrimitives.magenta950` |

### Contrast

Ratios follow WCAG 2.x. Normal text needs at least 4.5:1 (AA); large text and icons need 3:1. Transparent tokens are computed over white.

## Typography

One font family, JetBrains Mono Nerd Font Mono (in Canva: JetBrains Mono), with 13 text styles. Monospace glyphs are wider than Open Sans, so sizes are about 10% smaller than the Figma export. Use a text style as a whole; do not assemble size and weight yourself.

| Style | Weight | Size | Line height | Letter spacing | Use | Web class | Android | iOS |
|---|---|---|---|---|---|---|---|---|
| `display/display-large` | 700 | 32 | 36 | -0.4 | The single loudest number or word on a screen, when nothing else should compete with it. | `.octo-text-display-large` | `octoTextDisplayLarge` | `OCTO.textDisplayLarge` |
| `display/display` | 700 | 25 | 28 | -0.3 | A page title that stands alone, with no larger element above it. | `.octo-text-display` | `octoTextDisplay` | `OCTO.textDisplay` |
| `heading/heading-large` | 700 | 22 | 26 | -0.2 | A heading that needs to sit one step above heading-medium. | `.octo-text-heading-large` | `octoTextHeadingLarge` | `OCTO.textHeadingLarge` |
| `heading/heading-medium` | 700 | 18 | 22 | -0.1 | Titles of screens, cards, sheets, and list groups. | `.octo-text-heading-medium` | `octoTextHeadingMedium` | `OCTO.textHeadingMedium` |
| `heading/heading-small` | 700 | 16 | 18 | 0 | Titles of screens, cards, sheets, and list groups. | `.octo-text-heading-small` | `octoTextHeadingSmall` | `OCTO.textHeadingSmall` |
| `body/body-large` | 400 | 14 | 22 | 0 | Paragraphs, and anything the user types into a field. | `.octo-text-body-large` | `octoTextBodyLarge` | `OCTO.textBodyLarge` |
| `body/body-large-bold` | 700 | 14 | 22 | 0 | A stressed phrase inside body-large text. Not a substitute for a heading. | `.octo-text-body-large-bold` | `octoTextBodyLargeBold` | `OCTO.textBodyLargeBold` |
| `body/body` | 400 | 13 | 18 | 0.15 | Secondary running text: descriptions, helper copy, fine print. | `.octo-text-body` | `octoTextBody` | `OCTO.textBody` |
| `body/body-bold` | 600 | 13 | 18 | 0.15 | A stressed phrase inside body text, such as an amount in a sentence. | `.octo-text-body-bold` | `octoTextBodyBold` | `OCTO.textBodyBold` |
| `label/label-large` | 600 | 14 | 22 | 0 | Section headings, primary buttons, large tappable rows. | `.octo-text-label-large` | `octoTextLabelLarge` | `OCTO.textLabelLarge` |
| `label/label-medium` | 600 | 13 | 18 | 0.15 | Standard buttons, tabs, chips, form field labels, bottom navigation. | `.octo-text-label-medium` | `octoTextLabelMedium` | `OCTO.textLabelMedium` |
| `label/label-small` | 600 | 11 | 15 | 0.25 | Badges, tags, dense table headers, overline text above a title. | `.octo-text-label-small` | `octoTextLabelSmall` | `OCTO.textLabelSmall` |
| `caption/caption` | 400 | 11 | 15 | 0.25 | Timestamps, footnotes, image captions, metadata, input helper and error text. | `.octo-text-caption` | `octoTextCaption` | `OCTO.textCaption` |

### Font variables

| Variable | Value | Web | Android | iOS |
|---|---|---|---|---|
| `font-weight/regular` | 400 | `var(--octo-type-font-weight-regular)` | `octoTypeFontWeightRegular` | `OCTO.typeFontWeightRegular` |
| `font-weight/semibold` | 600 | `var(--octo-type-font-weight-semibold)` | `octoTypeFontWeightSemibold` | `OCTO.typeFontWeightSemibold` |
| `font-weight/bold` | 700 | `var(--octo-type-font-weight-bold)` | `octoTypeFontWeightBold` | `OCTO.typeFontWeightBold` |
| `font-family/brand` | JetBrains Mono Nerd Font Mono | `var(--octo-type-font-family-brand)` | `octoTypeFontFamilyBrand` | `OCTO.typeFontFamilyBrand` |
| `font-family/latin` | Playball | `var(--octo-type-font-family-latin)` | `octoTypeFontFamilyLatin` | `OCTO.typeFontFamilyLatin` |

## Space

A spacing ladder for padding, gap, and margin. Every step is a multiple of 4 except `3xs`.

| Token | Value (px) | Use | Web | Android | iOS |
|---|---|---|---|---|---|
| `none` | 0 | No gap. Elements that touch. | `var(--octo-space-none)` | `octoSpaceNone` | `OCTO.spaceNone` |
| `3xs` | 2 | Hairline gap. The only step that is not a multiple of 4. | `var(--octo-space-3xs)` | `octoSpace3xs` | `OCTO.space3xs` |
| `2xs` | 4 | Tight gap inside a component (icon to label). | `var(--octo-space-2xs)` | `octoSpace2xs` | `OCTO.space2xs` |
| `xs` | 8 | Gap between closely related elements. | `var(--octo-space-xs)` | `octoSpaceXs` | `OCTO.spaceXs` |
| `sm` | 12 | Compact component padding. | `var(--octo-space-sm)` | `octoSpaceSm` | `OCTO.spaceSm` |
| `md` | 16 | Screen horizontal margin, card padding, default gap between related blocks. | `var(--octo-space-md)` | `octoSpaceMd` | `OCTO.spaceMd` |
| `lg` | 20 | Roomy component padding. | `var(--octo-space-lg)` | `octoSpaceLg` | `OCTO.spaceLg` |
| `xl` | 24 | Gap between sections. | `var(--octo-space-xl)` | `octoSpaceXl` | `OCTO.spaceXl` |
| `2xl` | 28 | Large component padding. Prefer xl or 3xl when possible. | `var(--octo-space-2xl)` | `octoSpace2xl` | `OCTO.space2xl` |
| `3xl` | 32 | Gap between groups of sections. | `var(--octo-space-3xl)` | `octoSpace3xl` | `OCTO.space3xl` |
| `4xl` | 36 | Large block padding. | `var(--octo-space-4xl)` | `octoSpace4xl` | `OCTO.space4xl` |
| `5xl` | 40 | Large section spacing. | `var(--octo-space-5xl)` | `octoSpace5xl` | `OCTO.space5xl` |
| `6xl` | 48 | Page-level spacing. | `var(--octo-space-6xl)` | `octoSpace6xl` | `OCTO.space6xl` |
| `7xl` | 56 | Page-level spacing. | `var(--octo-space-7xl)` | `octoSpace7xl` | `OCTO.space7xl` |
| `8xl` | 64 | Page-level spacing. | `var(--octo-space-8xl)` | `octoSpace8xl` | `OCTO.space8xl` |
| `9xl` | 72 | Page-level spacing. | `var(--octo-space-9xl)` | `octoSpace9xl` | `OCTO.space9xl` |
| `10xl` | 80 | Layout-level spacing on large layouts. Not for component padding. | `var(--octo-space-10xl)` | `octoSpace10xl` | `OCTO.space10xl` |
| `11xl` | 96 | Layout-level spacing on large layouts. Not for component padding. | `var(--octo-space-11xl)` | `octoSpace11xl` | `OCTO.space11xl` |
| `12xl` | 128 | Layout-level spacing on large layouts. Not for component padding. | `var(--octo-space-12xl)` | `octoSpace12xl` | `OCTO.space12xl` |

## Radius

Corner rounding levels. `full` is 9999 so corners always meet, for buttons, pills, and avatars.

| Token | Value (px) | Use | Web | Android | iOS |
|---|---|---|---|---|---|
| `none` | 0 | No rounding. Full-bleed surfaces, dividers, anything that meets the screen edge. | `var(--octo-radius-none)` | `octoRadiusNone` | `OCTO.radiusNone` |
| `xs` | 4 | Badges, tags, small indicators. | `var(--octo-radius-xs)` | `octoRadiusXs` | `OCTO.radiusXs` |
| `sm` | 8 | Inputs, chips, thumbnails. | `var(--octo-radius-sm)` | `octoRadiusSm` | `OCTO.radiusSm` |
| `md` | 12 | Cards, list items. | `var(--octo-radius-md)` | `octoRadiusMd` | `OCTO.radiusMd` |
| `lg` | 16 | Large cards, containers. | `var(--octo-radius-lg)` | `octoRadiusLg` | `OCTO.radiusLg` |
| `xl` | 20 | A large container that needs to read softer than lg. | `var(--octo-radius-xl)` | `octoRadiusXl` | `OCTO.radiusXl` |
| `2xl` | 24 | Bottom sheet top corners, dialogs, popups. | `var(--octo-radius-2xl)` | `octoRadius2xl` | `OCTO.radius2xl` |
| `3xl` | 28 | Hero containers, featured panels. | `var(--octo-radius-3xl)` | `octoRadius3xl` | `OCTO.radius3xl` |
| `4xl` | 32 | Large containers on wide layouts. | `var(--octo-radius-4xl)` | `octoRadius4xl` | `OCTO.radius4xl` |
| `5xl` | 40 | Extra-large containers and panels. | `var(--octo-radius-5xl)` | `octoRadius5xl` | `OCTO.radius5xl` |
| `6xl` | 48 | Oversized surfaces on wide layouts. | `var(--octo-radius-6xl)` | `octoRadius6xl` | `OCTO.radius6xl` |
| `full` | 9999 | Buttons, pills, search fields, avatars, switches. Larger than any component, so corners always meet. | `var(--octo-radius-full)` | `octoRadiusFull` | `OCTO.radiusFull` |

## Elevation

Six shadows, all black at 10%. Two directions (**below** and **above**), one even (**circular**), each in two strengths.

| Token | X | Y | Blur | Use | Web | Android | iOS |
|---|---|---|---|---|---|---|---|
| `elevation/below/default` | 0 | 2 | 8 | Shadow falls downward: cards, sheets, and elements lifted off the page. | `var(--octo-shadow-below-default)` | `octoShadowBelowDefault` | `OCTO.shadowBelowDefault` |
| `elevation/below/bold` | 0 | 4 | 12 | Shadow falls downward: cards, sheets, and elements lifted off the page. | `var(--octo-shadow-below-bold)` | `octoShadowBelowBold` | `OCTO.shadowBelowBold` |
| `elevation/circular/default` | 0 | 0 | 8 | Shadow spreads evenly on all sides: round buttons and floating elements. | `var(--octo-shadow-circular-default)` | `octoShadowCircularDefault` | `OCTO.shadowCircularDefault` |
| `elevation/circular/bold` | 0 | 0 | 12 | Shadow spreads evenly on all sides: round buttons and floating elements. | `var(--octo-shadow-circular-bold)` | `octoShadowCircularBold` | `OCTO.shadowCircularBold` |
| `elevation/above/default` | 0 | -2 | 8 | Shadow falls upward: bottom bars and sheets attached to the bottom of the screen. | `var(--octo-shadow-above-default)` | `octoShadowAboveDefault` | `OCTO.shadowAboveDefault` |
| `elevation/above/bold` | 0 | -4 | 12 | Shadow falls upward: bottom bars and sheets attached to the bottom of the screen. | `var(--octo-shadow-above-bold)` | `octoShadowAboveBold` | `OCTO.shadowAboveBold` |

## Gradient

Seven gradients. Every stop references a semantic token, so colors follow when a token changes. Angles use the CSS direction: 0° is up, 90° is right.

| Token | Angle | Stops | Web | Android | iOS |
|---|---|---|---|---|---|
| `shimmer/default` | 90° | 0% `bg/neutral/bold` (#F0F0F0); 50% `bg/neutral/bolder` (#DBDCDE); 100% `bg/neutral/bold` (#F0F0F0) | `var(--octo-gradient-shimmer-default)` | `octoGradientShimmerDefault` | `OCTO.gradientShimmerDefault` |
| `shimmer/inverse` | 90° | 0% `bg/neutral/default` (#FFFFFF); 50% `bg/neutral/bolder` (#DBDCDE); 100% `bg/neutral/default` (#FFFFFF) | `var(--octo-gradient-shimmer-inverse)` | `octoGradientShimmerInverse` | `OCTO.gradientShimmerInverse` |
| `neutral` | 134° | 0% `bg/neutral/default` (#FFFFFF); 100% `bg/neutral/bold` (#F0F0F0) | `var(--octo-gradient-neutral)` | `octoGradientNeutral` | `OCTO.gradientNeutral` |
| `brand/subtle` | 127° | 0% `bg/primary` (#FFFFFF); 100% `bg/brand/subtle` (#FFCCCC) | `var(--octo-gradient-brand-subtle)` | `octoGradientBrandSubtle` | `OCTO.gradientBrandSubtle` |
| `brand/default` | 135° | 0% `bg/brand/default` (#F55753); 100% `bg/brand/bold` (#AB0000) | `var(--octo-gradient-brand-default)` | `octoGradientBrandDefault` | `OCTO.gradientBrandDefault` |
| `brand/bold` | 135° | 0% `bg/brand/default` (#F55753); 100% `bg/brand/bolder` (#780000) | `var(--octo-gradient-brand-bold)` | `octoGradientBrandBold` | `OCTO.gradientBrandBold` |
| `brand/bolder` | 135° | 0% `bg/brand/bold` (#AB0000); 100% `bg/brand/bolder` (#780000) | `var(--octo-gradient-brand-bolder)` | `octoGradientBrandBolder` | `OCTO.gradientBrandBolder` |

## Code blocks (slides)

Code on slides uses a Monokai-style theme, not the semantic tokens above (Budi's preference, 10 Dec 2026). It applies to code blocks only; every other slide element keeps the semantic tokens. Values as used on the DevFest deck (Canva 9 and 17):

| Role | Value | Contrast on #272822 |
|---|---|---|
| Block background | `#272822` | |
| Block border | `#1E1E1E`, about 3.7 px, same rounded shape as other cards | |
| Default text, punctuation | `#F8F8F2` | 13.9:1 |
| Comments | `#959077` | 4.6:1 |
| Annotations (`@Preview`, `@Composable`), function and type names | `#A6E22E` | 9.6:1 |
| Operators and control keywords (`=`, `::`, `if`, `else`) | `#FF4689` | 4.6:1 |
| Strings | `#E6DB74` | 10.4:1 |
| Declaration keywords and literals (`fun`, `private fun`, `class`, `true`) | `#66D9EF` | 9.0:1 |
| Numbers (`1.5f`) | `#AE81FF` | 5.2:1 |

- Font: JetBrains Mono, regular weight, 22 to 26 px on a 1920 x 1080 slide; keep indentation with spaces.
- Every color passes 4.5:1 on the background.
- Bold and the full-stop rule for slide text do not apply inside code.

## Usage

### Rules

1. **Use semantic, not primitive.** Primitives are for the foundation internals only.
2. **Space and radius names contain no numbers.** `octoSpaceMd`, not `space16`.
3. **Names must match codeSyntax in Figma.** If they differ, it is a bug. Report it.
4. **Do not edit generated files.** A new version overwrites the whole file. Make changes in Figma.

### Web

```css
.card {
  color: var(--octo-fg-primary);
  padding: var(--octo-space-md);
  border-radius: var(--octo-radius-md);
  box-shadow: var(--octo-shadow-below-default);
  background: var(--octo-gradient-brand-default);
}
```

```html
<p class="octo-text-body">Saldo</p>
<h2 class="octo-text-heading-large">Ringkasan</h2>
```

`tokens.css` holds the custom properties on `:root`. The `.octo-text-*` classes already include font, weight, size, line-height, and tracking. Place `tokens.css` in the web app root folder (adjust to the repo structure).

### Android

```kotlin
Text("Saldo", color = octoFgPrimary, style = octoTextBody)
Box(
    Modifier
        .padding(octoSpaceMd)
        .background(octoBgSecondary, RoundedCornerShape(octoRadiusMd))
)
```

```xml
<View
    android:background="@color/octo_bg_secondary"
    android:padding="@dimen/octo_space_md" />
```

Notes: text styles do not set `fontFamily`, so apply JetBrains Mono Nerd Font Mono from the app theme. `OctoShadow` and `OctoGradient` hold data (offset, blur, angle, stops); the modifiers are built in the app.

| File | Place in |
|---|---|
| `OctoColorTokens.kt`, `OctoRadiusTokens.kt`, `OctoSpaceTokens.kt`, `OctoElevationTokens.kt`, `OctoTypographyTokens.kt`, `OctoEffectTokens.kt` | `core/ui/src/main/java/id/co/cimbniaga/core/ui/tokens/` |
| `octo_semantic_colors.xml`, `octo_radius.xml`, `octo_space.xml`, `octo_elevation.xml` | `core/ui/src/main/res/values/` |

### iOS

```swift
Text("Saldo").foregroundColor(OCTO.fgPrimary)
VStack {}
    .padding(OCTO.spaceMd)
    .background(OCTO.bgSecondary)
    .cornerRadius(OCTO.radiusMd)
```

```swift
let s = OCTO.textBody
Text("Saldo")
    .font(.custom(s.family, size: s.size).weight(s.weight))
    .tracking(s.tracking)
    .lineSpacing(s.lineHeight - s.size)

let sh = OCTO.shadowBelowDefault
view.shadow(color: sh.color, radius: sh.blur / 2, x: 0, y: sh.offsetY)
```

Notes: every token lives in the `OCTO` namespace (module `OctoInkCore`). Radius `full` = 9999: the corner clamps to a pill.

| File | Place in |
|---|---|
| `Octo*Tokens.swift` | `SharedPackages/OctoInk/Sources/OctoInkCore/Sources/Tokens/` |

## Status

Locked as beta in Figma. Names and values are fixed, but no app uses the foundation in production yet.

| Ready | Area | Details |
|---|---|---|
| Yes | Color | 121 primitives and 99 semantic tokens (Light mode: fg, bg, border, effect) |
| Yes | Typography | 26 variables and 13 text styles |
| Yes | Space, Radius, Elevation | 19, 12, and 6 tokens; single layer, named with t-shirt sizes |
| Yes | Shadow and Gradient | 6 shadows and 7 gradients, stops reference semantic tokens |
| No | Dark mode | Semantic has one mode so far (Light) |
| No | Safe-area grids | Layout guidance for designers, not a token yet |
| No | Ring focus | Design reference only: use the system default focus |
| No | Component tokens | Button, card, and so on are not available yet |
| No | Android Gradle build | The Kotlin has not been tested with a full build. Report any error that appears |

### Version history

**0.1.0-beta.2** (3 Nov 2026)
- Android and iOS files split per Figma collection: Radius, Space, Elevation.
- Identifier and resource names unchanged.

**0.1.0-beta.1** (3 Nov 2026)
- First beta foundation: color (primitive and semantic), radius, space, elevation, typography, shadow, and gradient.
