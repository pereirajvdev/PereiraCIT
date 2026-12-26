# PereiraCIT

PereiraCIT is a modified and improved fork of [CIT Reborn](https://github.com/pereirajvdev/CIT-Reborn), a client-side Fabric mod that adds support for OptiFine's Custom Item Textures (CIT) format.

This fork is maintained by [pereirajvdev](https://github.com/pereirajvdev). The original project and its developers retain credit for their historical work; PereiraCIT identifies the subsequent fork and modifications. It also builds on work from [CIT Resewn](https://github.com/SHsuperCM/CITResewn).

Repository: https://github.com/pereirajvdev/PereiraCIT

## Supported properties

- `type=item`, `type=armor`, `type=elytra`, `type=enchantment`
- `items`, `matchItems`
- `model`, `model.<name>` (item)
- `tile`, `tiles`, `texture`, `texture.<name>` (item)
- `texture.<name>` (armor)
- `texture`, `blend`, `speed`, `rotation`, `layer`, `duration` (enchantment)
- `weight`
- `damage`, `damaged`, `stackSize`
- `enchantments`, `enchantmentIDs`, `enchantmentLevels`
- `potion`, `unbreakable`
- `nbt.*`, `components.*` (alias: `component.*`)

## License and credits

PereiraCIT is derived from CIT Reborn. The original [LICENSE](LICENSE) is preserved, along with the original project's source and historical attribution. The fork's current maintainer is pereirajvdev; this does not replace the original authorship of inherited code.

Thanks to [SHsuperCM](https://github.com/SHsuperCM/) for the development of [CIT Resewn](https://modrinth.com/mod/cit-resewn), whose source code CIT Reborn was based on.
