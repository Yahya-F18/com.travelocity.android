package com.expedia.hotels.main;

import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.data.SuggestionBuilder;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.navigation.ItinCheckoutUtil;
import com.expedia.flights.shared.FlightsConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/hotels/main/HotelActivityViewModel;", "", "Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;", "itinCheckoutUtil", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "<init>", "(Lcom/expedia/bookings/utils/navigation/ItinCheckoutUtil;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;)V", "Lkotlin/Function0;", "", "callback", "addFinishHotelActivityCallback", "(Lkotlin/jvm/functions/Function0;)V", "finishHotelActivity", "()V", "", "url", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getGroundTransferParameters", "(Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "getUserStateManager", "()Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "navigateToTrips", "Landroidx/lifecycle/e0;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "finishHotelActivityCallback", "Lkotlin/jvm/functions/Function0;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private Function0<Unit> finishHotelActivityCallback;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigateToTrips;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    public HotelActivityViewModel(@NotNull ItinCheckoutUtil itinCheckoutUtil, @NotNull IBaseUserStateManager userStateManager, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer) {
        Intrinsics.checkNotNullParameter(itinCheckoutUtil, "itinCheckoutUtil");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        this.userStateManager = userStateManager;
        this.navigateToTrips = tripsNavigationEventProducer.getNavigateToTrips();
        this.finishHotelActivityCallback = new Function0() { // from class: com.expedia.hotels.main.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        };
        itinCheckoutUtil.setFinishCurrentActivityCallback(new Function0() { // from class: com.expedia.hotels.main.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelActivityViewModel._init_$lambda$1(this.f52704d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(HotelActivityViewModel hotelActivityViewModel) {
        hotelActivityViewModel.finishHotelActivityCallback.invoke();
        return Unit.f159932a;
    }

    public final void addFinishHotelActivityCallback(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.finishHotelActivityCallback = callback;
    }

    public final void finishHotelActivity() {
        this.finishHotelActivityCallback.invoke();
    }

    @NotNull
    public final HotelSearchParams getGroundTransferParameters(String url) {
        LinkedHashMap linkedHashMap;
        String str;
        String str2;
        List listSplit$default;
        List listM0;
        if (url == null || (listSplit$default = StringsKt.split$default(url, new String[]{"?", "&"}, false, 0, 6, null)) == null || (listM0 = CollectionsKt.m123343m0(listSplit$default, 1)) == null) {
            linkedHashMap = null;
        } else {
            List list = listM0;
            linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List listSplit$default2 = StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, null);
                Pair pairM122991a = TuplesKt.m122991a(CollectionsKt.m123361v0(listSplit$default2), CollectionsKt.m123304G0(listSplit$default2));
                linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
            }
        }
        return new HotelSearchParams(new SuggestionBuilder().fullName((linkedHashMap == null || (str2 = (String) linkedHashMap.get(Constants.HOTEL_FILTER_HOTEL_NAME)) == null) ? null : C41405k.m130407J(str2, FlightsConstants.PLUS_OPERATOR, " ", false, 4, null)).hotelId(linkedHashMap != null ? (String) linkedHashMap.get("hotelId") : null).airportCode(linkedHashMap != null ? (String) linkedHashMap.get("airportCode") : null).build(), LocalDate.parse(linkedHashMap != null ? (String) linkedHashMap.get("pickUpDate") : null), LocalDate.parse(linkedHashMap != null ? (String) linkedHashMap.get("dropOffDate") : null), (linkedHashMap == null || (str = (String) linkedHashMap.get("adults")) == null) ? 0 : Integer.parseInt(str), C41062e.m123518e(0), true, null, null, null, null, null, null, null, false, false, false, linkedHashMap != null ? (String) linkedHashMap.get(Constants.HERO_IMAGE_ID) : null, 65472, null);
    }

    @NotNull
    public final AbstractC4088e0<Event<TripsAction>> getNavigateToTrips() {
        return this.navigateToTrips;
    }

    @NotNull
    public final IBaseUserStateManager getUserStateManager() {
        return this.userStateManager;
    }
}
