package se;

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
import md0.cn0;
import md0.ef1;
import md0.th1;
import md0.v00;
import org.jetbrains.annotations.NotNull;
import p288he.C31944t0;
import p405le.C43639b;
import p405le.C43680x;

/* compiled from: LoyaltyViewRewardsLinkSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lse/t8;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__containerLink", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__rewardsIcon", "d", "__containerLinkAnalytics", "e", "__triggerIcon", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.t8 */
/* loaded from: classes13.dex */
public final class C68526t8 {

    /* renamed from: a */
    @NotNull
    public static final C68526t8 f274564a = new C68526t8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __containerLink;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rewardsIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __containerLinkAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __triggerIcon;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f274570g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInlineLink", C41062e.m123518e("EGDSInlineLink")).m146496c(C31944t0.f120057a.m94631a()).m146494a());
        __containerLink = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __rewardsIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClickstreamAnalyticsData", C41062e.m123518e("ClickstreamAnalyticsData")).m146496c(C43639b.f174753a.m137075a()).m146494a());
        __containerLinkAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __triggerIcon = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("containerLink", cn0.INSTANCE.m148408a()).m146486e(listM123530q).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("rewardsIcon", companion2.m158586a()).m146486e(listM123530q2).m146484c(), new C46499t.a("containerLinkAnalytics", v00.INSTANCE.m159464a()).m146486e(listM123530q3).m146484c(), new C46499t.a("rewardsText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("triggerIcon", C46503v.m146498b(companion2.m158586a())).m146486e(listM123530q4).m146484c());
        f274570g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214434a() {
        return __root;
    }
}
