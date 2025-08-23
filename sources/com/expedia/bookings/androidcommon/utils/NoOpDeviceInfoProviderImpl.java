package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/NoOpDeviceInfoProviderImpl;", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfoProvider;", "<init>", "()V", "deviceInfo", "Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "getDeviceInfo", "()Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NoOpDeviceInfoProviderImpl implements DeviceInfoProvider {
    public static final int $stable = 0;

    @NotNull
    private final DeviceInfo deviceInfo = new DeviceInfo(null, false, null, null, null, "");

    @Override // com.expedia.bookings.androidcommon.utils.DeviceInfoProvider
    @NotNull
    public DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }
}
