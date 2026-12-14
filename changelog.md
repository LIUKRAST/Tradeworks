Changes
- Forge 1.20.1 gets the same features and fixes as Tradeworks 1.0.8 for NeoForge 1.21.1, including the 1.0.7 fixes for structure rotation

Dependencies
- Requires Forge 47.4 or newer
- Works with Create 6.0.8 and newer
- Bundles Compat Manager and Constants Manager

Fixes
- Items on shelves were drawn bigger than before 1.0.6; they are back to the same size as on a depot ([#9](https://github.com/LIUKRAST/Tradeworks/issues/9))
- The item in the top right slot of a Side Shelf was pushed towards the back ([#10](https://github.com/LIUKRAST/Tradeworks/issues/10))
- Flat items on shelves face the player again, and on Side Shelves they follow the shelf
- Shelves placed by structures or schematics, moved, or rotated could draw their items in the wrong direction until the next update

Other changes
- Blocks are registered without Registrate; ids, recipes, models and tags are unchanged
