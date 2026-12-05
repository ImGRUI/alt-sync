package me.imgrui.altsync.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import fi.dy.masa.malilib.util.StringUtils;
import me.imgrui.altsync.config.AltSyncConfig;
import me.imgrui.altsync.sync.CurrentServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(StringUtils.class)
public class StringUtilsMixin {
    @WrapOperation(method = "getWorldOrServerName", at = @At(value = "INVOKE", target = "Ljava/lang/String;replace(CC)Ljava/lang/String;"))
    private static String altSync$sync(String instance, char oldChar, char newChar, Operation<String> original) {
        return AltSyncConfig.config().modEnabled && AltSyncConfig.config().masaModsSync ? CurrentServerData.getRedirectedSanitizedAddress() : original.call(instance, oldChar, newChar);
    }
}
