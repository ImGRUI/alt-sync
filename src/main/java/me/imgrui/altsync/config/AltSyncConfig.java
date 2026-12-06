package me.imgrui.altsync.config;

import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.StringControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import dev.isxander.yacl3.platform.YACLPlatform;
import me.imgrui.altsync.AltSync;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public class AltSyncConfig {
    public static final ConfigClassHandler<AltSyncConfig> CONFIG = ConfigClassHandler.createBuilder(AltSyncConfig.class)
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(YACLPlatform.getConfigDir().resolve("alt-sync.json"))
                    .build())
            .build();

    @SerialEntry
    public boolean modEnabled = true;

    @SerialEntry
    public boolean voxySync = true;

    @SerialEntry
    public boolean masaModsSync = true;

    @SerialEntry
    public boolean xaeroWorldMapSync = true;

    @SerialEntry
    public boolean xaeroMinimapSync = true;

    @SerialEntry
    public boolean bobbySync = true;

    @SerialEntry
    public boolean voxelMapSync = true;

    @SerialEntry
    public List<String> syncList = new ArrayList<>();

    public static Screen createScreen(Screen parent) {
        return YetAnotherConfigLib.create(CONFIG, (defaults, config, builder) -> builder
                .title(Component.translatable("alt-sync"))
                .category(ConfigCategory.createBuilder()
                        .name(Component.translatable("alt-sync"))
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.modEnabled"))
                                .description(OptionDescription.of(Component.translatable("alt-sync.modEnabled.description")))
                                .binding(defaults.modEnabled, () -> config.modEnabled, (value) -> config.modEnabled = value)
                                .controller(TickBoxControllerBuilder::create)
                                .build()
                        )
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.voxySync"))
                                .description(OptionDescription.of(Component.translatable("alt-sync.voxySync.description")))
                                .binding(defaults.voxySync, () -> config.voxySync, (value) -> config.voxySync = value)
                                .controller(TickBoxControllerBuilder::create)
                                .available(AltSync.voxyLoaded)
                                .build()
                        )
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.bobbySync"))
                                .binding(defaults.bobbySync, () -> config.bobbySync, (value) -> config.bobbySync = value)
                                .controller(TickBoxControllerBuilder::create)
                                .available(AltSync.bobbyLoaded)
                                .build()
                        )
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.xaeroWorldMapSync"))
                                .binding(defaults.xaeroWorldMapSync, () -> config.xaeroWorldMapSync, (value) -> config.xaeroWorldMapSync = value)
                                .controller(TickBoxControllerBuilder::create)
                                .available(AltSync.xaeroWorldMapLoaded)
                                .build()
                        )
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.xaeroMinimapSync"))
                                .binding(defaults.xaeroMinimapSync, () -> config.xaeroMinimapSync, (value) -> config.xaeroMinimapSync = value)
                                .controller(TickBoxControllerBuilder::create)
                                .available(AltSync.xaeroMinimapLoaded)
                                .build()
                        )
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.voxelMapSync"))
                                .binding(defaults.voxelMapSync, () -> config.voxelMapSync, (value) -> config.voxelMapSync = value)
                                .controller(TickBoxControllerBuilder::create)
                                .available(AltSync.voxelMapLoaded)
                                .build()
                        )
                        .option(Option.<Boolean>createBuilder()
                                .name(Component.translatable("alt-sync.masaModsSync"))
                                .description(OptionDescription.of(Component.translatable("alt-sync.masaModsSync.description")))
                                .binding(defaults.masaModsSync, () -> config.masaModsSync, (value) -> config.masaModsSync = value)
                                .controller(TickBoxControllerBuilder::create)
                                .available(AltSync.malilibLoaded)
                                .build()
                        )
                        .group(ListOption.<String>createBuilder()
                                .name(Component.translatable("alt-sync.syncList"))
                                .description(OptionDescription.of(Component.translatable("alt-sync.syncList.description")))
                                .binding(defaults.syncList, () -> config.syncList, (value) -> config.syncList = value)
                                .controller(StringControllerBuilder::create)
                                .initial("")
                                .build()
                        )
                        .build())
        ).generateScreen(parent);
    }

    public static AltSyncConfig config() {
        return CONFIG.instance();
    }

    public static boolean isEnabled() {
        return AltSyncConfig.config().modEnabled && !AltSyncConfig.config().syncList.isEmpty();
    }
}
