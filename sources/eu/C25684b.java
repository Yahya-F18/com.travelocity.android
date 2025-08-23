package eu;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
import md0.do1;
import md0.ef1;
import md0.go1;
import md0.lo1;
import md0.qp0;
import md0.tn1;
import org.jetbrains.annotations.NotNull;
import p288he.C31929p1;
import p680vs.C78286k;
import p680vs.C78287l;

/* compiled from: CollectionMediaOfferTileSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Leu/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__media", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", "__details", "e", "__price", PhoneLaunchActivity.TAG, "__cardLink", "g", "__action", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eu.b */
/* loaded from: classes14.dex */
public final class C25684b {

    /* renamed from: a */
    @NotNull
    public static final C25684b f92817a = new C25684b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __details;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardLink;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesMedia", C41062e.m123518e("IncentivesMedia")).m146496c(C78286k.f320669a.m245943a()).m146494a());
        __media = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subTitle", companion.m149368a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c());
        __content = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableList", C41062e.m123518e("EGDSSpannableList")).m146496c(C31929p1.f120000a.m94616a()).m146494a());
        __details = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesMediaTilePrice", C41062e.m123518e("IncentivesMediaTilePrice")).m146496c(C78287l.f320673a.m245944a()).m146494a());
        __price = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("IncentivesActionLink", C41062e.m123518e("IncentivesActionLink"));
        C25691i c25691i = C25691i.f92858a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c25691i.m76312a()).m146494a());
        __cardLink = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesActionLink", C41062e.m123518e("IncentivesActionLink")).m146496c(c25691i.m76312a()).m146494a());
        __action = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("media", C46503v.m146498b(do1.INSTANCE.m148986a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("content", C46503v.m146498b(lo1.INSTANCE.m153376a())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("details", qp0.INSTANCE.m156323a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(go1.INSTANCE.m150633a())).m146486e(listM123530q4).m146484c();
        tn1.Companion companion2 = tn1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("cardLink", C46503v.m146498b(companion2.m158677a())).m146486e(listM123530q5).m146484c(), new C46499t.a("action", companion2.m158677a()).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m76305a() {
        return __root;
    }
}
