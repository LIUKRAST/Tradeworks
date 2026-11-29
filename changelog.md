Dependencies
- Requires NeoForge 21.1.265 or newer
- Works with Create 6.0.10 and 6.0.11

Fixes
- Items on shelves were drawn bigger than before 1.0.6; they are back to the same size as on a depot ([#9](https://github.com/LIUKRAST/Tradeworks/issues/9))
- The item in the top right slot of a Side Shelf was pushed towards the back ([#10](https://github.com/LIUKRAST/Tradeworks/issues/10))
- Flat items on shelves always faced the same direction since 1.0.7; they face the player again, and on Side Shelves they follow the shelf
- Shelves placed by structures or schematics, moved, or rotated could draw their items in the wrong direction until the next update

Other changes
- Blocks are registered without Registrate; ids, recipes, models and tags are unchanged
- The upside-down English (`en_ud`) translation is no longer generated
