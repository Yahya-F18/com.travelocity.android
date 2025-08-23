package b20;

import a20.C0134e;
import a20.C0136g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.ef1;
import md0.p73;
import md0.q73;
import md0.t73;
import md0.uo0;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSearchFormQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lb20/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__products", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__productSelector", "d", "__lodging", "e", "__searchForm", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b20.a */
/* loaded from: classes15.dex */
public final class C5871a {

    /* renamed from: a */
    @NotNull
    public static final C5871a f30987a = new C5871a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __products;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productSelector;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodging;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchForm;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f30993g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SearchFormProduct", C41062e.m123518e("SearchFormProduct")).m146496c(C0136g.f613a.m369a()).m146494a());
        __products = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("products", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(p73.INSTANCE.m155452a())))).m146486e(listM123530q).m146484c());
        __productSelector = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingSearchForm", C41062e.m123518e("LodgingSearchForm")).m146496c(C0134e.f596a.m367a()).m146494a());
        __lodging = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("productSelector", C46503v.m146498b(q73.INSTANCE.m156055a())).m146485d(C41062e.m123518e(new CompiledCondition("includeProductSelector", false))).m146486e(listM123518e).m146484c();
        C46499t.a aVar = new C46499t.a("lodging", C46503v.m146498b(uo0.INSTANCE.m159261a()));
        t73.Companion companion2 = t73.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m158451g()).m146463b(new C46464b0("features")).m146462a(), new C46491p.a(companion2.m158452h()).m146463b(new C46464b0("propertySearchCriteriaInput")).m146462a())).m146486e(listM123530q2).m146484c());
        __searchForm = listM123530q3;
        C46499t.a aVar2 = new C46499t.a("searchForm", C46503v.m146498b(companion2.m158445a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160783l9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160797m9()).m146463b(new C46464b0("pageLocation")).m146462a())).m146486e(listM123530q3).m146484c());
        f30993g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m26521a() {
        return __root;
    }
}
