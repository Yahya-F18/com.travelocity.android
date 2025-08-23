package com.expedia.legacy.search.p123vm;

import com.expedia.bookings.androidcommon.error.CoroutineNetworkErrorHandler;
import com.expedia.bookings.data.AbstractFlightSearchParams;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.flights.RecentSearch;
import com.expedia.bookings.data.packages.PackageRecentSearch;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.expedia.legacy.search.data.PackageRecentSearchDAO;
import com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel;
import com.expedia.legacy.tracking.PackagesSearchTracking;
import com.expedia.legacy.utils.FlightsDataUtil;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import ws3.AbstractC80849q;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PackagesRecentSearchViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001:\u00013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00020\u00112\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0!0 H\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00102¨\u00064"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/PackagesRecentSearchViewModel;", "Lcom/expedia/legacy/search/recentSearch/vm/RecentSearchViewModel;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "coroutineErrorHandler", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "recentSearchDao", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "tracking", "<init>", "(Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;Lcom/expedia/legacy/tracking/PackagesSearchTracking;)V", "Lcom/expedia/bookings/data/AbstractFlightSearchParams;", "searchParams", "Lcom/expedia/bookings/data/packages/PackageRecentSearch;", "convertSearchParams", "(Lcom/expedia/bookings/data/AbstractFlightSearchParams;)Lcom/expedia/bookings/data/packages/PackageRecentSearch;", "", "size", "", "trackRecentSearchCardDisplayed", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "trackRecentSearchCardClicked", "(II)V", "", "packageType", "setPackageTypeForTracking", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/flights/RecentSearch;", Navigation.NAV_RECENT_SEARCH_KEY, "Lxs3/c;", "insertRecentSearch", "(Lcom/expedia/bookings/data/flights/RecentSearch;)Lxs3/c;", "Lzs3/g;", "", "consumer", "fetchAllRecentSearches", "(Lzs3/g;)V", "deletePastSearch", "(Lcom/expedia/bookings/data/flights/RecentSearch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "getCoroutineErrorHandler", "()Lcom/expedia/bookings/androidcommon/error/CoroutineNetworkErrorHandler;", "Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "getRecentSearchDao", "()Lcom/expedia/legacy/search/data/PackageRecentSearchDAO;", "Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "getTracking", "()Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "maxCount", "I", "Ljava/lang/String;", "InsertPackageRecentSearchCallable", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class PackagesRecentSearchViewModel extends RecentSearchViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineNetworkErrorHandler coroutineErrorHandler;
    private final int maxCount;

    @NotNull
    private String packageType;

    @NotNull
    private final PackageRecentSearchDAO recentSearchDao;

    @NotNull
    private final PackagesSearchTracking tracking;

    /* compiled from: PackagesRecentSearchViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/PackagesRecentSearchViewModel$InsertPackageRecentSearchCallable;", "Ljava/util/concurrent/Callable;", "", Navigation.NAV_RECENT_SEARCH_KEY, "Lcom/expedia/bookings/data/packages/PackageRecentSearch;", "<init>", "(Lcom/expedia/legacy/search/vm/PackagesRecentSearchViewModel;Lcom/expedia/bookings/data/packages/PackageRecentSearch;)V", "getRecentSearch", "()Lcom/expedia/bookings/data/packages/PackageRecentSearch;", "call", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class InsertPackageRecentSearchCallable implements Callable<Object> {

        @NotNull
        private final PackageRecentSearch recentSearch;
        final /* synthetic */ PackagesRecentSearchViewModel this$0;

        public InsertPackageRecentSearchCallable(@NotNull PackagesRecentSearchViewModel packagesRecentSearchViewModel, PackageRecentSearch recentSearch) {
            Intrinsics.checkNotNullParameter(recentSearch, "recentSearch");
            this.this$0 = packagesRecentSearchViewModel;
            this.recentSearch = recentSearch;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            call();
            return Unit.f159932a;
        }

        @NotNull
        public final PackageRecentSearch getRecentSearch() {
            return this.recentSearch;
        }

        @Override // java.util.concurrent.Callable
        public void call() {
            this.this$0.getRecentSearchDao().insert(this.recentSearch);
            if (this.this$0.getRecentSearchDao().countForPackages() > this.this$0.maxCount) {
                this.this$0.getRecentSearchDao().delete(this.this$0.getRecentSearchDao().getOldestRecentSearchPackages());
            }
        }
    }

    public PackagesRecentSearchViewModel(@NotNull CoroutineNetworkErrorHandler coroutineErrorHandler, @NotNull PackageRecentSearchDAO recentSearchDao, @NotNull PackagesSearchTracking tracking) {
        Intrinsics.checkNotNullParameter(coroutineErrorHandler, "coroutineErrorHandler");
        Intrinsics.checkNotNullParameter(recentSearchDao, "recentSearchDao");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.coroutineErrorHandler = coroutineErrorHandler;
        this.recentSearchDao = recentSearchDao;
        this.tracking = tracking;
        this.maxCount = 3;
        this.packageType = "FLIGHT_HOTEL";
    }

    public static /* synthetic */ Object deletePastSearch$suspendImpl(PackagesRecentSearchViewModel packagesRecentSearchViewModel, RecentSearch recentSearch, Continuation<? super Unit> continuation) {
        PackageRecentSearchDAO packageRecentSearchDAO = packagesRecentSearchViewModel.recentSearchDao;
        Intrinsics.m123813h(recentSearch, "null cannot be cast to non-null type com.expedia.bookings.data.packages.PackageRecentSearch");
        packageRecentSearchDAO.delete((PackageRecentSearch) recentSearch);
        return Unit.f159932a;
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    public Object deletePastSearch(@NotNull RecentSearch recentSearch, @NotNull Continuation<? super Unit> continuation) {
        return deletePastSearch$suspendImpl(this, recentSearch, continuation);
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    public void fetchAllRecentSearches(@NotNull InterfaceC88517g<List<RecentSearch>> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.recentSearchDao.loadAllForPackages().m255807r(getSubscribeOn()).m255798h(getObserveOn()).m255804n(consumer);
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    @NotNull
    public CoroutineNetworkErrorHandler getCoroutineErrorHandler() {
        return this.coroutineErrorHandler;
    }

    @NotNull
    public final PackageRecentSearchDAO getRecentSearchDao() {
        return this.recentSearchDao;
    }

    @NotNull
    public final PackagesSearchTracking getTracking() {
        return this.tracking;
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    @NotNull
    public InterfaceC83962c insertRecentSearch(RecentSearch recentSearch) {
        Intrinsics.m123813h(recentSearch, "null cannot be cast to non-null type com.expedia.bookings.data.packages.PackageRecentSearch");
        InterfaceC83962c interfaceC83962cSubscribe = AbstractC80849q.fromCallable(new InsertPackageRecentSearchCallable(this, (PackageRecentSearch) recentSearch)).subscribeOn(getSubscribeOn()).observeOn(getObserveOn()).subscribe();
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        return interfaceC83962cSubscribe;
    }

    public final void setPackageTypeForTracking(@NotNull String packageType) {
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        this.packageType = packageType;
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    public void trackRecentSearchCardClicked(int index, int size) {
        if (Intrinsics.m123810e(this.packageType, "FLIGHT_HOTEL")) {
            this.tracking.trackRecentSearchItemClicked(index, size);
        } else {
            this.tracking.trackFCRecentSearchItemClicked(index, size);
        }
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    public void trackRecentSearchCardDisplayed(int size) {
        this.tracking.trackRecentSearchDisplayed(size);
    }

    @Override // com.expedia.legacy.search.recentSearch.p122vm.RecentSearchViewModel
    public PackageRecentSearch convertSearchParams(@NotNull AbstractFlightSearchParams searchParams) {
        String strValueOf;
        int adults;
        SuggestionV4.HierarchyInfo hierarchyInfo;
        SuggestionV4.Airport airport;
        SuggestionV4.HierarchyInfo hierarchyInfo2;
        SuggestionV4.Airport airport2;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        SuggestionV4 origin = searchParams.getOrigin();
        String str = (origin == null || (hierarchyInfo2 = origin.hierarchyInfo) == null || (airport2 = hierarchyInfo2.airport) == null) ? null : airport2.airportCode;
        String str2 = str == null ? "" : str;
        SuggestionV4 destination = searchParams.getDestination();
        String str3 = (destination == null || (hierarchyInfo = destination.hierarchyInfo) == null || (airport = hierarchyInfo.airport) == null) ? null : airport.airportCode;
        String str4 = str3 == null ? "" : str3;
        FlightsDataUtil.Companion companion = FlightsDataUtil.INSTANCE;
        String strM53917x = companion.generateGson().m53917x(searchParams.getOrigin());
        Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = strM53917x.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strM53917x2 = companion.generateGson().m53917x(searchParams.getDestination());
        Intrinsics.checkNotNullExpressionValue(strM53917x2, "toJson(...)");
        byte[] bytes2 = strM53917x2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strValueOf2 = String.valueOf(searchParams.getStartDate());
        LocalDate endDate = searchParams.getEndDate();
        if (endDate == null || (strValueOf = endDate.toString()) == null) {
            LocalDate startDate = searchParams.getStartDate();
            strValueOf = String.valueOf(startDate != null ? startDate.plusDays(1) : null);
        }
        String str5 = strValueOf;
        PackageSearchParams packageSearchParams = (PackageSearchParams) searchParams;
        PackageSearchParams.PackageType packageType = packageSearchParams.getPackageType();
        PackageSearchParams.PackageType packageType2 = PackageSearchParams.PackageType.FLIGHT_CAR;
        String str6 = Constants.DEFAULT_CABIN_CLASS;
        if (packageType != packageType2) {
            if (packageSearchParams.getPackageType() == PackageSearchParams.PackageType.HOTEL_CAR) {
                str6 = "";
            } else {
                String flightCabinClass = packageSearchParams.getFlightCabinClass();
                if (flightCabinClass != null) {
                    str6 = flightCabinClass;
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (packageSearchParams.isMultiRoomSearch()) {
            Map<Integer, Integer> multiRoomAdults = packageSearchParams.getMultiRoomAdults();
            ArrayList arrayList = new ArrayList(multiRoomAdults.size());
            Iterator<Map.Entry<Integer, Integer>> it = multiRoomAdults.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
            }
            adults = CollectionsKt.m123334h1(arrayList);
        } else {
            adults = searchParams.getAdults();
        }
        int i14 = adults;
        String strE0 = CollectionsKt.m123302E0(C41064g.m123538A(packageSearchParams.getMultiRoomChildren().values()), ",", null, null, 0, null, null, 62, null);
        boolean infantSeatingInLap = searchParams.getInfantSeatingInLap();
        String strE02 = CollectionsKt.m123302E0(packageSearchParams.getMultiRoomAdults().values(), ",", null, null, 0, null, null, 62, null);
        String childAges = packageSearchParams.getChildAges();
        return new PackageRecentSearch(str2, str4, bytes, bytes2, strValueOf2, str5, str6, jCurrentTimeMillis, i14, strE0, infantSeatingInLap, true, strE02, childAges == null ? "" : childAges, packageSearchParams.getPackageType().name());
    }
}
