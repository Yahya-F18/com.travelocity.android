package com.expedia.bookings.services;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: DateTimeTypeAdapterRetainTimezone.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/services/DateTimeTypeAdapterUtil;", "", "<init>", "()V", "getEpochSecondsFromDateTime", "", "value", "Lorg/joda/time/DateTime;", "getOffsetFromDateTime", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DateTimeTypeAdapterUtil {

    @NotNull
    public static final DateTimeTypeAdapterUtil INSTANCE = new DateTimeTypeAdapterUtil();

    private DateTimeTypeAdapterUtil() {
    }

    public final long getEpochSecondsFromDateTime(@NotNull DateTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.getMillis() / 1000;
    }

    public final long getOffsetFromDateTime(@NotNull DateTime value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.getZone().getOffset(0L) / 1000;
    }
}
