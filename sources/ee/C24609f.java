package ee;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.e60;
import md0.ef1;
import md0.hr4;
import md0.pc2;
import md0.pw0;
import md0.qw0;
import org.jetbrains.annotations.NotNull;
import ye.C85316x;

/* compiled from: FallBackSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lee/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__signals", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__serverSignals", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee.f */
/* loaded from: classes12.dex */
public final class C24609f {

    /* renamed from: a */
    @NotNull
    public static final C24609f f87728a = new C24609f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signals;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSignals;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f87732e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CouponSignal", C41062e.m123518e("CouponSignal")).m146496c(C24608e.f87724a.m72703a()).m146494a());
        __signals = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISignalSharedType", C41062e.m123518e("UISignalSharedType")).m146496c(C85316x.f352088a.m268102a()).m146494a());
        __serverSignals = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(pw0.INSTANCE.m155849a())).m146484c(), new C46499t.a("operation", C46503v.m146498b(qw0.INSTANCE.m156441a())).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("moduleName", C46503v.m146498b(pc2.INSTANCE.m155528a())).m146484c(), new C46499t.a("signals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e60.INSTANCE.m149251a())))).m146486e(listM123530q).m146484c(), new C46499t.a("serverSignals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hr4.INSTANCE.m151214a())))).m146486e(listM123530q2).m146484c());
        f87732e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m72704a() {
        return __root;
    }
}
