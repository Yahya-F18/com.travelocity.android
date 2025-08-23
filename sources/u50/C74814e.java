package u50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l50.C42997b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a54;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDateSelectorClickstreamAnalyticsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lu50/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__closeAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__nextPageAnalytics", "d", "__previousPageAnalytics", "e", "__submitAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u50.e */
/* loaded from: classes16.dex */
public final class C74814e {

    /* renamed from: a */
    @NotNull
    public static final C74814e f302465a = new C74814e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextPageAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __previousPageAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __submitAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f302471g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics"));
        C42997b c42997b = C42997b.f171405a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c42997b.m135618a()).m146494a());
        __closeAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(c42997b.m135618a()).m146494a());
        __nextPageAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(c42997b.m135618a()).m146494a());
        __previousPageAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(c42997b.m135618a()).m146494a());
        __submitAnalytics = listM123530q4;
        a54.Companion companion2 = a54.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("closeAnalytics", C46503v.m146498b(companion2.m147094a())).m146486e(listM123530q).m146484c(), new C46499t.a("nextPageAnalytics", C46503v.m146498b(companion2.m147094a())).m146486e(listM123530q2).m146484c(), new C46499t.a("previousPageAnalytics", C46503v.m146498b(companion2.m147094a())).m146486e(listM123530q3).m146484c(), new C46499t.a("submitAnalytics", C46503v.m146498b(companion2.m147094a())).m146486e(listM123530q4).m146484c());
        f302471g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m235089a() {
        return __root;
    }
}
