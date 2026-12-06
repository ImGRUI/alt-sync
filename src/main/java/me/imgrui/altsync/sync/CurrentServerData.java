package me.imgrui.altsync.sync;

import me.imgrui.altsync.AltSync;
import me.imgrui.altsync.config.AltSyncConfig;
import org.apache.commons.lang3.ArrayUtils;

public class CurrentServerData {
    private static String rawServerAddress;
    private static String SanitizedServerAddress;

    public static void newData(String newServerAddress) {
        rawServerAddress = newServerAddress;
        if (!AltSyncConfig.isEnabled()) return;
        if (shouldComputeAddress()) computeAddress();
        SanitizedServerAddress = rawServerAddress.replace(":","_");
    }

    private static void computeAddress() {
        for (int i = 0; i < AltSyncConfig.config().syncList.size(); i++) {
            String[] list = AltSyncConfig.config().syncList.get(i).trim().split("\\s+");
            String baseAddress = list[0];
            if (baseAddress.equals(rawServerAddress)) return;
            if (list.length == 1) {
                if (rawServerAddress.contains(baseAddress)) {
                    rawServerAddress = baseAddress;
                    return;
                }
            }
            if (ArrayUtils.contains(list, rawServerAddress)) {
                rawServerAddress = baseAddress;
                return;
            }
        }
    }

    private static boolean shouldComputeAddress() {
        return (AltSync.voxyLoaded && AltSyncConfig.config().voxySync) || (AltSync.malilibLoaded && AltSyncConfig.config().masaModsSync) || (AltSync.xaeroWorldMapLoaded && AltSyncConfig.config().xaeroWorldMapSync) || (AltSync.xaeroMinimapLoaded && AltSyncConfig.config().xaeroMinimapSync) || (AltSync.bobbyLoaded && AltSyncConfig.config().bobbySync) || (AltSync.voxelMapLoaded && AltSyncConfig.config().voxelMapSync);
    }

    public static String getRedirectedSanitizedAddress() {
        return SanitizedServerAddress;
    }

    public static String getRedirectedRawAddress() {
        return rawServerAddress;
    }
}
