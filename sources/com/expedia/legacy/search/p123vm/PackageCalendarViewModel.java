package com.expedia.legacy.search.p123vm;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.packages.C16389R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;

/* compiled from: PackageCalendarViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001e\u001a\u00020\u0007H\u0016J\u001c\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0003H\u0016J\u0018\u0010'\u001a\u00020%2\u0006\u0010!\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0003H\u0016J \u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0003H\u0016J\u001c\u0010)\u001a\u00020%2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016J1\u0010*\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0006\u0012\u0004\u0018\u00010,0+2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0015R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/PackageCalendarViewModel;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "isHotelPartialDateCalendarVM", "", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "udsDatePickerFactory", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "<init>", "(ZLcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;)V", "getStringProvider", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "selectDatesToolTipAndHintTextResId", "", "getSelectDatesToolTipAndHintTextResId", "()I", "selectDatesToolTipAndHintTextResId$delegate", "Lkotlin/Lazy;", "dateInstructionTextResId", "emptyDateTextResId", "getEmptyDateTextResId", "emptyDateTextResId$delegate", "noEndDateTextResId", "calendarToolTipInstructionsResId", "getCalendarRules", "getDateInstructionText", "", "start", "Lorg/joda/time/LocalDate;", "end", "getEmptyDateText", "", "forContentDescription", "getNoEndDateText", "getCompleteDateText", "getCalendarToolTipInstructions", "fixStartEndDate", "Lkotlin/Pair;", "", "startDate", "endDate", "(Ljava/lang/Long;Ljava/lang/Long;)Lkotlin/Pair;", "getBottomNoteText", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackageCalendarViewModel extends CalendarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CalendarRules calendarRules;
    private final int calendarToolTipInstructionsResId;
    private final int dateInstructionTextResId;

    /* renamed from: emptyDateTextResId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy emptyDateTextResId;
    private final boolean isHotelPartialDateCalendarVM;
    private final int noEndDateTextResId;

    /* renamed from: selectDatesToolTipAndHintTextResId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy selectDatesToolTipAndHintTextResId;

    @NotNull
    private final StringSource stringProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageCalendarViewModel(boolean z14, @NotNull StringSource stringProvider, @NotNull CalendarRules calendarRules, @NotNull ABTestEvaluator abTestEvaluator, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking) {
        super(stringProvider, abTestEvaluator, udsDatePickerFactory, calendarTracking);
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        this.isHotelPartialDateCalendarVM = z14;
        this.stringProvider = stringProvider;
        this.calendarRules = calendarRules;
        this.selectDatesToolTipAndHintTextResId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PackageCalendarViewModel.selectDatesToolTipAndHintTextResId_delegate$lambda$0(this.f53156d));
            }
        });
        this.dateInstructionTextResId = z14 ? C10001R.string.select_checkin_date : C10001R.string.select_departure_date;
        this.emptyDateTextResId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.vm.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PackageCalendarViewModel.emptyDateTextResId_delegate$lambda$1(this.f53157d));
            }
        });
        this.noEndDateTextResId = z14 ? C16389R.string.select_check_out_date_TEMPLATE : C16389R.string.select_return_date_TEMPLATE;
        this.calendarToolTipInstructionsResId = z14 ? C16389R.string.f53383x659769f6 : C16389R.string.calendar_instructions_date_range_flight_select_return_date;
        getBottomNoteTextObservable().onNext(getBottomNoteText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int emptyDateTextResId_delegate$lambda$1(PackageCalendarViewModel packageCalendarViewModel) {
        return packageCalendarViewModel.isHotelPartialDateCalendarVM ? C16389R.string.select_hotel_dates : C16389R.string.select_flight_dates;
    }

    private final int getEmptyDateTextResId() {
        return ((Number) this.emptyDateTextResId.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int selectDatesToolTipAndHintTextResId_delegate$lambda$0(PackageCalendarViewModel packageCalendarViewModel) {
        return packageCalendarViewModel.isHotelPartialDateCalendarVM ? C16389R.string.select_hotel_dates : C16389R.string.select_flight_dates;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public Pair<Long, Long> fixStartEndDate(Long startDate, Long endDate) {
        if (startDate == null || endDate != null) {
            return super.fixStartEndDate(startDate, endDate);
        }
        long jLongValue = startDate.longValue();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return new Pair<>(startDate, Long.valueOf(new LocalDate(jLongValue, dateTimeZone).plusDays(1).toDateTimeAtStartOfDay(dateTimeZone).getMillis()));
    }

    @NotNull
    public final CharSequence getBottomNoteText() {
        int i14 = this.isHotelPartialDateCalendarVM ? C16389R.string.packages_partial_hotel_calendar_bottom_note : C16389R.string.packages_flight_calendar_bottom_note;
        StringSource stringSource = this.stringProvider;
        return stringSource.fromHtml(stringSource.fetch(i14));
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getCalendarToolTipInstructions(LocalDate start, LocalDate end) {
        return end == null ? this.stringProvider.fetch(this.calendarToolTipInstructionsResId) : this.stringProvider.fetch(C10001R.string.calendar_drag_to_modify);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getCompleteDateText(@NotNull LocalDate start, @NotNull LocalDate end, boolean forContentDescription) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        String startToEndDateWithDayString = forContentDescription ? getStartToEndDateWithDayString(start, end) : getStartDashEndDateWithDayString(start, end);
        return forContentDescription ? getDateAccessibilityText(this.stringProvider.fetch(C16389R.string.trip_dates_cont_desc), startToEndDateWithDayString) : startToEndDateWithDayString;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public CharSequence getDateInstructionText(LocalDate start, LocalDate end) {
        return (start == null || end == null) ? start != null ? getNoEndDateText(start, false) : this.stringProvider.fetch(this.dateInstructionTextResId) : getCompleteDateText(start, end, false);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getEmptyDateText(boolean forContentDescription) {
        String strFetch = this.stringProvider.fetch(getEmptyDateTextResId());
        return forContentDescription ? getDateAccessibilityText(strFetch, "") : strFetch;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getNoEndDateText(@NotNull LocalDate start, boolean forContentDescription) {
        Intrinsics.checkNotNullParameter(start, "start");
        String strFetchWithPhrase = this.stringProvider.fetchWithPhrase(this.noEndDateTextResId, C41076s.m123584f(TuplesKt.m122991a("startdate", LocaleBasedDateFormatUtils.localDateToEEEMMMd(start))));
        return forContentDescription ? getDateAccessibilityText(strFetchWithPhrase, "") : strFetchWithPhrase;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    public int getSelectDatesToolTipAndHintTextResId() {
        return ((Number) this.selectDatesToolTipAndHintTextResId.getValue()).intValue();
    }

    @NotNull
    public final StringSource getStringProvider() {
        return this.stringProvider;
    }
}
