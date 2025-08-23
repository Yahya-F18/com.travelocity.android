package sn;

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
import md0.ef1;
import md0.t73;
import md0.uo0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p581rn.C65729a;

/* compiled from: WishlistWizardTypeaheadQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lsn/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__activity", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__searchForm", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sn.a */
/* loaded from: classes14.dex */
public final class C69404a {

    /* renamed from: a */
    @NotNull
    public static final C69404a f278142a = new C69404a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activity;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchForm;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f278146e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivitySearchForm", C41062e.m123518e("ActivitySearchForm")).m146496c(C65729a.f263844a.m206033a()).m146494a());
        __activity = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar = new C46499t.a("activity", C46503v.m146498b(uo0.INSTANCE.m159261a()));
        t73.Companion companion2 = t73.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m158446b()).m146463b(new C46464b0("activitySearchCriteria")).m146462a())).m146486e(listM123530q).m146484c());
        __searchForm = listM123530q2;
        __root = C41062e.m123518e(new C46499t.a("searchForm", C46503v.m146498b(companion2.m158445a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160783l9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q2).m146484c());
        f278146e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m216773a() {
        return __root;
    }
}
