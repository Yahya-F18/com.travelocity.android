package com.expedia.bookings.utils;

import java.time.Instant;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

/* compiled from: DateTimeSource.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/DateTimeSource;", "", "now", "Lorg/joda/time/DateTime;", "zone", "Lorg/joda/time/DateTimeZone;", "instant", "Ljava/time/Instant;", "isInThePast", "", "dateTime", "isInTheFuture", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DateTimeSource {
    @NotNull
    Instant instant();

    boolean isInTheFuture(@NotNull DateTime dateTime);

    boolean isInThePast(@NotNull DateTime dateTime);

    @NotNull
    DateTime now();

    @NotNull
    DateTime now(@NotNull DateTimeZone zone);
}
