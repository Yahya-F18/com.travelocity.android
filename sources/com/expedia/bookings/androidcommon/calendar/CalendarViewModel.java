package com.expedia.bookings.androidcommon.calendar;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import p397l3.C42822e;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: CalendarViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001:\u0001|B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J-\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00132\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J+\u0010\u0019\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ)\u0010\u001d\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001aJ\u0017\u0010\u001f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0004¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0004¢\u0006\u0004\b%\u0010\u0011J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0004¢\u0006\u0004\b&\u0010\u0011J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0014¢\u0006\u0004\b-\u0010,J3\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0006\u0012\u0004\u0018\u00010.0\u00132\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b1\u00102J#\u00104\u001a\u0002032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H&¢\u0006\u0004\b7\u00108J#\u00109\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b9\u0010\u0011J\u0017\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0017H&¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u0017H&¢\u0006\u0004\b=\u0010>J'\u0010?\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010:\u001a\u00020\u0017H&¢\u0006\u0004\b?\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010GR\u001a\u0010H\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010,R\u001a\u0010K\u001a\u00020\u00178\u0016X\u0096D¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010P\u001a\u0004\u0018\u00010O8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR0\u0010X\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u000103030V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R0\u0010^\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u000103030V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010Y\u001a\u0004\b_\u0010[\"\u0004\b`\u0010]R%\u0010a\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u000103030V8\u0006¢\u0006\f\n\u0004\ba\u0010Y\u001a\u0004\bb\u0010[R%\u0010d\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010O0O0c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gRE\u0010h\u001a0\u0012,\u0012*\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f W*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00130\u00130c8\u0006¢\u0006\f\n\u0004\bh\u0010e\u001a\u0004\bi\u0010gRE\u0010j\u001a0\u0012,\u0012*\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f W*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00130\u00130c8\u0006¢\u0006\f\n\u0004\bj\u0010e\u001a\u0004\bk\u0010gR%\u0010l\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010\u00170\u00170c8\u0006¢\u0006\f\n\u0004\bl\u0010e\u001a\u0004\bm\u0010gR=\u0010n\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f W*\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00130\u00130c8\u0006¢\u0006\f\n\u0004\bn\u0010e\u001a\u0004\bo\u0010gR%\u0010p\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010\u000f0\u000f0c8\u0006¢\u0006\f\n\u0004\bp\u0010e\u001a\u0004\bq\u0010gR%\u0010r\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u000103030c8\u0006¢\u0006\f\n\u0004\br\u0010e\u001a\u0004\bs\u0010gR%\u0010u\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010t0t0c8\u0006¢\u0006\f\n\u0004\bu\u0010e\u001a\u0004\bv\u0010gR0\u0010w\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u00010t0t0V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010Y\u001a\u0004\bx\u0010[\"\u0004\by\u0010]R%\u0010z\u001a\u0010\u0012\f\u0012\n W*\u0004\u0018\u000103030V8\u0006¢\u0006\f\n\u0004\bz\u0010Y\u001a\u0004\b{\u0010[¨\u0006}"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;)V", "Lorg/joda/time/LocalDate;", "start", "end", "", "getStartDashEndDateString", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Ljava/lang/String;", "getStartToEndDateString", "Lkotlin/Pair;", "getToolTipText", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Lkotlin/Pair;", "getToolTipTopText", "", "isRoundTripSearch", "getToolTipContentDescription", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)Ljava/lang/String;", "getToolTipContDesc", "isContentDescription", "getCalendarCardDateText", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "getNewCalendar", "()Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "datesLabel", "durationDescription", "getDateAccessibilityText", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getStartDashEndDateWithDayString", "getStartToEndDateWithDayString", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "getCustomDateTitleProvider", "()Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "", "getDatePickerStartDatePlaceHolder", "()I", "getDatePickerEndDatePlaceHolder", "", "startDate", "endDate", "fixStartEndDate", "(Ljava/lang/Long;Ljava/lang/Long;)Lkotlin/Pair;", "", "getDateInstructionText", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Ljava/lang/CharSequence;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarToolTipInstructions", "forContentDescription", "getEmptyDateText", "(Z)Ljava/lang/String;", "getNoEndDateText", "(Lorg/joda/time/LocalDate;Z)Ljava/lang/String;", "getCompleteDateText", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "selectDatesToolTipAndHintTextResId", "I", "getSelectDatesToolTipAndHintTextResId", "checkDaysBetween", "Z", "getCheckDaysBetween", "()Z", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel$TripDates;", "tripDates", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel$TripDates;", "getTripDates", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel$TripDates;", "setTripDates", "(Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel$TripDates;)V", "Lvt3/a;", "kotlin.jvm.PlatformType", "dateTextObservable", "Lvt3/a;", "getDateTextObservable", "()Lvt3/a;", "setDateTextObservable", "(Lvt3/a;)V", "labelTextObservable", "getLabelTextObservable", "setLabelTextObservable", "dateAccessibilityObservable", "getDateAccessibilityObservable", "Lvt3/b;", "datesUpdated", "Lvt3/b;", "getDatesUpdated", "()Lvt3/b;", "oldDatesSelection", "getOldDatesSelection", "newDatesSelection", "getNewDatesSelection", "dateSelectionChanged", "getDateSelectionChanged", "calendarTooltipTextObservable", "getCalendarTooltipTextObservable", "calendarTooltipContDescObservable", "getCalendarTooltipContDescObservable", "dateInstructionObservable", "getDateInstructionObservable", "", "dateSetObservable", "getDateSetObservable", "a11yFocusSelectDatesObservable", "getA11yFocusSelectDatesObservable", "setA11yFocusSelectDatesObservable", "bottomNoteTextObservable", "getBottomNoteTextObservable", "TripDates", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class CalendarViewModel {
    public static final int $stable = 8;

    @NotNull
    private C78331a<Unit> a11yFocusSelectDatesObservable;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final C78331a<CharSequence> bottomNoteTextObservable;

    @NotNull
    private final C78332b<String> calendarTooltipContDescObservable;

    @NotNull
    private final C78332b<Pair<String, String>> calendarTooltipTextObservable;

    @NotNull
    private final CalendarTracking calendarTracking;
    private final boolean checkDaysBetween;

    @NotNull
    private final C78331a<CharSequence> dateAccessibilityObservable;

    @NotNull
    private final C78332b<CharSequence> dateInstructionObservable;

    @NotNull
    private final C78332b<Boolean> dateSelectionChanged;

    @NotNull
    private final C78332b<Unit> dateSetObservable;

    @NotNull
    private C78331a<CharSequence> dateTextObservable;

    @NotNull
    private final C78332b<TripDates> datesUpdated;

    @NotNull
    private C78331a<CharSequence> labelTextObservable;

    @NotNull
    private final C78332b<Pair<LocalDate, LocalDate>> newDatesSelection;

    @NotNull
    private final C78332b<Pair<LocalDate, LocalDate>> oldDatesSelection;
    private final int selectDatesToolTipAndHintTextResId;

    @NotNull
    private final StringSource stringSource;
    private TripDates tripDates;

    @NotNull
    private final UDSDatePickerFactory udsDatePickerFactory;

    /* compiled from: CalendarViewModel.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel$TripDates;", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TripDates {
        public static final int $stable = 8;
        private final LocalDate endDate;
        private final LocalDate startDate;

        public TripDates(LocalDate localDate, LocalDate localDate2) {
            this.startDate = localDate;
            this.endDate = localDate2;
        }

        public static /* synthetic */ TripDates copy$default(TripDates tripDates, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                localDate = tripDates.startDate;
            }
            if ((i14 & 2) != 0) {
                localDate2 = tripDates.endDate;
            }
            return tripDates.copy(localDate, localDate2);
        }

        /* renamed from: component1, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        /* renamed from: component2, reason: from getter */
        public final LocalDate getEndDate() {
            return this.endDate;
        }

        @NotNull
        public final TripDates copy(LocalDate startDate, LocalDate endDate) {
            return new TripDates(startDate, endDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripDates)) {
                return false;
            }
            TripDates tripDates = (TripDates) other;
            return Intrinsics.m123810e(this.startDate, tripDates.startDate) && Intrinsics.m123810e(this.endDate, tripDates.endDate);
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public int hashCode() {
            LocalDate localDate = this.startDate;
            int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
            LocalDate localDate2 = this.endDate;
            return iHashCode + (localDate2 != null ? localDate2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripDates(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
        }
    }

    public CalendarViewModel(@NotNull StringSource stringSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        this.stringSource = stringSource;
        this.abTestEvaluator = abTestEvaluator;
        this.udsDatePickerFactory = udsDatePickerFactory;
        this.calendarTracking = calendarTracking;
        this.selectDatesToolTipAndHintTextResId = C10001R.string.select_dates_proper_case;
        this.checkDaysBetween = true;
        C78331a<CharSequence> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.dateTextObservable = c78331aM246046c;
        C78331a<CharSequence> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.labelTextObservable = c78331aM246046c2;
        C78331a<CharSequence> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.dateAccessibilityObservable = c78331aM246046c3;
        C78332b<TripDates> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.datesUpdated = c78332bM246056c;
        C78332b<Pair<LocalDate, LocalDate>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.oldDatesSelection = c78332bM246056c2;
        C78332b<Pair<LocalDate, LocalDate>> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.newDatesSelection = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.dateSelectionChanged = c78332bM246056c4;
        C78332b<Pair<String, String>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.calendarTooltipTextObservable = c78332bM246056c5;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.calendarTooltipContDescObservable = c78332bM246056c6;
        C78332b<CharSequence> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.dateInstructionObservable = c78332bM246056c7;
        C78332b<Unit> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.dateSetObservable = c78332bM246056c8;
        C78331a<Unit> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.a11yFocusSelectDatesObservable = c78331aM246046c4;
        C78331a<CharSequence> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.bottomNoteTextObservable = c78331aM246046c5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit getNewCalendar$lambda$3(CalendarViewModel calendarViewModel, Long l14, Long l15, Object obj) {
        Long lValueOf;
        Long lValueOf2;
        LocalDate localDate;
        LocalDate localDate2;
        Long l16;
        boolean z14 = true;
        if (obj instanceof C42822e) {
            C42822e c42822e = (C42822e) obj;
            F f14 = c42822e.f170659a;
            Long l17 = f14 instanceof Long ? (Long) f14 : null;
            S s14 = c42822e.f170660b;
            Pair<Long, Long> pairFixStartEndDate = calendarViewModel.fixStartEndDate(l17, s14 instanceof Long ? (Long) s14 : null);
            Long lM122967a = pairFixStartEndDate.m122967a();
            Long lM122968b = pairFixStartEndDate.m122968b();
            if (lM122967a != null) {
                long jLongValue = lM122967a.longValue();
                lValueOf2 = Long.valueOf(jLongValue);
                localDate = new LocalDate(jLongValue, DateTimeZone.UTC);
            } else {
                lValueOf2 = null;
                localDate = null;
            }
            if (lM122968b != null) {
                long jLongValue2 = lM122968b.longValue();
                lValueOf = Long.valueOf(jLongValue2);
                localDate2 = new LocalDate(jLongValue2, DateTimeZone.UTC);
            } else {
                lValueOf = null;
                localDate2 = null;
            }
        } else {
            if (!(obj == null ? true : obj instanceof Long) || (l16 = (Long) obj) == null) {
                lValueOf = null;
                lValueOf2 = null;
                localDate = null;
                localDate2 = null;
            } else {
                long jLongValue3 = l16.longValue();
                lValueOf2 = Long.valueOf(jLongValue3);
                localDate = new LocalDate(jLongValue3, DateTimeZone.UTC);
                lValueOf = null;
                localDate2 = null;
            }
        }
        C78332b<Pair<LocalDate, LocalDate>> c78332b = calendarViewModel.oldDatesSelection;
        TripDates tripDates = calendarViewModel.tripDates;
        LocalDate startDate = tripDates != null ? tripDates.getStartDate() : null;
        TripDates tripDates2 = calendarViewModel.tripDates;
        c78332b.onNext(new Pair<>(startDate, tripDates2 != null ? tripDates2.getEndDate() : null));
        calendarViewModel.newDatesSelection.onNext(new Pair<>(localDate, localDate2));
        C78332b<Boolean> c78332b2 = calendarViewModel.dateSelectionChanged;
        if (Intrinsics.m123810e(lValueOf2, l14) && Intrinsics.m123810e(lValueOf, l15)) {
            z14 = false;
        }
        c78332b2.onNext(Boolean.valueOf(z14));
        calendarViewModel.datesUpdated.onNext(new TripDates(localDate, localDate2));
        C78332b<Unit> c78332b3 = calendarViewModel.dateSetObservable;
        Unit unit = Unit.f159932a;
        c78332b3.onNext(unit);
        return unit;
    }

    private final String getStartDashEndDateString(LocalDate start, LocalDate end) {
        return CalendarDateFormatter.INSTANCE.formatStartDashEnd(this.stringSource, start, end);
    }

    private final String getStartToEndDateString(LocalDate start, LocalDate end) {
        return CalendarDateFormatter.INSTANCE.formatStartToEnd(this.stringSource, start, end);
    }

    public static /* synthetic */ String getToolTipContentDescription$default(CalendarViewModel calendarViewModel, LocalDate localDate, LocalDate localDate2, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getToolTipContentDescription");
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        return calendarViewModel.getToolTipContentDescription(localDate, localDate2, z14);
    }

    @NotNull
    public Pair<Long, Long> fixStartEndDate(Long startDate, Long endDate) {
        return new Pair<>(startDate, endDate);
    }

    @NotNull
    public final C78331a<Unit> getA11yFocusSelectDatesObservable() {
        return this.a11yFocusSelectDatesObservable;
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        return this.abTestEvaluator;
    }

    @NotNull
    public final C78331a<CharSequence> getBottomNoteTextObservable() {
        return this.bottomNoteTextObservable;
    }

    @NotNull
    public final String getCalendarCardDateText(LocalDate start, LocalDate end, boolean isContentDescription) {
        return (start == null || end == null) ? start != null ? getNoEndDateText(start, isContentDescription) : getEmptyDateText(isContentDescription) : getCompleteDateText(start, end, isContentDescription);
    }

    @NotNull
    public abstract CalendarRules getCalendarRules();

    @NotNull
    public abstract String getCalendarToolTipInstructions(LocalDate start, LocalDate end);

    @NotNull
    public final C78332b<String> getCalendarTooltipContDescObservable() {
        return this.calendarTooltipContDescObservable;
    }

    @NotNull
    public final C78332b<Pair<String, String>> getCalendarTooltipTextObservable() {
        return this.calendarTooltipTextObservable;
    }

    public boolean getCheckDaysBetween() {
        return this.checkDaysBetween;
    }

    @NotNull
    public abstract String getCompleteDateText(@NotNull LocalDate start, @NotNull LocalDate end, boolean forContentDescription);

    public CustomDateTitleProvider getCustomDateTitleProvider() {
        return null;
    }

    @NotNull
    public final C78331a<CharSequence> getDateAccessibilityObservable() {
        return this.dateAccessibilityObservable;
    }

    @NotNull
    public final String getDateAccessibilityText(@NotNull String datesLabel, @NotNull String durationDescription) {
        Intrinsics.checkNotNullParameter(datesLabel, "datesLabel");
        Intrinsics.checkNotNullParameter(durationDescription, "durationDescription");
        return CalendarDateFormatter.INSTANCE.getDateAccessibilityText(this.stringSource, datesLabel, durationDescription);
    }

    @NotNull
    public final C78332b<CharSequence> getDateInstructionObservable() {
        return this.dateInstructionObservable;
    }

    @NotNull
    public abstract CharSequence getDateInstructionText(LocalDate start, LocalDate end);

    public int getDatePickerEndDatePlaceHolder() {
        return C10001R.string.date_picker_end_date;
    }

    public int getDatePickerStartDatePlaceHolder() {
        return C10001R.string.date_picker_start_date;
    }

    @NotNull
    public final C78332b<Boolean> getDateSelectionChanged() {
        return this.dateSelectionChanged;
    }

    @NotNull
    public final C78332b<Unit> getDateSetObservable() {
        return this.dateSetObservable;
    }

    @NotNull
    public final C78331a<CharSequence> getDateTextObservable() {
        return this.dateTextObservable;
    }

    @NotNull
    public final C78332b<TripDates> getDatesUpdated() {
        return this.datesUpdated;
    }

    @NotNull
    public abstract String getEmptyDateText(boolean forContentDescription);

    @NotNull
    public final C78331a<CharSequence> getLabelTextObservable() {
        return this.labelTextObservable;
    }

    @NotNull
    public final UDSDatePicker<? extends Object> getNewCalendar() {
        CharSequence charSequenceM246049e;
        LocalDate endDate;
        DateTime dateTimeAtStartOfDay;
        LocalDate startDate;
        DateTime dateTimeAtStartOfDay2;
        TripDates tripDates = this.tripDates;
        String string = null;
        final Long lValueOf = (tripDates == null || (startDate = tripDates.getStartDate()) == null || (dateTimeAtStartOfDay2 = startDate.toDateTimeAtStartOfDay(DateTimeZone.UTC)) == null) ? null : Long.valueOf(dateTimeAtStartOfDay2.getMillis());
        TripDates tripDates2 = this.tripDates;
        final Long lValueOf2 = (tripDates2 == null || (endDate = tripDates2.getEndDate()) == null || (dateTimeAtStartOfDay = endDate.toDateTimeAtStartOfDay(DateTimeZone.UTC)) == null) ? null : Long.valueOf(dateTimeAtStartOfDay.getMillis());
        CharSequence charSequenceM246049e2 = this.bottomNoteTextObservable.m246049e();
        if (charSequenceM246049e2 != null && !StringsKt.m130339n0(charSequenceM246049e2) && (charSequenceM246049e = this.bottomNoteTextObservable.m246049e()) != null) {
            string = charSequenceM246049e.toString();
        }
        return this.udsDatePickerFactory.create(lValueOf, lValueOf2, string, getCalendarRules(), getCustomDateTitleProvider(), this.calendarTracking, getDatePickerStartDatePlaceHolder(), getDatePickerEndDatePlaceHolder(), new Function1() { // from class: com.expedia.bookings.androidcommon.calendar.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CalendarViewModel.getNewCalendar$lambda$3(this.f47400d, lValueOf, lValueOf2, obj);
            }
        });
    }

    @NotNull
    public final C78332b<Pair<LocalDate, LocalDate>> getNewDatesSelection() {
        return this.newDatesSelection;
    }

    @NotNull
    public abstract String getNoEndDateText(@NotNull LocalDate start, boolean forContentDescription);

    @NotNull
    public final C78332b<Pair<LocalDate, LocalDate>> getOldDatesSelection() {
        return this.oldDatesSelection;
    }

    public int getSelectDatesToolTipAndHintTextResId() {
        return this.selectDatesToolTipAndHintTextResId;
    }

    @NotNull
    public final String getStartDashEndDateWithDayString(@NotNull LocalDate start, @NotNull LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        String strLocalDateToEEEMMMd = LocaleBasedDateFormatUtils.localDateToEEEMMMd(start);
        return this.stringSource.template(C10001R.string.calendar_instructions_date_range_flight_extra_spacing_TEMPLATE).put("startdate", strLocalDateToEEEMMMd).put("enddate", LocaleBasedDateFormatUtils.localDateToEEEMMMd(end)).format().toString();
    }

    @NotNull
    public final String getStartToEndDateWithDayString(@NotNull LocalDate start, @NotNull LocalDate end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        String strLocalDateToEEEMMMd = LocaleBasedDateFormatUtils.localDateToEEEMMMd(start);
        return this.stringSource.template(C10001R.string.start_to_end_date_range_cont_desc_TEMPLATE).put("startdate", strLocalDateToEEEMMMd).put("enddate", LocaleBasedDateFormatUtils.localDateToEEEMMMd(end)).format().toString();
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public String getToolTipContDesc(LocalDate start, LocalDate end, boolean isRoundTripSearch) {
        return (start == null || end == null) ? (start == null || !isRoundTripSearch) ? start != null ? this.stringSource.template(C10001R.string.calendar_complete_tooltip_cont_desc_TEMPLATE).put("selecteddate", LocaleBasedDateFormatUtils.localDateToMMMd(start)).format().toString() : this.stringSource.fetch(getSelectDatesToolTipAndHintTextResId()) : this.stringSource.template(C10001R.string.calendar_start_date_tooltip_cont_desc_TEMPLATE).put("selecteddate", LocaleBasedDateFormatUtils.localDateToMMMd(start)).put("instructiontext", getCalendarToolTipInstructions(start, end)).format().toString() : this.stringSource.template(C10001R.string.calendar_complete_tooltip_cont_desc_TEMPLATE).put("selecteddate", getStartToEndDateString(start, end)).format().toString();
    }

    @NotNull
    public final String getToolTipContentDescription(LocalDate start, LocalDate end, boolean isRoundTripSearch) {
        return getToolTipContDesc(start, end, isRoundTripSearch);
    }

    @NotNull
    public final Pair<String, String> getToolTipText(LocalDate start, LocalDate end) {
        return new Pair<>(getToolTipTopText(start, end), getCalendarToolTipInstructions(start, end));
    }

    @NotNull
    public String getToolTipTopText(LocalDate start, LocalDate end) {
        return (start == null || end == null) ? start != null ? LocaleBasedDateFormatUtils.localDateToMMMd(start) : this.stringSource.fetch(getSelectDatesToolTipAndHintTextResId()) : getStartDashEndDateString(start, end);
    }

    public final TripDates getTripDates() {
        return this.tripDates;
    }

    public final void setA11yFocusSelectDatesObservable(@NotNull C78331a<Unit> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.a11yFocusSelectDatesObservable = c78331a;
    }

    public final void setDateTextObservable(@NotNull C78331a<CharSequence> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.dateTextObservable = c78331a;
    }

    public final void setLabelTextObservable(@NotNull C78331a<CharSequence> c78331a) {
        Intrinsics.checkNotNullParameter(c78331a, "<set-?>");
        this.labelTextObservable = c78331a;
    }

    public final void setTripDates(TripDates tripDates) {
        this.tripDates = tripDates;
    }
}
