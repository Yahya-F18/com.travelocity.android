package com.expedia.cars.search;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.cars.map.CarMapSharedViewModel;
import com.expedia.cars.navigation.ViewType;
import com.expedia.cars.search.calendar.CarsCalendarViewModel;
import java.util.Map;
import kb2.TripsSaveItemVM;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;
import p579rl.CarsSearchResultsQuery;
import p760y0.SnapshotStateMap;
import s30.TripsSaveItem;
import s72.UISPrimePageIdentity;

/* compiled from: CarSearchResultsViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R&\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a0\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010#R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\"\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u000104038&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, m122960d2 = {"Lcom/expedia/cars/search/CarSearchResultsViewModel;", "", "", "isDropOff", "Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;", "getCalendarViewModel", "(Z)Lcom/expedia/cars/search/calendar/CarsCalendarViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/cars/map/CarMapSharedViewModel;", "getCarMapSharedViewModel", "()Lcom/expedia/cars/map/CarMapSharedViewModel;", "Ls30/zj;", "tripsSaveItem", "Lkb2/s1;", "getTripsSaveItemVM", "(Ls30/zj;)Lkb2/s1;", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Law3/s0;", "Lcom/expedia/cars/search/CarSearchResultViewState;", "getViewState", "()Law3/s0;", "viewState", "Ly0/x;", "", "Lcom/expedia/cars/search/CarBRLResultsState;", "getCarsBRLStateMap", "carsBRLStateMap", "Law3/i;", "Ll7/l0;", "Lrl/g$j;", "getSearchResults", "()Law3/i;", "searchResults", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent;", "", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Lcom/expedia/cars/search/CarSearchResultsEffect;", "getEffect", "effect", "Ln0/i1;", "Lcom/expedia/cars/navigation/ViewType;", "getCurrentScreen", "()Ln0/i1;", "currentScreen", "", "", "getTraceIdsMap", "()Ljava/util/Map;", "traceIdsMap", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarSearchResultsViewModel {
    @NotNull
    Function1<CarSearchResultsEvent, Unit> getAction();

    @NotNull
    CarsCalendarViewModel getCalendarViewModel(boolean isDropOff);

    @NotNull
    /* renamed from: getCarMapSharedViewModel */
    CarMapSharedViewModel getCarsMapSharedViewModel();

    @NotNull
    InterfaceC5625s0<SnapshotStateMap<Integer, CarBRLResultsState>> getCarsBRLStateMap();

    @NotNull
    InterfaceC53449i1<ViewType> getCurrentScreen();

    @NotNull
    InterfaceC5604i<CarSearchResultsEffect> getEffect();

    @NotNull
    UISPrimePageIdentity getPageIdentity();

    @NotNull
    InterfaceC5604i<C43175l0<CarsSearchResultsQuery.CarSearchListing>> getSearchResults();

    @NotNull
    StringSource getStringSource();

    @NotNull
    Map<Object, String> getTraceIdsMap();

    @NotNull
    TripsSaveItemVM getTripsSaveItemVM(@NotNull TripsSaveItem tripsSaveItem);

    @NotNull
    InterfaceC5625s0<CarSearchResultViewState> getViewState();
}
