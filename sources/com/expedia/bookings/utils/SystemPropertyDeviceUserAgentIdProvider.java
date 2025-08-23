package com.expedia.bookings.utils;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.platformfeatures.ForOkHttpUseOnly;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemPropertyDeviceUserAgentIdProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0017R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/SystemPropertyDeviceUserAgentIdProvider;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "systemPropertyReader", "Lcom/expedia/bookings/utils/SystemPropertyReader;", "<init>", "(Lcom/expedia/bookings/utils/SystemPropertyReader;)V", "testDuaidProperty", "", "refreshDuaid", "", "updateDuaidFromHttpResponse", "headerDuaid", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "getDuaid", "()Ljava/lang/String;", "guid", "getGuid", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SystemPropertyDeviceUserAgentIdProvider implements DeviceUserAgentIdProvider {
    public static final int $stable = 0;

    @NotNull
    private final String duaid;

    @NotNull
    private final String guid;
    private final String testDuaidProperty;

    public SystemPropertyDeviceUserAgentIdProvider(@NotNull SystemPropertyReader systemPropertyReader) {
        Intrinsics.checkNotNullParameter(systemPropertyReader, "systemPropertyReader");
        String property = systemPropertyReader.readProperty("debug.test.duaid");
        this.testDuaidProperty = property;
        this.duaid = property == null ? "" : property;
        this.guid = property == null ? "" : property;
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    @NotNull
    public String getDuaid() {
        return this.duaid;
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    @NotNull
    public String getGuid() {
        return this.guid;
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    @ForOkHttpUseOnly
    public void updateDuaidFromHttpResponse(@NotNull String headerDuaid) {
        Intrinsics.checkNotNullParameter(headerDuaid, "headerDuaid");
    }

    @Override // com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider
    public void refreshDuaid() {
    }
}
