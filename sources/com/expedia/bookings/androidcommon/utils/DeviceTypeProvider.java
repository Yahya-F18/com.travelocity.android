package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.yf0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeviceTypeProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeviceTypeProvider;", "Lcom/expedia/bookings/androidcommon/utils/DeviceTypeSource;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isTablet", "()Z", "Lmd0/yf0;", "getBexApiDeviceType", "()Lmd0/yf0;", "Landroid/content/Context;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DeviceTypeProvider implements DeviceTypeSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public DeviceTypeProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.DeviceTypeSource
    @NotNull
    public yf0 getBexApiDeviceType() {
        return isTablet() ? yf0.f206729h : yf0.f206728g;
    }

    @Override // com.expedia.bookings.androidcommon.utils.DeviceTypeSource
    public boolean isTablet() {
        return DeviceUtils.isTablet(this.context);
    }
}
