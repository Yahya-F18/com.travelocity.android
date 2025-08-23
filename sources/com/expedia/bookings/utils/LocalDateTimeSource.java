package com.expedia.bookings.utils;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;

/* compiled from: LocalDateTimeSource.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/utils/LocalDateTimeSource;", "Ljava/io/Serializable;", "nowDateTime", "Lorg/joda/time/LocalDateTime;", "nowDate", "Lorg/joda/time/LocalDate;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LocalDateTimeSource extends Serializable {
    @NotNull
    LocalDate nowDate();

    @NotNull
    LocalDateTime nowDateTime();
}
