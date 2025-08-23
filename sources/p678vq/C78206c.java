package p678vq;

import bs.C6965q;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC50792ty;
import md0.a10;
import md0.b31;
import md0.bf1;
import md0.bx0;
import md0.ef1;
import md0.hb1;
import md0.sp0;
import md0.u31;
import md0.u51;
import md0.u81;
import md0.v11;
import md0.wd1;
import md0.y11;
import org.jetbrains.annotations.NotNull;
import p288he.C31906j2;
import p750xr.C83657l0;
import p750xr.C83681r0;

/* compiled from: FlightsOneClickFareUpgradeCardLoadedFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lvq/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", "__analyticsList", "e", "__selectedFareSection", PhoneLaunchActivity.TAG, "__journeyInfoSection", "g", "__title1", "h", "__content1", "i", "__detailsAndFares", "j", "__upgradedAction", "k", "__primaryText", "l", "__secondaryText", "m", "__analyticsList1", "n", "__upgradeFarePrice", "o", "__analyticsList2", "p", "__upgradeFareSection", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq.c */
/* loaded from: classes14.dex */
public final class C78206c {

    /* renamed from: a */
    @NotNull
    public static final C78206c f320329a = new C78206c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedFareSection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyInfoSection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndFares;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __upgradedAction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryText;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaryText;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __upgradeFarePrice;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList2;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __upgradeFareSection;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f320346r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FareSectionTitle", C41062e.m123518e("FareSectionTitle"));
        C78211h c78211h = C78211h.f320377a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c78211h.m245636a()).m146494a());
        __title = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("FlightsCategorizedList", C41062e.m123518e("FlightsCategorizedList"));
        C78210g c78210g = C78210g.f320368a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c78210g.m245635a()).m146494a());
        __content = listM123530q2;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C83657l0 c83657l0 = C83657l0.f345004a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c83657l0.m263595a()).m146494a());
        __analyticsList = listM123530q3;
        bx0.Companion companion2 = bx0.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("title", companion2.m148027a()).m146486e(listM123530q).m146484c();
        y11.Companion companion3 = y11.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("content", companion3.m162604a()).m146486e(listM123530q2).m146484c();
        a10.Companion companion4 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147017a())))).m146486e(listM123530q3).m146484c());
        __selectedFareSection = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyInfoSection", C41062e.m123518e("FlightsJourneyInfoSection")).m146496c(C78204a.f320319a.m245629a()).m146494a());
        __journeyInfoSection = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FareSectionTitle", C41062e.m123518e("FareSectionTitle")).m146496c(c78211h.m245636a()).m146494a());
        __title1 = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsCategorizedList", C41062e.m123518e("FlightsCategorizedList")).m146496c(c78210g.m245635a()).m146494a());
        __content1 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailsAndFaresPresentation", C41062e.m123518e("FlightsDetailsAndFaresPresentation")).m146496c(C83681r0.f345134a.m263619a()).m146494a());
        __detailsAndFares = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceActionButton", C41062e.m123518e("FlightsExperienceActionButton")).m146496c(C6965q.f36383a.m29783a()).m146494a());
        __upgradedAction = listM123530q9;
        C46499t c46499tM146484c6 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem"));
        C31906j2 c31906j2 = C31906j2.f119926a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c6, aVar4.m146496c(c31906j2.m94593a()).m146494a());
        __primaryText = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(c31906j2.m94593a()).m146494a());
        __secondaryText = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c83657l0.m263595a()).m146494a());
        __analyticsList1 = listM123530q12;
        C46499t c46499tM146484c7 = new C46499t.a("accessibilityInfo", C46503v.m146498b(companion.m149368a())).m146484c();
        sp0.Companion companion5 = sp0.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c7, new C46499t.a("primaryText", companion5.m158128a()).m146486e(listM123530q10).m146484c(), new C46499t.a("secondaryText", C46503v.m146497a(C46503v.m146498b(companion5.m158128a()))).m146486e(listM123530q11).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147017a())))).m146486e(listM123530q12).m146484c());
        __upgradeFarePrice = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c83657l0.m263595a()).m146494a());
        __analyticsList2 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("cardTheme", v11.INSTANCE.m159483a()).m146484c(), new C46499t.a("title", companion2.m148027a()).m146486e(listM123530q6).m146484c(), new C46499t.a("content", companion3.m162604a()).m146486e(listM123530q7).m146484c(), new C46499t.a("detailsAndFares", b31.INSTANCE.m147618a()).m146486e(listM123530q8).m146484c(), new C46499t.a("upgradedAction", u31.INSTANCE.m158942a()).m146486e(listM123530q9).m146484c(), new C46499t.a("upgradeFarePrice", u81.INSTANCE.m159027a()).m146486e(listM123530q13).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147017a())))).m146486e(listM123530q14).m146484c());
        __upgradeFareSection = listM123530q15;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("selectedFareSection", hb1.INSTANCE.m150988a()).m146486e(listM123530q4).m146484c(), new C46499t.a("journeyInfoSection", u51.INSTANCE.m158987a()).m146486e(listM123530q5).m146484c(), new C46499t.a("upgradeFareSection", wd1.INSTANCE.m161684a()).m146486e(listM123530q15).m146484c(), new C46499t.a("cardStatus", EnumC50792ty.INSTANCE.m158836a()).m146484c(), new C46499t.a("fareScrollIndex", bf1.INSTANCE.m147782a()).m146484c());
        f320346r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m245631a() {
        return __root;
    }
}
