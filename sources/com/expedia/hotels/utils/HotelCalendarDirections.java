package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarDateSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.LocalDateTimeSource;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.hotels.C15181R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelCalendarDirections.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u001a\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u001a\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0016\u001a\u00020\u000fJ\u0006\u0010\u0017\u001a\u00020\u000fJ\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0016\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelCalendarDirections;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "localeBasedDateFormatUtils", "Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatUtils;", "calendarDateSource", "Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;", "localDateTimeSource", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "spannableStringBuilderSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/time/LocaleBasedDateFormatUtils;Lcom/expedia/bookings/androidcommon/calendar/CalendarDateSource;Lcom/expedia/bookings/utils/LocalDateTimeSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/SpannableStringBuilderSource;)V", "getDateInstructionText", "", "start", "Lorg/joda/time/LocalDate;", "end", "getToolTipTitle", "getToolTipInstructions", "getToolTipContDesc", "getEmptyDateText", "getEmptyDateTextContDesc", "getNoEndDateText", "getNoEndDateTextContDesc", "getCompleteDateText", "getCompleteDateTextContDesc", "getStartDateString", "getDateNightText", "", "isContentDescription", "", "getEndDateString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelCalendarDirections {
    public static final int $stable = 8;

    @NotNull
    private final CalendarDateSource calendarDateSource;

    @NotNull
    private final LocalDateTimeSource localDateTimeSource;

    @NotNull
    private final LocaleBasedDateFormatUtils localeBasedDateFormatUtils;

    @NotNull
    private final SpannableStringBuilderSource spannableStringBuilderSource;

    @NotNull
    private final StringSource stringSource;

    public HotelCalendarDirections(@NotNull StringSource stringSource, @NotNull LocaleBasedDateFormatUtils localeBasedDateFormatUtils, @NotNull CalendarDateSource calendarDateSource, @NotNull LocalDateTimeSource localDateTimeSource, @NotNull SpannableStringBuilderSource spannableStringBuilderSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(localeBasedDateFormatUtils, "localeBasedDateFormatUtils");
        Intrinsics.checkNotNullParameter(calendarDateSource, "calendarDateSource");
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        Intrinsics.checkNotNullParameter(spannableStringBuilderSource, "spannableStringBuilderSource");
        this.stringSource = stringSource;
        this.localeBasedDateFormatUtils = localeBasedDateFormatUtils;
        this.calendarDateSource = calendarDateSource;
        this.localDateTimeSource = localDateTimeSource;
        this.spannableStringBuilderSource = spannableStringBuilderSource;
    }

    private final CharSequence getDateNightText(LocalDate start, LocalDate end, boolean isContentDescription) {
        this.spannableStringBuilderSource.clear();
        this.spannableStringBuilderSource.clearSpans();
        String startDateString = getStartDateString(start);
        String endDateString = getEndDateString(end);
        this.spannableStringBuilderSource.append(isContentDescription ? this.calendarDateSource.formatStartToEnd(startDateString, endDateString) : this.calendarDateSource.formatStartDashEnd(startDateString, endDateString));
        return this.spannableStringBuilderSource.build();
    }

    private final String getEndDateString(LocalDate end) {
        return LocaleBasedDateFormatUtils.formatLocalDateToMMMd(end);
    }

    @NotNull
    public final String getCompleteDateText(@NotNull LocalDate start, @NotNull LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return getDateNightText(start, end, false).toString();
    }

    @NotNull
    public final String getCompleteDateTextContDesc(@NotNull LocalDate start, @NotNull LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return this.calendarDateSource.getDateAccessibilityText(this.stringSource.fetch(C10001R.string.select_dates), getDateNightText(start, end, true).toString());
    }

    @NotNull
    public final String getDateInstructionText(LocalDate start, LocalDate end) {
        return start == null ? this.stringSource.fetch(C10001R.string.select_checkin_date) : end == null ? getNoEndDateText(start) : getCompleteDateText(start, end);
    }

    @NotNull
    public final String getEmptyDateText() {
        return this.stringSource.fetch(C10001R.string.select_dates);
    }

    @NotNull
    public final String getEmptyDateTextContDesc() {
        return this.calendarDateSource.getDateAccessibilityText(getEmptyDateText(), "");
    }

    @NotNull
    public final String getNoEndDateText(@NotNull LocalDate start) {
        Intrinsics.checkNotNullParameter(start, "start");
        return getNoEndDateText(getStartDateString(start));
    }

    @NotNull
    public final String getNoEndDateTextContDesc(@NotNull LocalDate start) {
        Intrinsics.checkNotNullParameter(start, "start");
        return getNoEndDateTextContDesc(getStartDateString(start));
    }

    @NotNull
    public final String getStartDateString(@NotNull LocalDate start) {
        Intrinsics.checkNotNullParameter(start, "start");
        return Intrinsics.m123810e(start, this.localDateTimeSource.nowDate().minusDays(1)) ? this.stringSource.fetch(C15181R.string.calendar_date_now) : LocaleBasedDateFormatUtils.formatLocalDateToMMMd(start);
    }

    @NotNull
    public final String getToolTipContDesc(LocalDate start, LocalDate end) {
        return start == null ? this.stringSource.fetch(C10001R.string.select_dates_proper_case) : end == null ? this.stringSource.template(C10001R.string.calendar_start_date_tooltip_cont_desc_TEMPLATE).put("selecteddate", getStartDateString(start)).put("instructiontext", getToolTipInstructions(null)).format().toString() : this.stringSource.template(C10001R.string.calendar_complete_tooltip_cont_desc_TEMPLATE).put("selecteddate", this.calendarDateSource.formatStartToEnd(getStartDateString(start), getEndDateString(end))).format().toString();
    }

    @NotNull
    public final String getToolTipInstructions(LocalDate end) {
        return end == null ? this.stringSource.fetch(C15181R.string.hotel_calendar_tooltip_bottom) : this.stringSource.fetch(C10001R.string.calendar_drag_to_modify);
    }

    @NotNull
    public final String getToolTipTitle(LocalDate start, LocalDate end) {
        return start == null ? this.stringSource.fetch(C10001R.string.select_dates_proper_case) : end == null ? getStartDateString(start) : this.calendarDateSource.formatStartDashEnd(getStartDateString(start), getEndDateString(end));
    }

    private final String getNoEndDateText(String start) {
        return this.stringSource.fetchWithFormat(C15181R.string.select_checkout_date_TEMPLATE, start);
    }

    private final String getNoEndDateTextContDesc(String start) {
        return this.calendarDateSource.getDateAccessibilityText(getNoEndDateText(start), "");
    }
}
