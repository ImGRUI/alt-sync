package me.imgrui.altsync.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.imgrui.altsync.config.AltSyncConfig;
import me.imgrui.altsync.sync.CurrentServerData;
import net.minecraft.client.multiplayer.ServerData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xaero.hud.minimap.world.state.MinimapWorldStateUpdater;

@Mixin(MinimapWorldStateUpdater.class)
public class MinimapWorldStateUpdaterMixin {
    @WrapOperation(method = "getAutoRootContainerPath", at = @At(value = "FIELD", target = "Lnet/minecraft/client/multiplayer/ServerData;ip:Ljava/lang/String;", opcode = Opcodes.GETFIELD))
    private String altSync$sync(ServerData instance, Operation<String> original) {
        return AltSyncConfig.config().modEnabled && AltSyncConfig.config().xaeroMinimapSync ? CurrentServerData.getRedirectedRawAddress() : original.call(instance);
    }
}
