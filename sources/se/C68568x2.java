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
import md0.C49939pt;
import md0.a10;
import md0.ef1;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: BookingServicingSummaryPresentationFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/x2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__displayAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.x2 */
/* loaded from: classes13.dex */
public final class C68568x2 {

    /* renamed from: a */
    @NotNull
    public static final C68568x2 f274786a = new C68568x2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f274790e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __displayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingSummary", C41063f.m123530q("BookingServicingCard", "BookingServicingExternalComponent", "BookingServicingFlightRefundSummaryCard", "BookingServicingFlightsTripDetailedCard", "BookingServicingFlightsTripSummaryCard", "BookingServicingInformationSection", "BookingServicingItemsBreakdownCard", "BookingServicingMessages", "BookingServicingMessagingElement", "BookingServicingPlaybackSection", "BookingServicingPolicySection", "BookingServicingPriceSummarySection")).m146496c(C68556w2.f274730a.m214464a()).m146494a());
        __content = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("displayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q).m146484c(), new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C49939pt.INSTANCE.m155800a())))).m146486e(listM123530q2).m146484c());
        f274790e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214476a() {
        return __root;
    }
}
