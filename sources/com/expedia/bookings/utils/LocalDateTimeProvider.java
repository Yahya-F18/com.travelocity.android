package com.expedia.bookings.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;

/* compiled from: LocalDateTimeProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/LocalDateTimeProvider;", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "<init>", "()V", "nowDateTime", "Lorg/joda/time/LocalDateTime;", "nowDate", "Lorg/joda/time/LocalDate;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LocalDateTimeProvider implements LocalDateTimeSource {
    @Override // com.expedia.bookings.utils.LocalDateTimeSource
    @NotNull
    public LocalDate nowDate() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }

    @Override // com.expedia.bookings.utils.LocalDateTimeSource
    @NotNull
    public LocalDateTime nowDateTime() {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        return localDateTimeNow;
    }
}
