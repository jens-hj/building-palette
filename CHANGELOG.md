# Changelog

## 0.2.0

For Minecraft 1.21.1 on NeoForge.

- Create item vaults store building material as full blocks. Slabs, stairs, steps, corners and any other shape put into a vault by funnels, chutes, packagers or anything else become blocks of the same material, with nothing rounded away, and join the stack that is already there. A vault holds one partly filled stack per material at most.
- Shapes already in a vault are gathered into blocks the next time the vault is loaded or changes size.
- Take material out as blocks and change its shape with Alt + scroll. Vaults carried on contraptions keep what they hold until they are placed again.

## 0.1.0

For Minecraft 1.21.1 and 26.3, on Fabric and NeoForge. First stable release.

- Fixed a server crash when a Create belt or another machine compared two shapes of the same material, for example a storage-sized stack of slabs against its full blocks. Worlds that crashed on loading such a machine load again.
- Building Palette leaves alpha. Versions are now plain numbers on the release channel.

## 0.1.0-alpha.30

For Minecraft 1.21.1 and 26.3, on Fabric and NeoForge.

- Built and tested against Offgrid 1.0.7, which is now the minimum Offgrid version. Clutter No More stays at 3.1.3.
- No gameplay changes. If sand or Sophisticated Storage barrels replace the block you click instead of landing beside it, that is Create: Food 3.1.0's block conversion; see the compatibility notes for the config switch.

## 0.1.0-alpha.29

For Minecraft 1.21.1 on NeoForge.

- Create Aeronautics and Sable physics bodies land on the occupied parts of combined blocks, including glass. Open halves and missing corners stay open. Existing builds pick up the fix when their chunks load.

## 0.1.0-alpha.28

For Minecraft 1.21.1 and 26.3, on Fabric and NeoForge. Supersedes the 1.21.1 NeoForge alpha.27.1 patch.

- Sophisticated Backpacks' tool swapper selects tools for the material you aim at inside combined blocks, including when switching between wood, stone, and dirt in the same block. Supported on NeoForge 1.21.1/26.3 and with the Sophisticated Backpacks Fabric port on 1.21.1.
- All four builds share alpha.28. Fabric 26.3 is a version-alignment release; no Sophisticated Backpacks Fabric port is published for that Minecraft version.

## 0.1.0-alpha.27.1

For Minecraft 1.21.1 on NeoForge.

- Sophisticated Backpacks' tool swapper now selects tools for the material you aim at inside a combined block, including when switching between wood, stone, and dirt in the same block.

## 0.1.0-alpha.27

For Minecraft 1.21.1 and 26.3, on Fabric and NeoForge.

- NeoForge: Sophisticated Storage sorting now merges fractional building-material leftovers into matching non-full stacks, including slots enlarged by stack upgrades. Sorting preserves exact quantities, memory slots, and excluded slots.
- Manual material merges now respect upgraded storage capacity instead of stopping at a normal palette stack.
- Preserve fractional stairs when sorting completely full upgraded storage.

## 0.1.0-alpha.26

For Minecraft 1.21.1 and 26.3, on Fabric and NeoForge.

- Fix oversized storage withdrawals, including Sophisticated Backpacks with stack upgrades, while preserving all remaining material. Includes normal clicks, right-clicks, shift-clicks, and double-click collection.
- Preserve fractional material when storage mods shrink oversized merged stacks.
- Supersedes the 1.21.1-only alpha.25.2 patch with the shared alpha.26 release number.

## 0.1.0-alpha.25.2

Minecraft 1.21.1 builds only.

- Fix crashing when taking building materials from oversized storage stacks, including Sophisticated Backpacks with stack upgrades. Clicking takes up to a normal palette stack and preserves the excess in storage; shift-click and double-click collection also preserve it.
- Preserve fractional material when shrinking oversized stacks combined by storage mods.

## 0.1.0-alpha.25.1

Minecraft 1.21.1 builds only.

- First Fabric build for 1.21.1. It needs Fabric Loader 0.19.5 or later, Fabric API, and the 1.21.1 Fabric builds of Clutter No More 3.1.3 and Offgrid 1.0.6. It behaves like the NeoForge build and works with Sodium.
- Picking a block now also searches an equipped Traveler's Backpack on 1.21.1, on both loaders: the stored material swaps into the hotbar, and a held stack that has run out is topped up from the backpack.

## 0.1.0-alpha.25

- **Minecraft 1.21.1 (NeoForge) build only:** first build for 1.21.1, so the mod can join Create-era modpacks. It needs NeoForge 21.1.205 or later and the 1.21.1 builds of Clutter No More 3.1.3 and Offgrid 1.0.6. Everything below works the same as on 26.3, except that Traveler's Backpack is not searched when picking a block.
- Small Offgrid pieces such as end rods can stand on any free half cell of a combined block, also right beside a higher piece. Offgrid centres a piece on the box under the cursor, which in a combined block could land inside a neighbouring piece and refuse the placement; the clicked half cell is now tried as well.
- Pieces can be added to a block that holds an end rod or another non-fence Offgrid piece, or that one reaches into from a neighbouring block, as long as the new cells do not overlap it. Before, any such piece blocked the whole block.

