package p625ty;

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
import md0.a10;
import md0.ef1;
import md0.hy1;
import md0.k00;
import md0.mg2;
import md0.tc2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1239y;
import p405le.C43643d;
import p405le.C43672r0;
import py.C61605m;
import py.C61633v0;

/* compiled from: LodgingPrepareCheckoutActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lty/r0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__offerTokens", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__checkoutOptions", "d", "__totalPrice", "e", "__analyticsList", PhoneLaunchActivity.TAG, "__moreDetailsAnalyticsList", "g", "__analytics", "h", "__adaptExSuccessEvents", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.r0 */
/* loaded from: classes15.dex */
public final class C74488r0 {

    /* renamed from: a */
    @NotNull
    public static final C74488r0 f301119a = new C74488r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerTokens;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutOptions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalPrice;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreDetailsAnalyticsList;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExSuccessEvents;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OfferToken", C41062e.m123518e("OfferToken")).m146496c(C61633v0.f245140a.m192346a()).m146494a());
        __offerTokens = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __checkoutOptions = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Money", C41062e.m123518e("Money")).m146496c(C1239y.f6337a.m3784a()).m146494a());
        __totalPrice = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43672r0 c43672r0 = C43672r0.f174872a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43672r0.m137108a()).m146494a());
        __analyticsList = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __moreDetailsAnalyticsList = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingAdaptExAnalyticsEvent", C41062e.m123518e("LodgingAdaptExAnalyticsEvent")).m146496c(C61605m.f245006a.m192318a()).m146494a());
        __adaptExSuccessEvents = listM123530q7;
        C46499t c46499tM146484c2 = new C46499t.a("offerTokens", C46503v.m146497a(C46503v.m146498b(mg2.INSTANCE.m153844a()))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("checkoutOptions", C46503v.m146497a(C46503v.m146498b(k00.INSTANCE.m152458a()))).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("totalPrice", tc2.INSTANCE.m158518a()).m146486e(listM123530q3).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("analyticsList", C46503v.m146497a(C46503v.m146498b(companion2.m147017a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("moreDetailsAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion2.m147017a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("analytics", companion2.m147017a()).m146486e(listM123530q6).m146484c(), new C46499t.a("adaptExSuccessEvents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hy1.INSTANCE.m151326a())))).m146486e(listM123530q7).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234539a() {
        return __root;
    }
}
