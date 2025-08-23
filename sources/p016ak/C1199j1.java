package p016ak;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import java.util.List;
import je.C36552m;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef1;
import md0.h43;
import md0.lo0;
import md0.ve3;
import org.jetbrains.annotations.NotNull;
import p288he.C31903j;
import p288he.C31915m;
import p405le.C43643d;

/* compiled from: ShoppingSortAndFilterToggleFilterSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lak/j1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__filterPill", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__selectAnalytics", "e", "__deselectAnalytics", PhoneLaunchActivity.TAG, "__onShoppingSelectableFilterOption", "g", "__selected", "h", "__onShoppingRangeFilterOption", "i", "__option", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.j1 */
/* loaded from: classes13.dex */
public final class C1199j1 {

    /* renamed from: a */
    @NotNull
    public static final C1199j1 f6106a = new C1199j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __filterPill;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __deselectAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingSelectableFilterOption;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selected;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingRangeFilterOption;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __option;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicPill", C41062e.m123518e("EGDSBasicPill")).m146496c(C31903j.f119916a.m94590a()).m146494a(), new C46501u.a("EGDSBasicRemovablePill", C41062e.m123518e("EGDSBasicRemovablePill")).m146496c(C31915m.f119953a.m94602a()).m146494a());
        __filterPill = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        C46501u c46501uM146494a = aVar.m146496c(c43643d.m137079a()).m146494a();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C1229t1 c1229t1 = C1229t1.f6259a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, c46501uM146494a, aVar2.m146496c(c1229t1.m3774a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c1229t1.m3774a()).m146494a());
        __selectAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c1229t1.m3774a()).m146494a());
        __deselectAnalytics = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q2).m146484c(), new C46499t.a("selectAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("deselectAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q4).m146484c());
        __onShoppingSelectableFilterOption = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RangeValue", C41062e.m123518e("RangeValue")).m146496c(C36552m.f140195a.m109187a()).m146494a());
        __selected = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("selected", C46503v.m146498b(h43.INSTANCE.m150898a())).m146486e(listM123530q6).m146484c());
        __onShoppingRangeFilterOption = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSelectableFilterOption", C41062e.m123518e("ShoppingSelectableFilterOption")).m146496c(listM123530q5).m146494a(), new C46501u.a("ShoppingRangeFilterOption", C41062e.m123518e("ShoppingRangeFilterOption")).m146496c(listM123530q7).m146494a());
        __option = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a(ProductSearchResultsIdentifiers.TEST_TAG_FILTER_PILL, lo0.INSTANCE.m153374a()).m146486e(listM123530q).m146484c(), new C46499t.a("option", C46503v.m146498b(ve3.INSTANCE.m161140a())).m146486e(listM123530q8).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3744a() {
        return __root;
    }
}