## 0.1.0-alpha.24

- Fix duplicating material through storage mods that keep "item × count" instead of stacks (OmniVault, and the same pattern in AE2 or Refined Storage style mods). A stack with a leftover, such as a block showing **0+**, could come back out as whole pieces. A leftover now belongs to the exact stack it was written for, so however such a mod splits or merges it, material can be rounded down but never created.
- OmniVault networks store every shape as full blocks, plus at most seven loose corners per material. Steps, slabs and partial stacks merge into the block entry instead of taking their own, and nothing is lost on the way in. Drawers, vaults and backpacks are unchanged.
- Fix wooden pieces reshaped back to a native item (corners scrolled to planks, for example) losing their fuel value, which also stopped them stacking with ordinary planks.

## 0.1.0-alpha.23

- A piece can now overlap existing material of the same kind in its block, as long as the overlap is only part of both: a step laid across another step makes an L. You only spend the cells it adds.
- Offgrid fences, walls, panes, bars, and chains can share a block with any shape, as long as part of them stays visible: corners, stairs, a block missing one corner, or mixed materials. Offgrid's rules that they run along stairs and steps and are never notched are lifted, for native slabs and stairs too. A full block is still refused.
- Fix combined pieces showing no breaking cracks while mined. Only the aimed part cracks.

## 0.1.0-alpha.22

- Fix breaking a step, vertical step, or vertical slab dropping no material. Clutter No More's own drops for these shapes were skipped, and since alpha.20 single steps are stored as Clutter No More blocks. This also happened with an Offgrid fence inside the step.
- Steps and slabs can now be placed into a block that already holds an Offgrid fence, wall, pane, or bars, so fence-then-step works like step-then-fence. A piece that couldn't hold the fence (a lone corner, a full block, or mixed materials) is refused instead of destroying it.

## 0.1.0-alpha.21

- Offgrid fences, walls, panes, and bars can now stand anywhere in a block holding a step, including a lone post beside an upper step or a fence crossing under it. Offgrid normally only allows them when they run along the step. The part overlapping the step is cut away as usual. Stairs keep Offgrid's own rules.

## 0.1.0-alpha.20

- Fix Offgrid fences, walls, panes, and bars not fitting into a block that holds a single step. A block with one piece of one material (a step, vertical step, slab, or vertical slab) is now stored as that material's normal block, so Offgrid can blocklog into it like any other step or slab. Mixed materials and other shapes still use a combined block; existing ones convert the next time you place or mine in them.
- Middle-click refills the held stack when it lacks material for the picked shape, such as a full block showing **0+**. It pulls the same material from your inventory first, then your equipped Traveler's Backpack, up to 64 blocks' worth. Stacks with enough material are left alone.
- Fix middle-click sometimes selecting a different hotbar slot with an identical stack after reshaping the held material.

## 0.1.0-alpha.19

- NeoForge: accept NeoForge 26.3.0.76 and newer instead of requiring 26.3.0.102, so the mod loads in packs that stay on 26.3.0.101 because 26.3.0.102 breaks Puzzles Lib. Fabric and gameplay are unchanged.

## 0.1.0-alpha.18

- Replace the icon with a flat isometric design. The Modrinth icon animates through the full block, slab, step, and corner, then mixed-material combinations; the jar uses a still frame. Gameplay is unchanged.

## 0.1.0-alpha.17

- Add native NeoForge support for Minecraft 26.3 alongside Fabric, with separate loader-specific jars and dependencies.
- Share material accounting, placement, inventory, mining, recipes, configuration, and saved data between loaders.
- Render NeoForge combined parts through chunk terrain models with immutable model data, parent textures, ambient occlusion, tint, and material layers.
- Add NeoForge networking, native Mods-screen settings, pick-block integration, and a transactional Traveler’s Backpack adapter.
- Preserve existing registry IDs, item components, and saved-cell schema.

## 0.1.0-alpha.16

- Support Clutter No More 3.1.3 and Offgrid 1.0.5. Dependencies now accept later patch releases (3.1.x, 1.0.x) instead of one exact version.
- Hook exact multipart drops on vanilla block drops, since Clutter No More 3.1.3 removed the class the previous hook targeted.

## 0.1.0-alpha.15

- Use vanilla selection-outline styling for combined parts by default, preserving the aimed-material shape, opacity, line width, transparency handling, and high-contrast accessibility passes.
- Add an optional combined-part highlight with a saved 0–360° hue slider and live colour preview in Mod Menu. The placement-preview toggle remains independent.
- Test actual vanilla outline submissions against multipart submissions in normal and high-contrast modes, custom hues, native-block isolation, and preference persistence.

## 0.1.0-alpha.14

- Always handle horizontal and vertical quarter steps through Building Palette's multipart placement, including the first piece with precise placement disabled. Native stair placement remains unchanged.
- Allow all four step positions to fill a block or combine different materials, preserving exact quarter-block costs.
- Add server coverage for both step directions, horizontal axes, placement modes, and single/mixed materials, plus real client/server placement-packet regressions.

