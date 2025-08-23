package com.expedia.bookings.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RunConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/utils/RunConfiguration;", "", "<init>", "()V", "isInstrumentation", "", "()Z", "setInstrumentation", "(Z)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RunConfiguration {

    @NotNull
    public static final RunConfiguration INSTANCE = new RunConfiguration();
    private static boolean isInstrumentation;

    private RunConfiguration() {
    }

    public final boolean isInstrumentation() {
        return isInstrumentation;
    }

    public final void setInstrumentation(boolean z14) {
        isInstrumentation = z14;
    }
}
