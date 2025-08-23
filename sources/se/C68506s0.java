package se;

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
import md0.sm0;
import md0.up0;
import md0.y21;
import org.jetbrains.annotations.NotNull;
import p288he.C31887f;
import p288he.C31916m0;

/* compiled from: BookingServicingFlightLegDetailsFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/s0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightInfo", "d", "__flightsDetailedJourneyInformation", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.s0 */
/* loaded from: classes13.dex */
public final class C68506s0 {

    /* renamed from: a */
    @NotNull
    public static final C68506s0 f274475a = new C68506s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetailedJourneyInformation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f274480f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __badge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSGraphicText", C41062e.m123518e("EGDSGraphicText")).m146496c(C31916m0.f119956a.m94603a()).m146494a());
        __flightInfo = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailedJourneyInformation", C41062e.m123518e("FlightsDetailedJourneyInformation")).m146496c(C68429m1.f274089a.m214337a()).m146494a());
        __flightsDetailedJourneyInformation = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("badge", up0.INSTANCE.m159273a()).m146486e(listM123530q).m146484c(), new C46499t.a("departureDate", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("departureTime", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("departureTimeAccessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("flightInfo", C46503v.m146498b(sm0.INSTANCE.m158074a())).m146486e(listM123530q2).m146484c(), new C46499t.a("originAndDestination", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("originAndDestinationAccessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("stopOverDetails", companion.m149368a()).m146484c(), new C46499t.a("flightsDetailedJourneyInformation", y21.INSTANCE.m162622a()).m146486e(listM123530q3).m146484c());
        f274480f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214414a() {
        return __root;
    }
}
