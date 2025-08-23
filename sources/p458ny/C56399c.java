package p458ny;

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
import md0.o22;
import md0.v33;
import my.C53342b;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTrackingHeaderQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lny/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__priceTrackingHeaderQuery", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ny.c */
/* loaded from: classes15.dex */
public final class C56399c {

    /* renamed from: a */
    @NotNull
    public static final C56399c f223521a = new C56399c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceTrackingHeaderQuery;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f223524d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("LodgingPriceInsightTrackingView", C41062e.m123518e("LodgingPriceInsightTrackingView")).m146496c(C53342b.f213835a.m167190a()).m146494a());
        __priceTrackingHeaderQuery = listM123530q;
        C46499t.a aVar = new C46499t.a("priceTrackingHeaderQuery", C46503v.m146498b(o22.INSTANCE.m154803a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160851q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160865r7()).m146463b(new C46464b0("freshInstall")).m146462a(), new C46491p.a(companion.m160879s7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion.m160893t7()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123530q).m146484c());
        f223524d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m175695a() {
        return __root;
    }
}
