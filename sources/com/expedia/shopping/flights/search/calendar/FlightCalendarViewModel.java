package com.expedia.shopping.flights.search.calendar;

import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.bookings.androidcommon.calendar.CalendarRulesProvider;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.calendar.FetchCalendarRulesParameters;
import com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.packages.C16389R;
import com.expedia.shopping.flights.data.TripTypeExtensionsKt;
import com.expedia.shopping.flights.search.calendar.FlightCalendarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78331a;

/* compiled from: FlightCalendarViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010.R$\u0010/\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u001b\u0010;\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u0018¨\u0006<"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/calendar/FlightCalendarViewModel;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lvt3/a;", "Lcom/expedia/bookings/data/flights/FlightSearchParams$TripType;", "tripTypeSearchObservable", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "udsDatePickerFactory", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lvt3/a;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;Lcom/expedia/android/design/component/datepicker/CalendarTracking;)V", "Lorg/joda/time/LocalDate;", "date", "", "getFormattedDate", "(Lorg/joda/time/LocalDate;)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "start", "end", "", "getDateInstructionText", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Ljava/lang/CharSequence;", "getCalendarToolTipInstructions", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)Ljava/lang/String;", "", "forContentDescription", "getEmptyDateText", "(Z)Ljava/lang/String;", "getNoEndDateText", "(Lorg/joda/time/LocalDate;Z)Ljava/lang/String;", "getCompleteDateText", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)Ljava/lang/String;", "", "getDatePickerStartDatePlaceHolder", "()I", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "getFetchResources", "()Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lvt3/a;", "newStartingDateOfMultiDestCard", "Lorg/joda/time/LocalDate;", "getNewStartingDateOfMultiDestCard", "()Lorg/joda/time/LocalDate;", "setNewStartingDateOfMultiDestCard", "(Lorg/joda/time/LocalDate;)V", "oneWayRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "roundTripRules", "multiCityRules$delegate", "Lkotlin/Lazy;", "getMultiCityRules", "multiCityRules", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightCalendarViewModel extends CalendarViewModel {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    /* renamed from: multiCityRules$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy multiCityRules;
    private LocalDate newStartingDateOfMultiDestCard;

    @NotNull
    private final CalendarRules oneWayRules;

    @NotNull
    private final CalendarRules roundTripRules;

    @NotNull
    private final C78331a<FlightSearchParams.TripType> tripTypeSearchObservable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightCalendarViewModel(@NotNull IFetchResources fetchResources, @NotNull StringSource stringSource, @NotNull C78331a<FlightSearchParams.TripType> tripTypeSearchObservable, @NotNull ABTestEvaluator abTestEvaluator, @NotNull UDSDatePickerFactory udsDatePickerFactory, @NotNull CalendarTracking calendarTracking) {
        super(stringSource, abTestEvaluator, udsDatePickerFactory, calendarTracking);
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tripTypeSearchObservable, "tripTypeSearchObservable");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(udsDatePickerFactory, "udsDatePickerFactory");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        this.fetchResources = fetchResources;
        this.tripTypeSearchObservable = tripTypeSearchObservable;
        this.oneWayRules = CalendarRulesProvider.DefaultImpls.getRules$default(new FlightCalendarRulesProvider(fetchResources, false), null, 1, null);
        this.roundTripRules = CalendarRulesProvider.DefaultImpls.getRules$default(new FlightCalendarRulesProvider(fetchResources, true), null, 1, null);
        this.multiCityRules = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: c93.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightCalendarViewModel.multiCityRules_delegate$lambda$0(this.f39936d);
            }
        });
    }

    private final String getFormattedDate(LocalDate date) {
        return LocaleBasedDateFormatUtils.localDateToEEEMMMd(date);
    }

    private final CalendarRules getMultiCityRules() {
        return (CalendarRules) this.multiCityRules.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CalendarRules multiCityRules_delegate$lambda$0(FlightCalendarViewModel flightCalendarViewModel) {
        FlightCalendarRulesProvider flightCalendarRulesProvider = new FlightCalendarRulesProvider(flightCalendarViewModel.fetchResources, false);
        LocalDate localDate = flightCalendarViewModel.newStartingDateOfMultiDestCard;
        return flightCalendarRulesProvider.getRules(new FetchCalendarRulesParameters(localDate, localDate != null ? localDate.plusDays(flightCalendarViewModel.fetchResources.mo279873int(C9869R.integer.calendar_max_duration_range_flight)) : null));
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public CalendarRules getCalendarRules() {
        FlightSearchParams.TripType tripTypeM246049e = this.tripTypeSearchObservable.m246049e();
        Intrinsics.m123812g(tripTypeM246049e);
        if (TripTypeExtensionsKt.isRoundTrip(tripTypeM246049e)) {
            return this.roundTripRules;
        }
        FlightSearchParams.TripType tripTypeM246049e2 = this.tripTypeSearchObservable.m246049e();
        Intrinsics.m123812g(tripTypeM246049e2);
        return TripTypeExtensionsKt.isMultiDest(tripTypeM246049e2) ? getMultiCityRules() : this.oneWayRules;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getCalendarToolTipInstructions(LocalDate start, LocalDate end) {
        FlightSearchParams.TripType tripTypeM246049e = this.tripTypeSearchObservable.m246049e();
        Intrinsics.m123812g(tripTypeM246049e);
        return (TripTypeExtensionsKt.isRoundTrip(tripTypeM246049e) && end == null) ? getStringSource().fetch(C9869R.string.calendar_instructions_date_range_flight_select_return_date) : getStringSource().fetch(C10001R.string.calendar_drag_to_modify);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getCompleteDateText(@NotNull LocalDate start, @NotNull LocalDate end, boolean forContentDescription) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        if (!forContentDescription) {
            return getStartDashEndDateWithDayString(start, end);
        }
        return getDateAccessibilityText(getStringSource().fetch(C10001R.string.select_dates), getStartToEndDateWithDayString(start, end));
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public CharSequence getDateInstructionText(LocalDate start, LocalDate end) {
        if (start == null && end == null) {
            return getStringSource().fetch(C10001R.string.select_departure_date);
        }
        if (start != null && end == null) {
            return getNoEndDateText(start, false);
        }
        Intrinsics.m123812g(start);
        Intrinsics.m123812g(end);
        return getCompleteDateText(start, end, false);
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    public int getDatePickerStartDatePlaceHolder() {
        return Intrinsics.m123810e(getCalendarRules(), this.oneWayRules) ? C10001R.string.date_picker_start_date_one_way : super.getDatePickerStartDatePlaceHolder();
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getEmptyDateText(boolean forContentDescription) {
        return forContentDescription ? getStringSource().fetch(C10001R.string.select_travel_dates_cont_desc) : getStringSource().fetch(C10001R.string.select_dates);
    }

    @NotNull
    public final IFetchResources getFetchResources() {
        return this.fetchResources;
    }

    public final LocalDate getNewStartingDateOfMultiDestCard() {
        return this.newStartingDateOfMultiDestCard;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.CalendarViewModel
    @NotNull
    public String getNoEndDateText(@NotNull LocalDate start, boolean forContentDescription) {
        Intrinsics.checkNotNullParameter(start, "start");
        FlightSearchParams.TripType tripTypeM246049e = this.tripTypeSearchObservable.m246049e();
        Intrinsics.m123812g(tripTypeM246049e);
        if (TripTypeExtensionsKt.isRoundTrip(tripTypeM246049e)) {
            String string = getStringSource().template(C16389R.string.select_return_date_TEMPLATE).put("startdate", getFormattedDate(start)).format().toString();
            return forContentDescription ? getDateAccessibilityText(getStringSource().fetch(C10001R.string.select_dates), string) : string;
        }
        FlightSearchParams.TripType tripTypeM246049e2 = this.tripTypeSearchObservable.m246049e();
        Intrinsics.m123812g(tripTypeM246049e2);
        if (TripTypeExtensionsKt.isMultiDest(tripTypeM246049e2)) {
            return getStringSource().template(C10001R.string.calendar_instructions_date_range_flight_multi_dest_TEMPLATE).put("startdate", getFormattedDate(start)).format().toString();
        }
        String string2 = getStringSource().template(C10001R.string.calendar_instructions_date_range_flight_one_way_TEMPLATE).put("startdate", getFormattedDate(start)).format().toString();
        return forContentDescription ? getDateAccessibilityText(getStringSource().fetch(C10001R.string.select_dates), string2) : string2;
    }

    public final void setNewStartingDateOfMultiDestCard(LocalDate localDate) {
        this.newStartingDateOfMultiDestCard = localDate;
    }
}
