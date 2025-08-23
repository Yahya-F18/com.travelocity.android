package p743xk;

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
import md0.C47083c1;
import md0.C47937g5;
import md0.a10;
import md0.bf1;
import md0.ef1;
import md0.oc2;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: ActivityOpenXsellOffersModalActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lxk/k0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dateRange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__offerDetailsView", "d", "__clientSideAnalytics", "e", "__travelers", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk.k0 */
/* loaded from: classes13.dex */
public final class C83096k0 {

    /* renamed from: a */
    @NotNull
    public static final C83096k0 f342987a = new C83096k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerDetailsView;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f342993g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityDateRange", C41062e.m123518e("ActivityDateRange")).m146496c(C83095k.f342982a.m262304a()).m146494a());
        __dateRange = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSFullScreenDialog", C41062e.m123518e("EGDSFullScreenDialog")).m146496c(C83101n.f343013a.m262310a()).m146494a());
        __offerDetailsView = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q3;
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("age", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("count", C46503v.m146498b(companion2.m147782a())).m146484c());
        __travelers = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("activityId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("dateRange", C46503v.m146498b(C47083c1.INSTANCE.m148082a())).m146486e(listM123530q).m146484c(), new C46499t.a("offerDetailsView", oc2.INSTANCE.m154974a()).m146486e(listM123530q2).m146484c(), new C46499t.a("clientSideAnalytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("travelers", C46503v.m146497a(C46503v.m146498b(C47937g5.INSTANCE.m150338a()))).m146486e(listM123530q4).m146484c());
        f342993g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m262305a() {
        return __root;
    }
}
