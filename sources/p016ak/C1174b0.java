package p016ak;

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
import md0.a10;
import md0.dl3;
import md0.ef1;
import md0.pe3;
import md0.rq4;
import md0.yd3;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: QuickAccessFiltersOnShoppingSortAndFiltersSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lak/b0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__quickAccessFilters", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__revealAction", "e", "__onShoppingSortAndFilterDialogContainer", PhoneLaunchActivity.TAG, "__containers", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.b0 */
/* loaded from: classes13.dex */
public final class C1174b0 {

    /* renamed from: a */
    @NotNull
    public static final C1174b0 f5984a = new C1174b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __quickAccessFilters;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __revealAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingSortAndFilterDialogContainer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __containers;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterQuickFilter", C41062e.m123518e("ShoppingSortAndFilterQuickFilter")).m146496c(C1193h1.f6084a.m3738a()).m146494a(), new C46501u.a("ShoppingSortAndFilterToggleFilter", C41062e.m123518e("ShoppingSortAndFilterToggleFilter")).m146496c(C1199j1.f6106a.m3744a()).m146494a(), new C46501u.a("ShoppingSortAndFilterButtonTrigger", C41062e.m123518e("ShoppingSortAndFilterButtonTrigger")).m146496c(C1175b1.f5991a.m3720a()).m146494a());
        __quickAccessFilters = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C1229t1.f6259a.m3774a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIFloatingActionButton", C41063f.m123530q("UIFlightFloatingActionButton", "UIPrimaryFloatingActionButton", "UISecondaryFloatingActionButton")).m146496c(C1223r1.f6226a.m3768a()).m146494a(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c());
        __revealAction = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("revealAction", rq4.INSTANCE.m156920a()).m146486e(listM123530q3).m146484c(), new C46499t.a("view", C46503v.m146498b(dl3.INSTANCE.m148906a())).m146484c());
        __onShoppingSortAndFilterDialogContainer = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilterDialogContainer", C41062e.m123518e("ShoppingSortAndFilterDialogContainer")).m146496c(listM123530q4).m146494a());
        __containers = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("quickAccessFilters", C46503v.m146497a(C46503v.m146498b(yd3.INSTANCE.m162782a()))).m146486e(listM123530q).m146484c(), new C46499t.a("containers", C46503v.m146497a(C46503v.m146498b(pe3.INSTANCE.m155615a()))).m146486e(listM123530q5).m146484c(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146496c(C1187f1.f6068a.m3732a()).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3719a() {
        return __root;
    }
}