## 0.1.0-alpha.13

- Reliably refresh lighting and occlusion for existing saved pieces after chunk loading. The previous scheduled-tick hook could run before the chunk's tick container existed.
- Skip lighting notifications and neighbor updates when a loaded piece already has the correct properties.
- Add real saved-world upgrade/reopen tests from the published alpha.10, alpha.11, and alpha.12 jars, covering 510 geometry/material fixtures, partial stacks, player inventories, ender chests, containers, drops, waterlogging, light emission, slab roofs, and editing old combined blocks.
- Add a terrain-rendering regression 80 blocks from the camera with entity distance reduced, beyond the old block-entity renderer's cutoff.

## 0.1.0-alpha.12

- Pick-block finds the pointed material in any inventory shape, preserving the first selected stack. Picking again while holding that material reshapes it to match the target without changing its material balance.
- Support the equipped Traveler's Backpack's normal hotbar/storage swap for material-aware pick-block.
- Choose reusable pieces for compound geometry: steps for diagonal steps, and vertical steps for a rotated stair shape.
- Keep multipart block entities during client mining prediction so remaining materials stay visible, targetable, and mineable.
- Select mined/picked parts using the latest received player aim instead of head rotation from the previous server tick.
- Reject placement intersecting the placing player using the exact added-piece collision shape, while allowing pieces in unoccupied parts of the same grid block.
- Add Efficiency V/Haste II rapid-mining, real shifted-mouse, backpack, two-stage pick, player-collision, and native-versus-combined quartz/blackstone lighting regressions.

## 0.1.0-alpha.11

- Add Mod Menu settings for placement outlines and precise half-grid placement, both off by default. Placement controls synchronize per player to the server.
- Use native placement for native shapes by default, preserving stair facing, halves, and corner connections. Keep exact material costs for slab doubling and auto-connected stairs.
- Reject missed, unsupported, and out-of-range placement hits; hide the preview when aiming into empty space.
- Render combined pieces through the terrain pipeline for per-vertex lighting, ambient occlusion, and Sodium/Iris shader compatibility.
- Match native shape-aware skylight and block-light occlusion, including slab roofs. Refresh light-blocking properties for existing combined blocks when chunks load.
- Stabilize fractional inventory cursor updates and preserve vanilla stack identity comparisons.
- Replace the legacy inventory selector and scroll handler with the same palette order as the hotbar, showing choices above and below the hovered slot.
- Center fractional item models in inventories, the palette, and held-item views.
- Cover every source/destination shape pairing with material-based merging and overflow tests.

## 0.1.0-alpha.10

- Stop invisible multipart carriers from emitting missing-texture break particles alongside the correct material particles.
- Keep the removed material's normal break effect, with a client regression for carrier suppression and oak/stone particle emission.

## 0.1.0-alpha.9

- Support Fabric Loader 0.19.5 instead of unnecessarily requiring 0.20.1.
- Build and validate against Loader 0.19.5 so existing compatible instances can load the mod.

## 0.1.0-alpha.8

- Refine the mixed-material icon with straighter isometric edges and more consistent pixel corners; gameplay is unchanged.

## 0.1.0-alpha.7

- Restore the mixed oak, stone, and turquoise icon with coarser pixels and simpler silhouettes; gameplay is unchanged.

## 0.1.0-alpha.6

- Replace the icon with a clearer pixel-art arrangement of matching oak slab, step, and corner pieces.
- Update the AI disclosure for the image-generated icon; gameplay is unchanged.

## 0.1.0-alpha.5

- Draw the vertical selector as one continuous vanilla hotbar, retaining its thin internal dividers instead of repeating black slot borders.

## 0.1.0-alpha.4

- Replace the floating palette panel with a vertical, looping shape strip rising from the active hotbar slot.
- Use Minecraft's hotbar sprites and selection frame, including resource-pack overrides, with no title.
- Anchor the strip to the hovered inventory slot or offhand slot when those are being changed.

## 0.1.0-alpha.3

- Fix shared GUI atlas entries making the full block and vertical step look like extra corners in the shape palette.
- Give generated shape icons a distinct cache identity for their material and shape.
- Add a client regression checking that every palette shape has a distinct GUI model identity.

## 0.1.0-alpha.2

- Replace the vector-style icon with an original 16×16 pixel-art sprite inspired by the other projects.
- Include the new icon in the mod jar and on the Modrinth page; gameplay is unchanged.

## 0.1.0-alpha.1

- Add Alt-scroll building palette with conserved material balances and up to 512 corners per slot.
- Add half-block-grid multipart placement, mixed materials, explicit stairs, and connected-material mining.
- Add selected-shape ingredient matching, reserved fractional material, and proportional furnace fuel.
- Add native storage, cursor, drag, shift-transfer, hopper, and dropped-stack integration.
- Add model, Minecraft server, and graphical client tests.
