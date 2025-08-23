package com.expedia.bookings.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.DateInput;
import md0.DateTimeInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LocalDateGraphQLExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003¨\u0006\b"}, m122960d2 = {"Lorg/joda/time/LocalDate;", "Lmd0/fc0;", "toDateInput", "(Lorg/joda/time/LocalDate;)Lmd0/fc0;", "Lmd0/oc0;", "toDateTimeInput", "(Lorg/joda/time/LocalDate;)Lmd0/oc0;", "toBexDateInput", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LocalDateGraphQLExtensionKt {
    @NotNull
    public static final DateInput toBexDateInput(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthOfYear(), localDate.getYear());
    }

    @NotNull
    public static final DateInput toDateInput(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthOfYear(), localDate.getYear());
    }

    @NotNull
    public static final DateTimeInput toDateTimeInput(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new DateTimeInput(localDate.getDayOfMonth(), 0, 0, localDate.getMonthOfYear(), 0, localDate.getYear());
    }
}
