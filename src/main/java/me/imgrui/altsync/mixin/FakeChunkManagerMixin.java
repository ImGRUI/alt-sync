package me.imgrui.altsync.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import de.johni0702.minecraft.bobby.FakeChunkManager;
import me.imgrui.altsync.config.AltSyncConfig;
import me.imgrui.altsync.sync.CurrentServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FakeChunkManager.class)
public class FakeChunkManagerMixin {
    @WrapOperation(method = "getCurrentWorldOrServerName", at = @At(value = "INVOKE", target = "Ljava/lang/String;replace(CC)Ljava/lang/String;"))
    private static String altSync$sync(String instance, char oldChar, char newChar, Operation<String> original) {
        return AltSyncConfig.config().modEnabled && AltSyncConfig.config().bobbySync ? CurrentServerData.getRedirectedSanitizedAddress() : original.call(instance, oldChar, newChar);
    }
}
