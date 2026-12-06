package me.imgrui.altsync.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mamiyaotaru.voxelmap.WaypointManager;
import me.imgrui.altsync.config.AltSyncConfig;
import me.imgrui.altsync.sync.CurrentServerData;
import net.minecraft.client.multiplayer.ServerData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WaypointManager.class)
public class WaypointManagerMixin {
    @WrapOperation(method = "getServerName", at = @At(value = "FIELD", target = "Lnet/minecraft/client/multiplayer/ServerData;ip:Ljava/lang/String;", opcode = Opcodes.GETFIELD))
    private String altSync$sync(ServerData instance, Operation<String> original) {
        return AltSyncConfig.config().modEnabled && AltSyncConfig.config().voxelMapSync ? CurrentServerData.getRedirectedRawAddress() : original.call(instance);
    }
}
