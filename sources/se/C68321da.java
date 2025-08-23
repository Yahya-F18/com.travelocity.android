package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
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
import md0.fl2;
import md0.hk0;
import md0.jk2;
import md0.mj2;
import md0.nj2;
import md0.oj2;
import md0.qd2;
import md0.va2;
import md0.wr0;
import md0.xk2;
import org.jetbrains.annotations.NotNull;
import p288he.C31887f;
import p405le.C43646e0;
import p790yw.C86237s;

/* compiled from: PackageCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lse/da;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__bundleDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__badge", "d", "__gallery", "e", "__mediaSection", PhoneLaunchActivity.TAG, "__badge1", "g", "__priceSummary", "h", "__onPackageCardPriceSection", "i", "__priceSection", "j", "__uisPrimeMessages", "k", "__analytics", "l", "__action", "m", "__onPackageUICardAction", "n", "__cardAction", "o", "__impressionAnalytics", "p", "__headerSection", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.da */
/* loaded from: classes13.dex */
public final class C68321da {

    /* renamed from: a */
    @NotNull
    public static final C68321da f273501a = new C68321da();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bundleDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __gallery;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mediaSection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageCardPriceSection;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uisPrimeMessages;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageUICardAction;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardAction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headerSection;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f273518r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageCardLodgingSection", C41062e.m123518e("PackageCardLodgingSection")).m146496c(C68308ca.f273436a.m214216a()).m146494a(), new C46501u.a("PackageCardFlightSection", C41062e.m123518e("PackageCardFlightSection")).m146496c(C68599z9.f274949a.m214507a()).m146494a());
        __bundleDetails = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge"));
        C31887f c31887f = C31887f.f119866a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31887f.m94574a()).m146494a());
        __badge = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIGalleryCarousel", C41062e.m123518e("MishopUIGalleryCarousel")).m146496c(C68282aa.f273307a.m214190a()).m146494a());
        __gallery = listM123530q3;
        hk0.Companion companion2 = hk0.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("badge", companion2.m151098a()).m146486e(listM123530q2).m146484c(), new C46499t.a("gallery", C46503v.m146498b(va2.INSTANCE.m161084a())).m146486e(listM123530q3).m146484c());
        __mediaSection = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(c31887f.m94574a()).m146494a());
        __badge1 = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIPrice", C41062e.m123518e("PackageUIPrice")).m146496c(C86237s.f355972a.m270712a()).m146494a());
        __priceSummary = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("badge", companion2.m151098a()).m146486e(listM123530q5).m146484c(), new C46499t.a("priceSummary", C46503v.m146498b(fl2.INSTANCE.m150041a())).m146486e(listM123530q6).m146484c());
        __onPackageCardPriceSection = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageCardPriceSection", C41062e.m123518e("PackageCardPriceSection")).m146496c(listM123530q7).m146494a());
        __priceSection = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, C46503v.m146498b(companion.m149368a())).m146484c());
        __uisPrimeMessages = listM123530q9;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43646e0 c43646e0 = C43646e0.f174775a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43646e0.m137082a()).m146494a(), new C46499t.a("uisPrimeMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wr0.INSTANCE.m161879a())))).m146486e(listM123530q9).m146484c());
        __analytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SelectPackageMultiItemShoppingAction", C41062e.m123518e("SelectPackageMultiItemShoppingAction")).m146496c(C68586y8.f274885a.m214494a()).m146494a());
        __action = listM123530q11;
        C46499t c46499tM146484c3 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c();
        a10.Companion companion3 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("analytics", C46503v.m146498b(companion3.m147017a())).m146486e(listM123530q10).m146484c(), new C46499t.a("action", C46503v.m146498b(qd2.INSTANCE.m156152a())).m146486e(listM123530q11).m146484c());
        __onPackageUICardAction = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUICardAction", C41062e.m123518e("PackageUICardAction")).m146496c(listM123530q12).m146494a());
        __cardAction = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43646e0.m137082a()).m146494a());
        __impressionAnalytics = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIMerchandisingHeaderSection", C41062e.m123518e("PackageUIMerchandisingHeaderSection")).m146496c(C68360ga.f273727a.m214268a()).m146494a());
        __headerSection = listM123530q15;
        __root = C41063f.m123530q(new C46499t.a(ConditionArgument.JSON_PROPERTY_IDENTIFIER, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("bundleDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(oj2.INSTANCE.m155065a())))).m146486e(listM123530q).m146484c(), new C46499t.a("mediaSection", C46503v.m146498b(mj2.INSTANCE.m153880a())).m146486e(listM123530q4).m146484c(), new C46499t.a("priceSection", C46503v.m146498b(nj2.INSTANCE.m154443a())).m146486e(listM123530q8).m146484c(), new C46499t.a("cardAction", jk2.INSTANCE.m152207a()).m146486e(listM123530q13).m146484c(), new C46499t.a("impressionAnalytics", companion3.m147017a()).m146486e(listM123530q14).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("headerSection", xk2.INSTANCE.m162349a()).m146486e(listM123530q15).m146484c());
        f273518r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214229a() {
        return __root;
    }
}
