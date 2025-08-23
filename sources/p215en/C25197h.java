package p215en;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.r50;
import md0.t50;
import org.jetbrains.annotations.NotNull;

/* compiled from: CostEstimatesFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Len/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightInsights", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__foodInsight", "d", "__stayInsights", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.h */
/* loaded from: classes14.dex */
public final class C25197h {

    /* renamed from: a */
    @NotNull
    public static final C25197h f90677a = new C25197h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightInsights;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __foodInsight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stayInsights;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CostInsightCollection", C41062e.m123518e("CostInsightCollection"));
        C25199i c25199i = C25199i.f90687a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c25199i.m74868a()).m146494a());
        __flightInsights = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CostInsightData", C41062e.m123518e("CostInsightData")).m146496c(C25201j.f90695a.m74870a()).m146494a());
        __foodInsight = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CostInsightCollection", C41062e.m123518e("CostInsightCollection")).m146496c(c25199i.m74868a()).m146494a());
        __stayInsights = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("month", companion.m149368a()).m146484c();
        r50.Companion companion2 = r50.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("flightInsights", C46503v.m146497a(C46503v.m146498b(companion2.m156596a()))).m146486e(listM123530q).m146484c(), new C46499t.a("foodInsight", t50.INSTANCE.m158403a()).m146486e(listM123530q2).m146484c(), new C46499t.a("stayInsights", C46503v.m146497a(C46503v.m146498b(companion2.m156596a()))).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74866a() {
        return __root;
    }
}
