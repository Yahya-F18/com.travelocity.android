package com.expedia.offline.util;

import android.os.PowerManager;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceStateProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0014\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/offline/util/DeviceStateProviderImpl;", "Lcom/expedia/offline/util/DeviceStateProvider;", "powerManager", "Landroid/os/PowerManager;", "<init>", "(Landroid/os/PowerManager;)V", "isDeviceIdleMode", "", "getDeviceModeLog", "Lkotlin/Pair;", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DeviceStateProviderImpl implements DeviceStateProvider {
    public static final int $stable = 8;

    @NotNull
    private final PowerManager powerManager;

    public DeviceStateProviderImpl(@NotNull PowerManager powerManager) {
        Intrinsics.checkNotNullParameter(powerManager, "powerManager");
        this.powerManager = powerManager;
    }

    @Override // com.expedia.offline.util.DeviceStateProvider
    @NotNull
    public Pair<String, String> getDeviceModeLog() {
        return this.powerManager.isPowerSaveMode() ? TuplesKt.m122991a("Battery Saver Mode", "POWER_SAVE_MODE") : this.powerManager.isDeviceIdleMode() ? TuplesKt.m122991a("Device is in Doze Mode", "DOZE_MODE") : !this.powerManager.isInteractive() ? TuplesKt.m122991a("Device is in Idle Mode", "IDLE_MODE") : TuplesKt.m122991a("Device is Active", "INTERACTIVE_MODE");
    }

    @Override // com.expedia.offline.util.DeviceStateProvider
    public boolean isDeviceIdleMode() {
        return this.powerManager.isDeviceIdleMode();
    }
}
