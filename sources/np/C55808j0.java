package np;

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
import md0.ef1;
import md0.n91;
import md0.p91;
import md0.pd1;
import md0.td1;
import md0.ud1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchCriteriaFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lnp/j0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsSearchContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__travelerDetails", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np.j0 */
/* loaded from: classes14.dex */
public final class C55808j0 {

    /* renamed from: a */
    @NotNull
    public static final C55808j0 f221289a = new C55808j0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearchContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerDetails;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f221293e;

    static {
        C46499t c46499tM146484c = new C46499t.a("hasCreditRedemptionIntent", ye1.INSTANCE.m162790a()).m146484c();
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a(UrlParamsAndKeys.obidParam, companion.m149368a()).m146484c(), new C46499t.a("searchCriteriaMismatch", C46503v.m146497a(C46503v.m146498b(p91.INSTANCE.m155473a()))).m146484c(), new C46499t.a("tripType", C46503v.m146498b(ud1.INSTANCE.m159105b())).m146484c(), new C46499t.a("previousOriginalBookingId", companion.m149368a()).m146484c());
        __flightsSearchContext = listM123530q;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("ages", C46503v.m146497a(C46503v.m146498b(companion2.m147782a()))).m146484c(), new C46499t.a("count", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_TRAVELER_TYPE, C46503v.m146498b(td1.INSTANCE.m158531a())).m146484c());
        __travelerDetails = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("flightsSearchContext", C46503v.m146498b(n91.INSTANCE.m154295a())).m146486e(listM123530q).m146484c(), new C46499t.a("travelerDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(pd1.INSTANCE.m155539a())))).m146486e(listM123530q2).m146484c());
        f221293e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174080a() {
        return __root;
    }
}
