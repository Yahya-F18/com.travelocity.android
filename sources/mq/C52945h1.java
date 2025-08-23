package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.bf1;
import md0.ec0;
import md0.ef1;
import md0.gx1;
import md0.i51;
import md0.n91;
import md0.pd1;
import md0.t11;
import md0.td1;
import md0.u91;
import md0.ud1;
import md0.uz0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySearchCriteriaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmq/h1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsSearchContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__previousFlightSelections", "d", "__departureDate", "e", "__journeyCriteria", PhoneLaunchActivity.TAG, "__searchPreferences", "g", "__travelerDetails", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.h1 */
/* loaded from: classes14.dex */
public final class C52945h1 {

    /* renamed from: a */
    @NotNull
    public static final C52945h1 f212179a = new C52945h1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearchContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __previousFlightSelections;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __departureDate;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriteria;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchPreferences;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerDetails;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(UrlParamsAndKeys.jcidParam, companion.m149368a()).m146484c(), new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c(), new C46499t.a(UrlParamsAndKeys.obidParam, companion.m149368a()).m146484c(), new C46499t.a("previousOriginalBookingId", companion.m149368a()).m146484c());
        __flightsSearchContext = listM123530q;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("journeyIndex", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("offerIdentifier", C46503v.m146498b(companion.m149368a())).m146484c());
        __previousFlightSelections = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion2.m147782a())).m146484c());
        __departureDate = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("departureDate", C46503v.m146498b(ec0.INSTANCE.m149322a())).m146486e(listM123530q3).m146484c(), new C46499t.a("destination", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("origin", C46503v.m146498b(companion.m149368a())).m146484c());
        __journeyCriteria = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("advancedFilters", C46503v.m146497a(C46503v.m146498b(uz0.INSTANCE.m159449a()))).m146484c(), new C46499t.a("airline", companion.m149368a()).m146484c(), new C46499t.a("cabinClass", C46503v.m146498b(t11.INSTANCE.m158328a())).m146484c());
        __searchPreferences = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("ages", C46503v.m146497a(C46503v.m146498b(companion2.m147782a()))).m146484c(), new C46499t.a("count", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_TRAVELER_TYPE, C46503v.m146498b(td1.INSTANCE.m158531a())).m146484c());
        __travelerDetails = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("flightsSearchContext", C46503v.m146498b(n91.INSTANCE.m154295a())).m146486e(listM123530q).m146484c(), new C46499t.a("previousFlightSelections", C46503v.m146497a(C46503v.m146498b(gx1.INSTANCE.m150766a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("journeyCriteria", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(i51.INSTANCE.m151451a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("searchPreferences", u91.INSTANCE.m159041a()).m146486e(listM123530q5).m146484c(), new C46499t.a("travelerDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(pd1.INSTANCE.m155539a())))).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166430a() {
        return __root;
    }
}
