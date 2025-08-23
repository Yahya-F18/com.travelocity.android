package p493ou;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lu.C45335g;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.br1;
import md0.ef1;
import md0.jt1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechUpdateProductSelectionResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lou/a0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__banners", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ou.a0 */
/* loaded from: classes15.dex */
public final class C58363a0 {

    /* renamed from: a */
    @NotNull
    public static final C58363a0 f232217a = new C58363a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banners;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f232220d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechBanner", C41062e.m123518e("InsurtechBanner")).m146496c(C45335g.f182137a.m143112a()).m146494a());
        __banners = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("banners", C46503v.m146497a(C46503v.m146498b(br1.INSTANCE.m147952a()))).m146486e(listM123530q).m146484c(), new C46499t.a("insuranceContinuationToken", companion.m149368a()).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a("status", C46503v.m146498b(jt1.INSTANCE.m152333a())).m146484c());
        f232220d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182631a() {
        return __root;
    }
}
