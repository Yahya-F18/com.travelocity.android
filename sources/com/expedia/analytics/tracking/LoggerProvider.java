package com.expedia.analytics.tracking;

import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoggerProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\r"}, m122960d2 = {"Lcom/expedia/analytics/tracking/LoggerProvider;", "Lcom/expedia/analytics/tracking/Logger;", "<init>", "()V", "debug", "", GrowthMobileProviderImpl.MESSAGE, "", "error", "throwable", "", "verbose", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LoggerProvider implements Logger {

    @NotNull
    private static final String TAG = "AnalyticsLib";

    @Override // com.expedia.analytics.tracking.Logger
    public void debug(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.m40552d(TAG, message);
    }

    @Override // com.expedia.analytics.tracking.Logger
    public void error(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.m40556e(TAG, message);
    }

    @Override // com.expedia.analytics.tracking.Logger
    public void verbose(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Log.m40565v(TAG, message);
    }

    @Override // com.expedia.analytics.tracking.Logger
    public void error(@NotNull String message, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Log.m40557e(TAG, message, throwable);
    }
}
