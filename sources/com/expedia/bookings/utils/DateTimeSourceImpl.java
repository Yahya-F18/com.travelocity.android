package com.expedia.bookings.utils;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

/* compiled from: DateTimeSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/utils/DateTimeSourceImpl;", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "()V", "isInThePast", "", "dateTime", "Lorg/joda/time/DateTime;", "now", "zone", "Lorg/joda/time/DateTimeZone;", "instant", "Ljava/time/Instant;", "isInTheFuture", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DateTimeSourceImpl implements DateTimeSource {
    @Override // com.expedia.bookings.utils.DateTimeSource
    @NotNull
    public Instant instant() {
        Instant instantNow = Instant.now();
        Intrinsics.checkNotNullExpressionValue(instantNow, "now(...)");
        return instantNow;
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    public boolean isInTheFuture(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return dateTime.isAfterNow();
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    public boolean isInThePast(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return dateTime.isBeforeNow();
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    @NotNull
    public DateTime now(@NotNull DateTimeZone zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        DateTime dateTimeNow = DateTime.now(zone);
        Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
        return dateTimeNow;
    }

    @Override // com.expedia.bookings.utils.DateTimeSource
    @NotNull
    public DateTime now() {
        DateTime dateTimeNow = DateTime.now();
        Intrinsics.checkNotNullExpressionValue(dateTimeNow, "now(...)");
        return dateTimeNow;
    }
}
