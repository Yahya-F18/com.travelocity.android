package p10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import m10.C45900m;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.p73;
import md0.q73;
import md0.s73;
import md0.t73;
import md0.v33;
import md0.wo0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingFocusedSearchEntryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lp10/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__focusedSearchEntry", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__products", "d", "__productSelector", "e", "__searchForm", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p10.a */
/* loaded from: classes15.dex */
public final class C59314a {

    /* renamed from: a */
    @NotNull
    public static final C59314a f235651a = new C59314a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __focusedSearchEntry;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __products;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productSelector;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchForm;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f235657g;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormButton", C41062e.m123518e("EGDSSearchFormButton")).m146496c(C45900m.f184330a.m144606a()).m146494a());
        __focusedSearchEntry = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(s73.INSTANCE.m157171a())).m146484c(), new C46499t.a("focusedSearchEntry", wo0.INSTANCE.m161833a()).m146486e(listM123530q).m146484c());
        __products = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("products", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(p73.INSTANCE.m155452a())))).m146486e(listM123530q2).m146484c());
        __productSelector = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("productSelector", C46503v.m146498b(q73.INSTANCE.m156055a())).m146486e(listM123518e).m146484c());
        __searchForm = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("searchForm", C46503v.m146498b(t73.INSTANCE.m158445a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160783l9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e2).m146484c());
        f235657g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185496a() {
        return __root;
    }
}
