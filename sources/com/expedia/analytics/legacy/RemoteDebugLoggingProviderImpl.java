package com.expedia.analytics.legacy;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteDebugLoggingProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/analytics/legacy/RemoteDebugLoggingProviderImpl;", "Lcom/expedia/analytics/legacy/LoggingProvider;", "crashlyticsLogger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "<init>", "(Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "log", "", GrowthMobileProviderImpl.MESSAGE, "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RemoteDebugLoggingProviderImpl implements LoggingProvider {

    @NotNull
    private final FirebaseCrashlyticsLogger crashlyticsLogger;

    public RemoteDebugLoggingProviderImpl(@NotNull FirebaseCrashlyticsLogger crashlyticsLogger) {
        Intrinsics.checkNotNullParameter(crashlyticsLogger, "crashlyticsLogger");
        this.crashlyticsLogger = crashlyticsLogger;
    }

    @Override // com.expedia.analytics.legacy.LoggingProvider
    public void log(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.crashlyticsLogger.logMessage(message);
    }
}
