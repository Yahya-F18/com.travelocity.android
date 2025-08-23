package p384ko;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eu.C25690h;
import eu.C25691i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.do1;
import md0.ef1;
import md0.go1;
import md0.ky2;
import md0.lo1;
import md0.tn1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryIncentivesMediaTileFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lko/i0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__media", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", "__cardLink", "e", "__price", PhoneLaunchActivity.TAG, "__productRatingSummary", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko.i0 */
/* loaded from: classes14.dex */
public final class C40979i0 {

    /* renamed from: a */
    @NotNull
    public static final C40979i0 f159601a = new C40979i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardLink;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productRatingSummary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesMedia", C41062e.m123518e("IncentivesMedia")).m146496c(C40976h0.f159587a.m122831a()).m146494a());
        __media = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesTileContent", C41062e.m123518e("IncentivesTileContent")).m146496c(C25690h.f92856a.m76311a()).m146494a());
        __content = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesActionLink", C41062e.m123518e("IncentivesActionLink")).m146496c(C25691i.f92858a.m76312a()).m146494a());
        __cardLink = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesMediaTilePrice", C41062e.m123518e("IncentivesMediaTilePrice")).m146496c(C40982j0.f159617a.m122837a()).m146494a());
        __price = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductRatingSummary", C41062e.m123518e("ProductRatingSummary")).m146496c(C41002t0.f159705a.m122857a()).m146494a());
        __productRatingSummary = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("media", C46503v.m146498b(do1.INSTANCE.m148986a())).m146486e(listM123530q).m146484c(), new C46499t.a("content", C46503v.m146498b(lo1.INSTANCE.m153376a())).m146486e(listM123530q2).m146484c(), new C46499t.a("cardLink", C46503v.m146498b(tn1.INSTANCE.m158677a())).m146486e(listM123530q3).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(go1.INSTANCE.m150633a())).m146486e(listM123530q4).m146484c(), new C46499t.a("productRatingSummary", ky2.INSTANCE.m152983a()).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122834a() {
        return __root;
    }
}
