package com.expedia.bookings.car.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;

/* compiled from: CarDateTimeFormatter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/car/utils/CarDateTimeFormatter;", "", "formatDate", "", "dateTime", "Lorg/joda/time/DateTime;", "localDate", "Lorg/joda/time/LocalDate;", "formatTime", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CarDateTimeFormatter {
    @NotNull
    String formatDate(@NotNull DateTime dateTime);

    @NotNull
    String formatDate(@NotNull LocalDate localDate);

    @NotNull
    String formatTime(@NotNull DateTime dateTime);
}
