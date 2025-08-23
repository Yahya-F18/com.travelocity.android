package p016ak;

import com.appsflyer.AdRevenueScheme;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.ak2;
import md0.dq1;
import md0.ef1;
import md0.vp1;
import md0.wp1;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPrimingCarListingCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lak/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__placementContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__placement", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.p */
/* loaded from: classes13.dex */
public final class C1215p {

    /* renamed from: a */
    @NotNull
    public static final C1215p f6196a = new C1215p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __placementContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __placement;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("lob", C46503v.m146498b(xx1.INSTANCE.m162540a())).m146484c(), new C46499t.a("packageType", ak2.INSTANCE.m147295b()).m146484c(), new C46499t.a("path", C46503v.m146498b(zl2.INSTANCE.m163463a())).m146484c(), new C46499t.a(AdRevenueScheme.PLACEMENT, dq1.INSTANCE.m149011a()).m146484c());
        __placementContext = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("placementContext", C46503v.m146498b(wp1.INSTANCE.m161847a())).m146486e(listM123530q).m146484c());
        __placement = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AdRevenueScheme.PLACEMENT, C46503v.m146498b(vp1.INSTANCE.m161316a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3760a() {
        return __root;
    }
}
