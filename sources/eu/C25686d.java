package eu;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.jo1;
import md0.sp0;
import md0.tn1;
import md0.up0;
import md0.z13;
import org.jetbrains.annotations.NotNull;
import p288he.C31933q1;
import p288he.C31937r1;
import p625ty.C74425g3;

/* compiled from: CollectionOfferTileSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Leu/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cardLink", "d", "__options", "e", "__offerPrice", PhoneLaunchActivity.TAG, "__price", "g", "__dates", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eu.d */
/* loaded from: classes14.dex */
public final class C25686d {

    /* renamed from: a */
    @NotNull
    public static final C25686d f92833a = new C25686d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardLink;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerPrice;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dates;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __badge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesActionLink", C41062e.m123518e("IncentivesActionLink")).m146496c(C25691i.f92858a.m76312a()).m146494a());
        __cardLink = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IncentivesOfferTileOption", C41062e.m123518e("IncentivesOfferTileOption")).m146496c(C25685c.f92825a.m76306a()).m146494a());
        __options = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPrice", C41062e.m123518e("PropertyPrice")).m146496c(C74425g3.f300703a.m234476a()).m146494a());
        __offerPrice = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText"));
        C31933q1 c31933q1 = C31933q1.f120015a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31933q1.m94620a()).m146494a());
        __price = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(c31933q1.m94620a()).m146494a());
        __dates = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("badge", up0.INSTANCE.m159273a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("cardLink", C46503v.m146498b(tn1.INSTANCE.m158677a())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jo1.INSTANCE.m152256a())))).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("offerPrice", z13.INSTANCE.m163167a()).m146486e(listM123530q4).m146484c();
        sp0.Companion companion2 = sp0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion2.m158128a())).m146486e(listM123530q5).m146484c(), new C46499t.a("dates", companion2.m158128a()).m146486e(listM123530q6).m146484c(), new C46499t.a("timeFoundAgo", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m76307a() {
        return __root;
    }
}
