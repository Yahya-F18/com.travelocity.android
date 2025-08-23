package com.expedia.bookings.androidcommon.calendar;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CalendarDateSource.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "", "formatStartToEnd", "", "start", "Lorg/joda/time/LocalDate;", "end", "formatStartDashEnd", "getDateAccessibilityText", "datesLabel", "durationDescription", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CalendarDateSource {
    @NotNull
    String formatStartDashEnd(@NotNull String start, @NotNull String end);

    @NotNull
    String formatStartDashEnd(@NotNull LocalDate start, @NotNull LocalDate end);

    @NotNull
    String formatStartToEnd(@NotNull String start, @NotNull String end);

    @NotNull
    String formatStartToEnd(@NotNull LocalDate start, @NotNull LocalDate end);

    @NotNull
    String getDateAccessibilityText(@NotNull String datesLabel, @NotNull String durationDescription);
}
