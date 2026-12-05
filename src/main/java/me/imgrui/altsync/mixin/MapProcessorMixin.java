package me.imgrui.altsync.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.imgrui.altsync.config.AltSyncConfig;
import me.imgrui.altsync.sync.CurrentServerData;
import net.minecraft.client.multiplayer.ServerData;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xaero.map.MapProcessor;

@Mixin(MapProcessor.class)
public class MapProcessorMixin {
    @WrapOperation(method = "getMainId(ILnet/minecraft/client/multiplayer/ClientPacketListener;)Ljava/lang/String;", at = @At(value = "FIELD", target = "Lnet/minecraft/client/multiplayer/ServerData;ip:Ljava/lang/String;", opcode = Opcodes.GETFIELD))
    private String altSync$sync(ServerData instance, Operation<String> original) {
        return AltSyncConfig.config().modEnabled && AltSyncConfig.config().xaeroWorldMapSync ? CurrentServerData.getRedirectedRawAddress() : original.call(instance);
    }
}
