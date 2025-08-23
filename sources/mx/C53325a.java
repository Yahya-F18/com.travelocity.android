package mx;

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
import md0.qu2;
import md0.v33;
import md0.ys2;
import org.jetbrains.annotations.NotNull;
import sx.C70175l0;

/* compiled from: AndroidPriceInsightsTrackingViewQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lmx/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__priceInsightsTrackingView", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__priceInsights", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mx.a */
/* loaded from: classes15.dex */
public final class C53325a {

    /* renamed from: a */
    @NotNull
    public static final C53325a f213747a = new C53325a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInsightsTrackingView;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInsights;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f213751e;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("PriceInsightsTrackingView", C41062e.m123518e("PriceInsightsTrackingView")).m146496c(C70175l0.f280906a.m218884a()).m146494a());
        __priceInsightsTrackingView = listM123530q;
        C46499t.a aVar = new C46499t.a("priceInsightsTrackingView", qu2.INSTANCE.m156399a());
        ys2.Companion companion = ys2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m163023g()).m146463b(new C46464b0("deepLinkQueryParams")).m146462a(), new C46491p.a(companion.m163024h()).m146463b(new C46464b0("searchContext")).m146462a())).m146486e(listM123530q).m146484c());
        __priceInsights = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("priceInsights", companion.m163017a()).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160837p7()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f213751e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m167155a() {
        return __root;
    }
}
