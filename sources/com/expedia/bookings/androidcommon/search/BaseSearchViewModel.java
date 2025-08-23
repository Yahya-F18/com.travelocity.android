package com.expedia.bookings.androidcommon.search;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.BaseSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.TravelerParams;
import com.expedia.bookings.utils.RxKt;
import com.expedia.bookings.utils.SuggestionStrUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;

/* compiled from: BaseSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u001bJ\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ'\u0010#\u001a\u00020\u00062\u0016\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160!H\u0015¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u00062\u0016\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00160!H\u0004¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R%\u0010,\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R%\u00100\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00100\u00100*8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R%\u00102\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00060\u00060*8\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/R%\u00104\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00060\u00060*8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R%\u00106\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00060\u00060*8\u0006¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b7\u0010/R%\u00108\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/R%\u0010:\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010/R%\u0010>\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010=0=0<8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR%\u0010B\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\bB\u0010-\u001a\u0004\bC\u0010/R%\u0010D\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00100\u00100*8\u0006¢\u0006\f\n\u0004\bD\u0010-\u001a\u0004\bE\u0010/R%\u0010F\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\bF\u0010-\u001a\u0004\bG\u0010/R%\u0010H\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00120\u00120*8\u0006¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\bI\u0010/R\u001b\u0010M\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010\u000eR \u0010O\u001a\b\u0012\u0004\u0012\u00020\u001c0N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR \u0010S\u001a\b\u0012\u0004\u0012\u00020\u001c0N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010RR(\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060N8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010R\"\u0004\bW\u0010X¨\u0006Y"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/BaseSearchViewModel;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "updateTraveler", "()V", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "getParamsBuilder", "()Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "createCalendarViewModel", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "validateDateChangedAndShowError", "", "isOrigin", "", "getClearSearchButtonContentDescription", "(Z)Ljava/lang/String;", "getContentDescriptionOnClickOfClearSearchButton", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "datesUpdated", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "()Lorg/joda/time/LocalDate;", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "setOriginText", "(Lcom/expedia/bookings/data/SuggestionV4;)V", "setDestinationText", "Lkotlin/Pair;", "dates", "onDatesChanged", "(Lkotlin/Pair;)V", "setSelectedDate", "clearDestinationLocation", "getTravelersCardLabel", "()Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lvt3/b;", "kotlin.jvm.PlatformType", "locationTextObservable", "Lvt3/b;", "getLocationTextObservable", "()Lvt3/b;", "searchButtonObservable", "getSearchButtonObservable", "errorNoDestinationObservable", "getErrorNoDestinationObservable", "errorNoOriginObservable", "getErrorNoOriginObservable", "errorNoDatesObservable", "getErrorNoDatesObservable", "errorMaxDurationObservable", "getErrorMaxDurationObservable", "errorMaxRangeObservable", "getErrorMaxRangeObservable", "Lvt3/a;", "Lcom/expedia/bookings/data/TravelerParams;", "travelersObservable", "Lvt3/a;", "getTravelersObservable", "()Lvt3/a;", "errorOriginSameAsDestinationObservable", "getErrorOriginSameAsDestinationObservable", "hasValidDatesObservable", "getHasValidDatesObservable", "formattedOriginObservable", "getFormattedOriginObservable", "formattedDestinationObservable", "getFormattedDestinationObservable", "calendarViewModel$delegate", "Lkotlin/Lazy;", "getCalendarViewModel", "calendarViewModel", "Lws3/x;", "originLocationObserver", "Lws3/x;", "getOriginLocationObserver", "()Lws3/x;", "destinationLocationObserver", "getDestinationLocationObserver", "requiredSearchParamsObserver", "getRequiredSearchParamsObserver", "setRequiredSearchParamsObserver", "(Lws3/x;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseSearchViewModel {
    public static final int $stable = 8;

    /* renamed from: calendarViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy calendarViewModel;

    @NotNull
    private final InterfaceC80856x<SuggestionV4> destinationLocationObserver;

    @NotNull
    private final C78332b<String> errorMaxDurationObservable;

    @NotNull
    private final C78332b<String> errorMaxRangeObservable;

    @NotNull
    private final C78332b<Unit> errorNoDatesObservable;

    @NotNull
    private final C78332b<Unit> errorNoDestinationObservable;

    @NotNull
    private final C78332b<Unit> errorNoOriginObservable;

    @NotNull
    private final C78332b<String> errorOriginSameAsDestinationObservable;

    @NotNull
    private final C78332b<String> formattedDestinationObservable;

    @NotNull
    private final C78332b<String> formattedOriginObservable;

    @NotNull
    private final C78332b<Boolean> hasValidDatesObservable;

    @NotNull
    private final C78332b<String> locationTextObservable;

    @NotNull
    private final InterfaceC80856x<SuggestionV4> originLocationObserver;

    @NotNull
    private InterfaceC80856x<Unit> requiredSearchParamsObserver;

    @NotNull
    private final C78332b<Boolean> searchButtonObservable;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78331a<TravelerParams> travelersObservable;

    public BaseSearchViewModel(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.locationTextObservable = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.searchButtonObservable = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.errorNoDestinationObservable = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.errorNoOriginObservable = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.errorNoDatesObservable = c78332bM246056c5;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.errorMaxDurationObservable = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.errorMaxRangeObservable = c78332bM246056c7;
        C78331a<TravelerParams> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.travelersObservable = c78331aM246046c;
        C78332b<String> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.errorOriginSameAsDestinationObservable = c78332bM246056c8;
        C78332b<Boolean> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.hasValidDatesObservable = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.formattedOriginObservable = c78332bM246056c10;
        C78332b<String> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.formattedDestinationObservable = c78332bM246056c11;
        this.calendarViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.androidcommon.search.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseSearchViewModel.calendarViewModel_delegate$lambda$0(this.f47879d);
            }
        });
        updateTraveler();
        this.originLocationObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.bookings.androidcommon.search.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSearchViewModel.originLocationObserver$lambda$1(this.f47880d, (SuggestionV4) obj);
            }
        });
        this.destinationLocationObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.bookings.androidcommon.search.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSearchViewModel.destinationLocationObserver$lambda$2(this.f47881d, (SuggestionV4) obj);
            }
        });
        this.requiredSearchParamsObserver = RxKt.endlessObserver(new Function1() { // from class: com.expedia.bookings.androidcommon.search.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseSearchViewModel.requiredSearchParamsObserver$lambda$3(this.f47882d, (Unit) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CalendarViewModel calendarViewModel_delegate$lambda$0(final BaseSearchViewModel baseSearchViewModel) {
        CalendarViewModel calendarViewModelCreateCalendarViewModel = baseSearchViewModel.createCalendarViewModel();
        calendarViewModelCreateCalendarViewModel.getDatesUpdated().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.BaseSearchViewModel$calendarViewModel$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(CalendarViewModel.TripDates tripDates) {
                this.this$0.datesUpdated(tripDates.getStartDate(), tripDates.getEndDate());
                this.this$0.validateDateChangedAndShowError();
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.BaseSearchViewModel$calendarViewModel$2$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        return calendarViewModelCreateCalendarViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit destinationLocationObserver$lambda$2(BaseSearchViewModel baseSearchViewModel, SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        baseSearchViewModel.setDestinationText(suggestion);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit originLocationObserver$lambda$1(BaseSearchViewModel baseSearchViewModel, SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        baseSearchViewModel.setOriginText(suggestion);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requiredSearchParamsObserver$lambda$3(BaseSearchViewModel baseSearchViewModel, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        baseSearchViewModel.searchButtonObservable.onNext(Boolean.valueOf(baseSearchViewModel.getParamsBuilder().areRequiredParamsFilled()));
        return Unit.f159932a;
    }

    private final void updateTraveler() {
        this.travelersObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.BaseSearchViewModel.updateTraveler.1
            @Override // zs3.InterfaceC88517g
            public final void accept(TravelerParams travelerParams) {
                BaseSearchViewModel.this.getParamsBuilder().adults(travelerParams.getNumberOfAdults());
                BaseSearchViewModel.this.getParamsBuilder().children(travelerParams.getChildrenAges());
                BaseSearchViewModel.this.getRequiredSearchParamsObserver().onNext(Unit.f159932a);
            }
        });
    }

    public final void clearDestinationLocation() {
        getParamsBuilder().destination(null);
        this.formattedDestinationObservable.onNext("");
        getRequiredSearchParamsObserver().onNext(Unit.f159932a);
    }

    @NotNull
    public abstract CalendarViewModel createCalendarViewModel();

    public final void datesUpdated(LocalDate startDate, LocalDate endDate) {
        onDatesChanged(new Pair<>(startDate, endDate));
    }

    public final LocalDate endDate() {
        CalendarViewModel.TripDates tripDates = getCalendarViewModel().getTripDates();
        if (tripDates != null) {
            return tripDates.getEndDate();
        }
        return null;
    }

    @NotNull
    public final CalendarViewModel getCalendarViewModel() {
        return (CalendarViewModel) this.calendarViewModel.getValue();
    }

    @NotNull
    public abstract String getClearSearchButtonContentDescription(boolean isOrigin);

    @NotNull
    public abstract String getContentDescriptionOnClickOfClearSearchButton(boolean isOrigin);

    @NotNull
    public InterfaceC80856x<SuggestionV4> getDestinationLocationObserver() {
        return this.destinationLocationObserver;
    }

    @NotNull
    public final C78332b<String> getErrorMaxDurationObservable() {
        return this.errorMaxDurationObservable;
    }

    @NotNull
    public final C78332b<String> getErrorMaxRangeObservable() {
        return this.errorMaxRangeObservable;
    }

    @NotNull
    public final C78332b<Unit> getErrorNoDatesObservable() {
        return this.errorNoDatesObservable;
    }

    @NotNull
    public final C78332b<Unit> getErrorNoDestinationObservable() {
        return this.errorNoDestinationObservable;
    }

    @NotNull
    public final C78332b<Unit> getErrorNoOriginObservable() {
        return this.errorNoOriginObservable;
    }

    @NotNull
    public final C78332b<String> getErrorOriginSameAsDestinationObservable() {
        return this.errorOriginSameAsDestinationObservable;
    }

    @NotNull
    public final C78332b<String> getFormattedDestinationObservable() {
        return this.formattedDestinationObservable;
    }

    @NotNull
    public final C78332b<String> getFormattedOriginObservable() {
        return this.formattedOriginObservable;
    }

    @NotNull
    public final C78332b<Boolean> getHasValidDatesObservable() {
        return this.hasValidDatesObservable;
    }

    @NotNull
    public final C78332b<String> getLocationTextObservable() {
        return this.locationTextObservable;
    }

    @NotNull
    public InterfaceC80856x<SuggestionV4> getOriginLocationObserver() {
        return this.originLocationObserver;
    }

    @NotNull
    public abstract BaseSearchParams.Builder getParamsBuilder();

    @NotNull
    public InterfaceC80856x<Unit> getRequiredSearchParamsObserver() {
        return this.requiredSearchParamsObserver;
    }

    @NotNull
    public final C78332b<Boolean> getSearchButtonObservable() {
        return this.searchButtonObservable;
    }

    @NotNull
    public String getTravelersCardLabel() {
        return this.stringSource.fetch(C10001R.string.travelers);
    }

    @NotNull
    public final C78331a<TravelerParams> getTravelersObservable() {
        return this.travelersObservable;
    }

    public void onDatesChanged(@NotNull Pair<LocalDate, LocalDate> dates) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        setSelectedDate(dates);
        getRequiredSearchParamsObserver().onNext(Unit.f159932a);
    }

    public final void setDestinationText(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        getParamsBuilder().destination(suggestion);
        StringSource stringSource = this.stringSource;
        String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        this.formattedDestinationObservable.onNext(SuggestionStrUtils.formatAirportName(stringSource.stripHtml(displayNameOrAnyAvailable)));
        getRequiredSearchParamsObserver().onNext(Unit.f159932a);
    }

    public final void setOriginText(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        getParamsBuilder().origin(suggestion);
        StringSource stringSource = this.stringSource;
        String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        this.formattedOriginObservable.onNext(SuggestionStrUtils.formatAirportName(stringSource.stripHtml(displayNameOrAnyAvailable)));
        getRequiredSearchParamsObserver().onNext(Unit.f159932a);
    }

    public void setRequiredSearchParamsObserver(@NotNull InterfaceC80856x<Unit> interfaceC80856x) {
        Intrinsics.checkNotNullParameter(interfaceC80856x, "<set-?>");
        this.requiredSearchParamsObserver = interfaceC80856x;
    }

    public final void setSelectedDate(@NotNull Pair<LocalDate, LocalDate> dates) {
        Intrinsics.checkNotNullParameter(dates, "dates");
        getCalendarViewModel().setTripDates(new CalendarViewModel.TripDates(dates.m122970e(), dates.m122971f()));
        getParamsBuilder().startDate(dates.m122970e());
        getParamsBuilder().endDate(dates.m122971f());
    }

    public final LocalDate startDate() {
        CalendarViewModel.TripDates tripDates = getCalendarViewModel().getTripDates();
        if (tripDates != null) {
            return tripDates.getStartDate();
        }
        return null;
    }

    public abstract void validateDateChangedAndShowError();
}
