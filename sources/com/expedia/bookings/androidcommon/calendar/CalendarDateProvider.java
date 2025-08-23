package com.expedia.bookings.androidcommon.calendar;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CalendarDateProvider.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarDateProvider;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "formatStartToEnd", "", "start", "Lorg/joda/time/LocalDate;", "end", "formatStartDashEnd", "getDateAccessibilityText", "datesLabel", "durationDescription", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CalendarDateProvider implements CalendarDateSource {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public CalendarDateProvider(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarDateSource
    @NotNull
    public String formatStartDashEnd(@NotNull LocalDate start, @NotNull LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return CalendarDateFormatter.INSTANCE.formatStartDashEnd(this.stringSource, start, end);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarDateSource
    @NotNull
    public String formatStartToEnd(@NotNull LocalDate start, @NotNull LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return CalendarDateFormatter.INSTANCE.formatStartToEnd(this.stringSource, start, end);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarDateSource
    @NotNull
    public String getDateAccessibilityText(@NotNull String datesLabel, @NotNull String durationDescription) {
        Intrinsics.checkNotNullParameter(datesLabel, "datesLabel");
        Intrinsics.checkNotNullParameter(durationDescription, "durationDescription");
        return CalendarDateFormatter.INSTANCE.getDateAccessibilityText(this.stringSource, datesLabel, durationDescription);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarDateSource
    @NotNull
    public String formatStartDashEnd(@NotNull String start, @NotNull String end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return CalendarDateFormatter.INSTANCE.formatStartDashEnd(this.stringSource, start, end);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarDateSource
    @NotNull
    public String formatStartToEnd(@NotNull String start, @NotNull String end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return CalendarDateFormatter.INSTANCE.formatStartToEnd(this.stringSource, start, end);
    }
}
