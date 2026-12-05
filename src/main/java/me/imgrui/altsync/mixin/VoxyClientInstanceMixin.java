package me.imgrui.altsync.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.cortex.voxy.client.VoxyClientInstance;
import me.imgrui.altsync.config.AltSyncConfig;
import me.imgrui.altsync.sync.CurrentServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.nio.file.Path;

@Mixin(VoxyClientInstance.class)
public class VoxyClientInstanceMixin {
    @WrapOperation(method = "getBasePath", at = @At(value = "INVOKE", target = "Ljava/nio/file/Path;resolve(Ljava/lang/String;)Ljava/nio/file/Path;", ordinal = 6))
    private static Path altSync$sync(Path basePath, String serverAddress, Operation<Path> original) {
        return AltSyncConfig.config().modEnabled && AltSyncConfig.config().voxySync ? basePath.resolve(CurrentServerData.getRedirectedSanitizedAddress()) : original.call(basePath, serverAddress);
    }
}
