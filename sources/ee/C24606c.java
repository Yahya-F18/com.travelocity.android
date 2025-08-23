package ee;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51535xl;
import md0.c60;
import md0.e60;
import md0.ef1;
import md0.hr4;
import md0.ow0;
import md0.wp0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31945t1;
import ye.C85316x;

/* compiled from: CouponRedemptionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lee/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__appliedCoupon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__callToAction", "d", "__dialog", "e", "__signals", PhoneLaunchActivity.TAG, "__fallBack", "g", "__serverSignals", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee.c */
/* loaded from: classes12.dex */
public final class C24606c {

    /* renamed from: a */
    @NotNull
    public static final C24606c f87702a = new C24606c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __appliedCoupon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __callToAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signals;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fallBack;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSignals;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f87710i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AppliedCouponDetail", C41062e.m123518e("AppliedCouponDetail")).m146496c(C24604a.f87695a.m72699a()).m146494a());
        __appliedCoupon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C31945t1.f120060a.m94632a()).m146494a());
        __callToAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CouponRedemptionView", C41062e.m123518e("CouponRedemptionView")).m146496c(C24607d.f87711a.m72702a()).m146494a());
        __dialog = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CouponSignal", C41062e.m123518e("CouponSignal")).m146496c(C24608e.f87724a.m72703a()).m146494a());
        __signals = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FallBack", C41062e.m123518e("FallBack")).m146496c(C24609f.f87728a.m72704a()).m146494a());
        __fallBack = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISignalSharedType", C41062e.m123518e("UISignalSharedType")).m146496c(C85316x.f352088a.m268102a()).m146494a());
        __serverSignals = listM123530q6;
        C46499t c46499tM146484c = new C46499t.a("appliedCoupon", C51535xl.INSTANCE.m162359a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("callToAction", wp0.INSTANCE.m161845a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("dialog", c60.INSTANCE.m148152a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("signals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e60.INSTANCE.m149251a())))).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("fallBack", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ow0.INSTANCE.m155259a())))).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("serverSignals", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hr4.INSTANCE.m151214a())))).m146486e(listM123530q6).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, new C46499t.a("isModuleApplicable", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("toastMessage", companion.m149368a()).m146484c(), new C46499t.a("success", C46503v.m146498b(companion2.m162790a())).m146484c());
        f87710i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m72701a() {
        return __root;
    }
}
