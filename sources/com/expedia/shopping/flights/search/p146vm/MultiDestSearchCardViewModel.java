package com.expedia.shopping.flights.search.p146vm;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import com.expedia.shopping.flights.search.calendar.FlightCalendarViewModel;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41069l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.ReadablePartial;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: MultiDestSearchCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R%\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00120\u00120#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R0\u0010)\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00120\u00120#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(\"\u0004\b+\u0010,R\u001b\u00100\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u000e¨\u00061"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardViewModel;", "", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "dependencySource", "", "position", "<init>", "(Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;I)V", "initialPositionOfCalendarViewModel", "", "resettingValidatingDate", "(I)V", "Lcom/expedia/shopping/flights/search/calendar/FlightCalendarViewModel;", "createCalendarViewModel", "()Lcom/expedia/shopping/flights/search/calendar/FlightCalendarViewModel;", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "dates", "", "onDatesChanged", "(Lkotlin/Pair;)Z", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestionV4", "", "formatSuggestion", "(Lcom/expedia/bookings/data/SuggestionV4;)Ljava/lang/String;", "modifyMdMapperValuesOnCrossButtonClick", "()V", "setupSubscriptions", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "getDependencySource", "()Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "I", "getPosition", "()I", "Lvt3/b;", "kotlin.jvm.PlatformType", "shouldShowAddFlightButton", "Lvt3/b;", "getShouldShowAddFlightButton", "()Lvt3/b;", "shouldShowCrossButton", "getShouldShowCrossButton", "setShouldShowCrossButton", "(Lvt3/b;)V", "calendarViewModel$delegate", "Lkotlin/Lazy;", "getCalendarViewModel", "calendarViewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class MultiDestSearchCardViewModel {
    public static final int $stable = 8;

    /* renamed from: calendarViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy calendarViewModel;

    @NotNull
    private final FlightSearchFragmentDependencySource dependencySource;
    private final int position;

    @NotNull
    private final C78332b<Boolean> shouldShowAddFlightButton;

    @NotNull
    private C78332b<Boolean> shouldShowCrossButton;

    public MultiDestSearchCardViewModel(@NotNull FlightSearchFragmentDependencySource dependencySource, int i14) {
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        this.dependencySource = dependencySource;
        this.position = i14;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.shouldShowAddFlightButton = c78332bM246056c;
        C78332b<Boolean> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.shouldShowCrossButton = c78332bM246056c2;
        this.calendarViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.vm.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MultiDestSearchCardViewModel.calendarViewModel_delegate$lambda$0(this.f55045d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightCalendarViewModel calendarViewModel_delegate$lambda$0(final MultiDestSearchCardViewModel multiDestSearchCardViewModel) {
        FlightCalendarViewModel flightCalendarViewModelCreateCalendarViewModel = multiDestSearchCardViewModel.createCalendarViewModel();
        CalendarViewModel[] arrayOfCalendarViewModel = multiDestSearchCardViewModel.dependencySource.getMultiDestSearchMapper().getArrayOfCalendarViewModel();
        int i14 = multiDestSearchCardViewModel.position;
        arrayOfCalendarViewModel[i14] = flightCalendarViewModelCreateCalendarViewModel;
        multiDestSearchCardViewModel.resettingValidatingDate(i14);
        flightCalendarViewModelCreateCalendarViewModel.getDatesUpdated().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.MultiDestSearchCardViewModel$calendarViewModel$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(CalendarViewModel.TripDates tripDates) {
                if (this.this$0.onDatesChanged(new Pair(tripDates.getStartDate(), tripDates.getEndDate()))) {
                    this.this$0.getDependencySource().getMultiDestSearchMapper().getArrayOfLocalDates()[this.this$0.getPosition()] = tripDates.getStartDate();
                } else {
                    this.this$0.getDependencySource().getMultiDestSearchMapper().getArrayOfLocalDates()[this.this$0.getPosition()] = null;
                }
                MultiDestSearchCardViewModel multiDestSearchCardViewModel2 = this.this$0;
                multiDestSearchCardViewModel2.resettingValidatingDate(multiDestSearchCardViewModel2.getPosition() + 1);
            }
        });
        flightCalendarViewModelCreateCalendarViewModel.getLabelTextObservable().onNext(multiDestSearchCardViewModel.dependencySource.getStringSource().fetch(C10001R.string.select_departure_date));
        return flightCalendarViewModelCreateCalendarViewModel;
    }

    private final FlightCalendarViewModel createCalendarViewModel() {
        IFetchResources fetchResources = this.dependencySource.getFetchResources();
        StringSource stringSource = this.dependencySource.getStringSource();
        C78331a c78331aM246047d = C78331a.m246047d(FlightSearchParams.TripType.MULTI_DEST);
        Intrinsics.checkNotNullExpressionValue(c78331aM246047d, "createDefault(...)");
        return new FlightCalendarViewModel(fetchResources, stringSource, c78331aM246047d, this.dependencySource.getAbTestEvaluator(), this.dependencySource.getUdsDatePickerFactory(), this.dependencySource.getCalendarTracking());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onDatesChanged(Pair<LocalDate, LocalDate> dates) {
        LocalDate localDateM122967a = dates.m122967a();
        LocalDate localDateM122968b = dates.m122968b();
        getCalendarViewModel().setTripDates(new CalendarViewModel.TripDates(localDateM122967a, null));
        getCalendarViewModel().getDateTextObservable().onNext(getCalendarViewModel().getCalendarCardDateText(localDateM122967a, localDateM122968b, false));
        getCalendarViewModel().getDateInstructionObservable().onNext(getCalendarViewModel().getDateInstructionText(localDateM122967a, localDateM122968b));
        getCalendarViewModel().getCalendarTooltipTextObservable().onNext(getCalendarViewModel().getToolTipText(localDateM122967a, localDateM122968b));
        getCalendarViewModel().getLabelTextObservable().onNext(this.dependencySource.getStringSource().fetch(C10001R.string.select_departure_date));
        return localDateM122967a != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resettingValidatingDate(int initialPositionOfCalendarViewModel) {
        LocalDate localDate;
        Iterator it = C41069l.m123562W(ArraysKt___ArraysKt.m123250c1(ArraysKt___ArraysKt.m123222O0(this.dependencySource.getMultiDestSearchMapper().getArrayOfLocalDates(), new IntRange(0, this.position)))).iterator();
        while (true) {
            if (!it.hasNext()) {
                localDate = null;
                break;
            } else {
                localDate = (LocalDate) it.next();
                if (localDate != null) {
                    break;
                }
            }
        }
        int length = this.dependencySource.getMultiDestSearchMapper().getArrayOfCalendarViewModel().length;
        while (initialPositionOfCalendarViewModel < length) {
            CalendarViewModel calendarViewModel = this.dependencySource.getMultiDestSearchMapper().getArrayOfCalendarViewModel()[initialPositionOfCalendarViewModel];
            if (calendarViewModel != null) {
                FlightCalendarViewModel flightCalendarViewModel = (FlightCalendarViewModel) calendarViewModel;
                flightCalendarViewModel.setNewStartingDateOfMultiDestCard(localDate);
                if (localDate != null) {
                    LocalDate localDate2 = this.dependencySource.getMultiDestSearchMapper().getArrayOfLocalDates()[initialPositionOfCalendarViewModel];
                    if ((localDate2 != null ? localDate2.compareTo((ReadablePartial) localDate) : 0) < 0) {
                        this.dependencySource.getMultiDestSearchMapper().getArrayOfLocalDates()[initialPositionOfCalendarViewModel] = null;
                        this.dependencySource.getMultiDestSearchMapper().getUpdateCard().onNext(Integer.valueOf(initialPositionOfCalendarViewModel));
                        flightCalendarViewModel.setNewStartingDateOfMultiDestCard(localDate);
                    }
                }
            }
            initialPositionOfCalendarViewModel++;
        }
    }

    @NotNull
    public final String formatSuggestion(@NotNull SuggestionV4 suggestionV4) {
        String str;
        Intrinsics.checkNotNullParameter(suggestionV4, "suggestionV4");
        SuggestionV4.RegionNames regionNames = suggestionV4.regionNames;
        if (regionNames != null && (str = regionNames.lastSearchName) != null) {
            return str;
        }
        String str2 = regionNames != null ? regionNames.displayName : null;
        return str2 == null ? "" : str2;
    }

    @NotNull
    public final FlightCalendarViewModel getCalendarViewModel() {
        return (FlightCalendarViewModel) this.calendarViewModel.getValue();
    }

    @NotNull
    public final FlightSearchFragmentDependencySource getDependencySource() {
        return this.dependencySource;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final C78332b<Boolean> getShouldShowAddFlightButton() {
        return this.shouldShowAddFlightButton;
    }

    @NotNull
    public final C78332b<Boolean> getShouldShowCrossButton() {
        return this.shouldShowCrossButton;
    }

    public final void modifyMdMapperValuesOnCrossButtonClick() {
        this.dependencySource.getMultiDestSearchMapper().getArrayOfOrigins()[this.position] = new SuggestionV4();
        this.dependencySource.getMultiDestSearchMapper().getArrayOfDestinations()[this.position] = new SuggestionV4();
        this.dependencySource.getMultiDestSearchMapper().getArrayOfLocalDates()[this.position] = null;
    }

    public final void setShouldShowCrossButton(@NotNull C78332b<Boolean> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.shouldShowCrossButton = c78332b;
    }

    public final void setupSubscriptions() {
        this.dependencySource.getMultiDestSearchMapper().getCountOfOriginDestinationCards().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.vm.MultiDestSearchCardViewModel.setupSubscriptions.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                MultiDestSearchCardViewModel.this.getShouldShowAddFlightButton().onNext(Boolean.valueOf(MultiDestSearchCardViewModel.this.getPosition() == num.intValue() - 1 && num.intValue() != 5));
                MultiDestSearchCardViewModel.this.getShouldShowCrossButton().onNext(Boolean.valueOf(MultiDestSearchCardViewModel.this.getPosition() == num.intValue() - 1 && num.intValue() != 2));
            }
        });
    }
}
