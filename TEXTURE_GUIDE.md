# How to Create Custom Peashooter Textures

To make your Peashooter look exactly like Plants vs Zombies, you need to create custom texture images.

## What You Need

You need to create 2 PNG image files (16x16 pixels each):

1. **peashooter_stem.png** - The green stem/body
2. **peashooter_head.png** - The round green head with a mouth

## Where to Put Them

Save these files in:
```
src/main/resources/assets/minecraft-hacks/textures/block/
```

## How to Create Them

### Option 1: Download PvZ Sprites
1. Search Google Images for "Plants vs Zombies Peashooter sprite sheet"
2. Download and crop out the Peashooter
3. Resize to 16x16 pixels using an image editor (Paint, GIMP, Photoshop, etc.)
4. Save as PNG with transparency

### Option 2: Paint Your Own
1. Open Microsoft Paint or any image editor
2. Create a 16x16 pixel image
3. Draw a simple green plant:
   - **peashooter_stem.png**: Vertical green stripes (like a cactus)
   - **peashooter_head.png**: Green with darker pixels for a mouth/face
4. Save as PNG

### Option 3: Use Online Pixel Art Tools
1. Go to https://www.pixilart.com/draw or https://www.piskelapp.com/
2. Set canvas to 16x16 pixels
3. Draw your Peashooter textures
4. Export as PNG

## Quick and Easy Colors

For a Plants vs Zombies look:
- **Bright green**: #22C55E or #10B981
- **Dark green**: #166534 (for shadows/mouth)
- **Light green**: #86EFAC (for highlights)

## Example Pattern

For **peashooter_stem.png** (16x16):
- Make vertical columns of bright green with darker green edges
- Add some texture with slightly lighter/darker pixels

For **peashooter_head.png** (16x16):
- Fill with bright green
- Add 3-4 dark pixels in the middle for a mouth
- Add 1-2 lighter pixels on top for shine

## After Creating the Textures

1. Save both PNG files in `src/main/resources/assets/minecraft-hacks/textures/block/`
2. Run `./gradlew.bat copyToMods` to rebuild
3. Restart Minecraft to see your custom textures!
