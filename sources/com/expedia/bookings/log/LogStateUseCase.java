package com.expedia.bookings.log;

import com.expedia.analytics.legacy.LoggingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogStateUseCase.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/log/LogStateUseCase;", "", "loggingProvider", "Lcom/expedia/analytics/legacy/LoggingProvider;", "<init>", "(Lcom/expedia/analytics/legacy/LoggingProvider;)V", "invoke", "", "owner", "", "state", "pageName", "hashCode", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LogStateUseCase {
    public static final int $stable = 8;

    @NotNull
    private final LoggingProvider loggingProvider;

    public LogStateUseCase(@NotNull LoggingProvider loggingProvider) {
        Intrinsics.checkNotNullParameter(loggingProvider, "loggingProvider");
        this.loggingProvider = loggingProvider;
    }

    public final void invoke(@NotNull String owner, @NotNull String state, @NotNull String pageName, @NotNull String hashCode) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(hashCode, "hashCode");
        this.loggingProvider.log(owner + ": " + pageName + " State: " + state + " HashCode: " + hashCode);
    }
}
