package p239fe;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ee.C24604a;
import ee.C24608e;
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
import md0.C51328wl;
import md0.C51535xl;
import md0.e60;
import md0.ef1;
import md0.hr4;
import md0.sd2;
import md0.x50;
import org.jetbrains.annotations.NotNull;
import ye.C85316x;

/* compiled from: ApplyCouponMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lfe/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__couponDetail", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__couponErrorBanner", "d", "__signals", "e", "__serverSignals", PhoneLaunchActivity.TAG, "__applyCoupon", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe.a */
/* loaded from: classes12.dex */
public final class C27035a {

    /* renamed from: a */
    @NotNull
    public static final C27035a f99123a = new C27035a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __couponDetail;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __couponErrorBanner;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signals;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSignals;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __applyCoupon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f99130h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppliedCouponDetail", C41062e.m123518e("AppliedCouponDetail")).m146496c(C24604a.f87695a.m72699a()).m146494a());
        __couponDetail = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __couponErrorBanner = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CouponSignal", C41062e.m123518e("CouponSignal")).m146496c(C24608e.f87724a.m72703a()).m146494a());
        __signals = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISignalSharedType", C41062e.m123518e("UISignalSharedType")).m146496c(C85316x.f352088a.m268102a()).m146494a());
        __serverSignals = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("confirmationMessage", companion.m149368a()).m146484c(), new C46499t.a("couponDetail", C51535xl.INSTANCE.m162359a()).m146486e(listM123530q).m146484c(), new C46499t.a("couponErrorBanner", x50.INSTANCE.m162122a()).m146486e(listM123518e).m146484c(), new C46499t.a("signals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e60.INSTANCE.m149251a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("serverSignals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hr4.INSTANCE.m151214a())))).m146486e(listM123530q3).m146484c());
        __applyCoupon = listM123530q4;
        C46499t.a aVar = new C46499t.a("applyCoupon", C46503v.m146498b(C51328wl.INSTANCE.m161787a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157859o()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157866p()).m146463b(new C46464b0("coupons")).m146462a(), new C46491p.a(companion2.m157873q()).m146463b(new C46464b0("sessionId")).m146462a(), new C46491p.a(companion2.m157880r()).m146463b(new C46464b0("sessionToken")).m146462a())).m146486e(listM123530q4).m146484c());
        f99130h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m80229a() {
        return __root;
    }
}
