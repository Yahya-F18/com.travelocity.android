package bs;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.mz0;
import md0.rr0;
import md0.u81;
import mq.C53001w;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatInfoFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lbs/f0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__amenities", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__closeSeat", "d", "__selectSeat", "e", "__unselectSeat", PhoneLaunchActivity.TAG, "__priceInfoSummary", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bs.f0 */
/* loaded from: classes14.dex */
public final class C6944f0 {

    /* renamed from: a */
    @NotNull
    public static final C6944f0 f36291a = new C6944f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeSeat;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectSeat;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __unselectSeat;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInfoSummary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f36298h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextList", C41063f.m123530q("EGDSBulletedList", "EGDSOrderedList", "EGDSTextIconList", "EGDSUnorderedList")).m146496c(C6945g.f36299a.m29763a()).m146494a());
        __amenities = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsActionButton", C41062e.m123518e("FlightsActionButton"));
        C53001w c53001w = C53001w.f212442a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c53001w.m166486a()).m146494a());
        __closeSeat = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsActionButton", C41062e.m123518e("FlightsActionButton")).m146496c(c53001w.m166486a()).m146494a());
        __selectSeat = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsActionButton", C41062e.m123518e("FlightsActionButton")).m146496c(c53001w.m166486a()).m146494a());
        __unselectSeat = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceInfoSummary", C41062e.m123518e("FlightsPriceInfoSummary")).m146496c(C6937c.f36258a.m29755a()).m146494a());
        __priceInfoSummary = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, rr0.INSTANCE.m156924a()).m146486e(listM123530q).m146484c();
        mz0.Companion companion2 = mz0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("closeSeat", C46503v.m146498b(companion2.m154148a())).m146486e(listM123530q2).m146484c(), new C46499t.a("selectSeat", C46503v.m146498b(companion2.m154148a())).m146486e(listM123530q3).m146484c(), new C46499t.a("unselectSeat", C46503v.m146498b(companion2.m154148a())).m146486e(listM123530q4).m146484c(), new C46499t.a("priceInfoSummary", u81.INSTANCE.m159027a()).m146486e(listM123530q5).m146484c(), new C46499t.a("ancillaryToken", companion.m149368a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f36298h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m29762a() {
        return __root;
    }
}
