# Alt Sync

Alt Sync is a simple fabric mod, which can sync mods data (LoDs, map data, etc.) between different addresses.

## Supported mods

- Voxy
- Bobby
- Xaero's World Map
- Xaero's Minimap
- VoxelMap
- masa's mods (ItemScroller, Litematica, MiniHUD)

Masa's mods get server data from malilib, so they can't be disabled one by one (with current approach).

## How it works?

When you connect to the server, Alt Sync computes redirected server address based on your config. Then, when supported mods try to get server address, Alt Sync replaces it with the computed one.

## Config

![Config screen](https://cdn.modrinth.com/data/cached_images/ce31ce604d09d95575a2710dfc798f1c505e5549_0.webp)

## Suggestions

Supported mods suggestions: [Issues](https://github.com/ImGRUI/alt-sync/issues)