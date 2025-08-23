package y30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dk.C22216a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ca3;
import md0.ef1;
import md0.ic3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TogglesOverlayJoinListContainerSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ly30/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onShoppingNavigateToOverlay", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onShoppingInvokeFunction", "d", "__actions", "e", "__overlays", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y30.g */
/* loaded from: classes16.dex */
public final class C84751g {

    /* renamed from: a */
    @NotNull
    public static final C84751g f349071a = new C84751g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingNavigateToOverlay;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingInvokeFunction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overlays;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingNavigateToOverlay", C41062e.m123518e("ShoppingNavigateToOverlay")).m146496c(C22216a.f76773a.m65053a()).m146494a());
        __onShoppingNavigateToOverlay = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingInvokeFunction", C41062e.m123518e("ShoppingInvokeFunction")).m146496c(C84746b.f349039a.m266772a()).m146494a());
        __onShoppingInvokeFunction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingNavigateToOverlay", C41062e.m123518e("ShoppingNavigateToOverlay")).m146496c(listM123530q).m146494a(), new C46501u.a("ShoppingInvokeFunction", C41062e.m123518e("ShoppingInvokeFunction")).m146496c(listM123530q2).m146494a());
        __actions = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingOverlayContainer", C41062e.m123518e("ShoppingOverlayContainer")).m146496c(C84749e.f349058a.m266775a()).m146494a());
        __overlays = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(ca3.INSTANCE.m148228a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("overlays", C46503v.m146497a(C46503v.m146498b(ic3.INSTANCE.m151550a()))).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m266777a() {
        return __root;
    }
}
