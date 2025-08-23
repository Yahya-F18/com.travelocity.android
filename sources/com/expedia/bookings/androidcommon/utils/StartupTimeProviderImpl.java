package com.expedia.bookings.androidcommon.utils;

import com.expedia.bookings.androidcommon.BexSystemClock;
import com.google.firebase.AbstractC19333m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartupTimeProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/StartupTimeProviderImpl;", "Lcom/expedia/bookings/androidcommon/utils/StartupTimeProvider;", "systemClock", "Lcom/expedia/bookings/androidcommon/BexSystemClock;", "<init>", "(Lcom/expedia/bookings/androidcommon/BexSystemClock;)V", "uptimeMillisSinceStartup", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class StartupTimeProviderImpl implements StartupTimeProvider {
    public static final int $stable = 8;

    @NotNull
    private final BexSystemClock systemClock;

    public StartupTimeProviderImpl(@NotNull BexSystemClock systemClock) {
        Intrinsics.checkNotNullParameter(systemClock, "systemClock");
        this.systemClock = systemClock;
    }

    @Override // com.expedia.bookings.androidcommon.utils.StartupTimeProvider
    public long uptimeMillisSinceStartup() {
        long jUptimeMillis = this.systemClock.uptimeMillis();
        AbstractC19333m abstractC19333mStartupTime = this.systemClock.startupTime();
        Long lValueOf = abstractC19333mStartupTime != null ? Long.valueOf(abstractC19333mStartupTime.mo53284d()) : null;
        if (lValueOf != null) {
            return jUptimeMillis - lValueOf.longValue();
        }
        Log.m40555e("Startup time not found");
        return -1L;
    }
}
