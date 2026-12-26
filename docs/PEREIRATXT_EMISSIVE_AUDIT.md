# PereiraTXT emissive compatibility audit

## Environment checked

- Minecraft 1.21.4
- Fabric Loader 0.16.10
- Fabric API 0.119.4+1.21.4
- PereiraCIT / CIT Reborn 0.6.0
- Java 21
- Source pack: `C:\Users\User\Downloads\mine\textura`

The upstream release page identifies CIT Reborn 0.6.0 as a Minecraft 1.21.4 Fabric release and says its base was reworked from CIT Resewn 1.2.2. The checked upstream tag `v0.6.0+1.21.4` contains no emissive property, suffix, loader, or renderer implementation. The mod registers item, armor, elytra, and enchantment CIT types only.

References: [CIT Reborn 0.6.0 release](https://github.com/pereirajvdev/CIT-Reborn/releases/tag/v0.6.0+1.21.4), [Modrinth version metadata](https://modrinth.com/mod/cit-reborn-mod/version/0.6.0).

## Emissive support finding

`assets/minecraft/optifine/emissive.properties` in PereiraTXT contains `suffix.emissive=_e`. That is an OptiFine convention; CIT Reborn 0.6.0 does not read it. The pack contains **zero PNGs ending in `_e.png`**, including no sword or totem masks. Therefore neither the configuration nor currently supplied images can produce emissive pixels.

Minecraft 1.21.4 exposes an `ENTITY_TRANSLUCENT_EMISSIVE` render layer, but that alone does not make CIT Reborn emissive: a CIT-specific path must discover the overlay image, stitch/use it with the selected CIT model, and submit an additional render layer at full brightness. The current code has no such path. The available Minecraft API confirms a possible low-level building block, not compatibility already provided by CIT Reborn. See the [1.21.4 Yarn `RenderLayer` reference](https://maven.fabricmc.net/docs/yarn-1.21.4%2Bbuild.8/net/minecraft/client/render/RenderLayer.html).

CIT Resewn documentation and the cited compatibility notes also distinguish CIT from emissive support supplied by other rendering mods; those integrations are not evidence that CIT Reborn 0.6.0 supports emissive CIT items. No extra mod was added.

**Result:** emissive rendering for personalized swords and totems is not implemented or visually verified. No images were brightened, copied, or relabeled as emissive. A real validation needs authored alpha masks for at least one sword rule and the totem rule, plus a PereiraCIT rendering implementation that consumes those masks. The current pack does not provide the test inputs.

## Root causes and corrections

### `Unknown type` / `Unknown type @L1`

`@L1` is the parser's source location suffix (“line 1”), not part of the CIT type. In the first `runClient` launch, the type registry was empty because Loom's development launcher ran the root mod from source but did not load the `defaults` jar embedded in the distributable. The resource pack's normal `type=item` and `type=armor` entries consequently failed exactly like unsupported types.

The root `build.gradle` now makes the `runClient` task depend on `:defaults:remapJar` and copies that jar to `run/mods` before launch. The running client then listed `citreborn-defaults 0.6.0`, registered the built-in types, and reported zero `Unknown type` messages. The distributable still embeds defaults through the existing `include` configuration.

This is a development-launcher packaging issue, not evidence that OptiFine's emissive suffix is supported.

### Invalid resource paths

The original client log identified path components containing `%` and `+`, a space in `firework_rocket bk.png`, and macOS `.DS_Store` files. Minecraft 1.21.4 rejects those characters in resource identifiers. In the extracted pack, names were normalized without changing PNG pixels:

- `gapple4+`, `gapple8+`, `gapple16+`, `gapple32+` property basenames became `gapple4_plus`, `gapple8_plus`, `gapple16_plus`, `gapple32_plus`.
- Durability folders using `20%`, `40%`, and `80%` became `_20_percent`, `_40_percent`, and `_80_percent` forms, including the Netherite variants.
- `firework_rocket bk.png` became `firework_rocket_bk.png`.
- `.DS_Store` metadata files were removed from the pack.

### CIT syntax and missing texture references

The first clean pack load with the type registry present exposed three actual format mismatches:

- CIT Reborn's `ConditionItems` splits lists on whitespace, so `matchItems=a | b` generated a null item for `|`. The pack's item lists were changed to the equivalent OR list `matchItems=a b`.
- `TypeArmor` in this release consumes `texture` keys, not `tile`; armor CIT entries were translated from `tile=` to `texture=`. Item icon CITs retain `tile=` because `TypeItem` accepts it.
- `totems/allay.properties` named `ody.png`, but the provided image beside it is `allay.png`. The property now points to that existing image.

## Validation performed

`gradlew.bat runClient --no-daemon` was run with `file/textura` selected and the current extracted pack staged in `run/resourcepacks/textura`. The final startup log showed the resource pack loaded and reported:

| Check | Final result |
|---|---:|
| `Unknown type` | 0 |
| Unknown CIT conditions | 0 |
| CIT parse failures | 0 |
| Invalid resource paths | 0 |
| Null item registry references | 0 |
| `_e.png` files available for emissivity | 0 |

This verifies resource discovery and configuration parsing. It does **not** prove visual CIT matching or rendering. A sword and totem were not visually tested in a dark world because the pack has no emissive masks and PereiraCIT 0.6.0 has no emissive CIT renderer. The unrelated missing `particle` reference for `minecraft:end_crystal#inventory` and the non-square `loli.png` mip warning remain visible in vanilla warnings; neither is an emissive test result.

## Output pack

The original archive was left untouched. A corrected archive was generated from the extracted folder as `PereiraTXT_CIT_Reborn_compatible.zip` next to it. The extracted folder remains the source of truth for the fixes.

## Manual next step for a real emissive test

After emissive CIT support exists and alpha masks are authored, add masks beside the selected base CIT textures using the documented configured suffix, for example `02_e.png` for the sword rule that selects `02.png` and `allay_e.png` for the totem rule that selects `allay.png`. Then test the specifically named sword and totem in a dark world and record their selected model plus emitted pixels. These example files are not present in this pack and the names alone do not make them emissive today.
