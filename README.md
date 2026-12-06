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

![Config Screen](https://cdn.modrinth.com/data/cached_images/322f8a233dc089ef687676f1fbac3fe4c66119be_0.webp)

## Suggestions

Supported mods suggestions: [Issues](https://github.com/ImGRUI/alt-sync/issues)