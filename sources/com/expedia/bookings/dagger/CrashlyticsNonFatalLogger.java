package com.expedia.bookings.dagger;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.services.NonFatalLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashlyticsNonFatalLogger.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/dagger/CrashlyticsNonFatalLogger;", "Lcom/expedia/bookings/services/NonFatalLogger;", "crashlyticsUtils", "Lcom/expedia/bookings/dagger/CrashlyticsUtils;", "crashlyticsLogger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "isAutomation", "", "<init>", "(Lcom/expedia/bookings/dagger/CrashlyticsUtils;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;Z)V", "logException", "", "e", "", "log", GrowthMobileProviderImpl.MESSAGE, "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CrashlyticsNonFatalLogger implements NonFatalLogger {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseCrashlyticsLogger crashlyticsLogger;

    @NotNull
    private final CrashlyticsUtils crashlyticsUtils;
    private final boolean isAutomation;

    public CrashlyticsNonFatalLogger(@NotNull CrashlyticsUtils crashlyticsUtils, @NotNull FirebaseCrashlyticsLogger crashlyticsLogger, boolean z14) {
        Intrinsics.checkNotNullParameter(crashlyticsUtils, "crashlyticsUtils");
        Intrinsics.checkNotNullParameter(crashlyticsLogger, "crashlyticsLogger");
        this.crashlyticsUtils = crashlyticsUtils;
        this.crashlyticsLogger = crashlyticsLogger;
        this.isAutomation = z14;
    }

    @Override // com.expedia.bookings.services.NonFatalLogger
    public void log(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.isAutomation) {
            return;
        }
        this.crashlyticsLogger.logMessage(message);
    }

    @Override // com.expedia.bookings.services.NonFatalLogger
    public void logException(@NotNull Throwable e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        if (this.isAutomation) {
            return;
        }
        this.crashlyticsUtils.setCrashlyticsMetadata();
        this.crashlyticsLogger.logException(e14);
    }
}
