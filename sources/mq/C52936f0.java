package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a01;
import md0.a10;
import md0.d01;
import md0.ef1;
import md0.f01;
import md0.j01;
import md0.l01;
import md0.zz0;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: FlightsAncillarySummaryCardFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmq/f0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__ancillaryCard", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__accessibilityMessages", "d", "__analyticsList", "e", "__scrollAnalyticsList", PhoneLaunchActivity.TAG, "__analytics", "g", "__errorMessages", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.f0 */
/* loaded from: classes14.dex */
public final class C52936f0 {

    /* renamed from: a */
    @NotNull
    public static final C52936f0 f212133a = new C52936f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ancillaryCard;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibilityMessages;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __scrollAnalyticsList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessages;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f212141i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillaryCard", C41062e.m123518e("FlightsAncillaryCard")).m146496c(C52924c0.f212057a.m166409a()).m146494a());
        __ancillaryCard = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(j01.INSTANCE.m151892a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __accessibilityMessages = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __analyticsList = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __scrollAnalyticsList = listM123530q4;
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147017a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("scrollAnalyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147017a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __analytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillaryMessage", C41062e.m123518e("FlightsAncillaryMessage")).m146496c(C52928d0.f212081a.m166413a()).m146494a());
        __errorMessages = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("ancillaryCard", C46503v.m146498b(a01.INSTANCE.m147005a())).m146486e(listM123530q).m146484c(), new C46499t.a("accessibilityMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(zz0.INSTANCE.m163682a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", C46503v.m146498b(l01.INSTANCE.m153011a())).m146486e(listM123530q5).m146484c(), new C46499t.a("errorMessages", C46503v.m146497a(C46503v.m146498b(f01.INSTANCE.m149703a()))).m146486e(listM123530q6).m146484c(), new C46499t.a("onDisplayAction", C46503v.m146498b(d01.INSTANCE.m148615a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f212141i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166421a() {
        return __root;
    }
}
