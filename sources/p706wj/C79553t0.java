package p706wj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import io.ably.lib.transport.Defaults;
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
import md0.a10;
import md0.ef1;
import md0.fq0;
import md0.gk2;
import md0.jj2;
import md0.kd2;
import md0.ke0;
import md0.kw2;
import md0.ok0;
import md0.ql2;
import md0.rl2;
import md0.th1;
import md0.v23;
import md0.v33;
import md0.vp0;
import md0.wj2;
import md0.wr0;
import md0.xj2;
import md0.yj2;
import org.jetbrains.annotations.NotNull;
import p288he.C31906j2;
import p288he.C31941s1;
import p405le.C43646e0;
import p405le.C43663n;
import se.C68321da;
import se.C68373ha;
import se.C68386ia;
import se.C68500r7;

/* compiled from: PackageSearchResultsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lwj/t0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__adaptExEvents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cards", "d", "__closeAnalytics", "e", "__map1", PhoneLaunchActivity.TAG, "__map", "g", "__openAnalytics", "h", "__mapAction", "i", "__recommendedPropertiesSelectionInfo", "j", "__packageSearchResults1", "k", "__destination", "l", "__primary", "m", "__properties", "n", "__onMultiItemSearchContext", "o", "__searchContext", "p", "__onPackageSearchResultsSuccessResponse", "q", "__errorAction", "r", "__icon", "s", "__secondaries", "t", "__onPackageSearchResultsErrorResponse", "u", "__packageSearch", Defaults.ABLY_VERSION_PARAM, "__packageSearchResults", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.t0 */
/* loaded from: classes13.dex */
public final class C79553t0 {

    /* renamed from: a */
    @NotNull
    public static final C79553t0 f328287a = new C79553t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExEvents;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __openAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapAction;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendedPropertiesSelectionInfo;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageSearchResults1;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destination;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSearchContext;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchContext;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageSearchResultsSuccessResponse;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorAction;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPackageSearchResultsErrorResponse;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageSearch;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageSearchResults;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: x */
    public static final int f328310x;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, C46503v.m146498b(companion.m149368a())).m146484c());
        __adaptExEvents = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageCard", C41062e.m123518e("PackageCard")).m146496c(C68321da.f273501a.m214229a()).m146494a());
        __cards = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43646e0 c43646e0 = C43646e0.f174775a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43646e0.m137082a()).m146494a());
        __closeAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicMap", C41062e.m123518e("EGDSBasicMap")).m146496c(C43663n.f174827a.m137099a()).m146494a());
        __map1 = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jj2.INSTANCE.m152191a())))).m146486e(listM123530q2).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("closeAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("map", C46503v.m146498b(ok0.INSTANCE.m155079a())).m146486e(listM123530q4).m146484c());
        __map = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43646e0.m137082a()).m146494a());
        __openAnalytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("map", C46503v.m146498b(ql2.INSTANCE.m156264a())).m146486e(listM123530q5).m146484c(), new C46499t.a("openAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q6).m146484c());
        __mapAction = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __recommendedPropertiesSelectionInfo = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageSearchResultsListing", C41063f.m123530q("EGDSHeading", "EGDSStandardMessagingCard", "PackageCard", "PackageUIClientIllustrationCard", "PackageUIMessagingCard")).m146496c(C68373ha.f273784a.m214281a()).m146494a());
        __packageSearchResults1 = listM123530q9;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("regionName", companion.m149368a()).m146484c());
        __destination = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("destination", C46503v.m146498b(ke0.INSTANCE.m152677a())).m146486e(listM123518e).m146484c());
        __primary = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("primary", C46503v.m146498b(kw2.INSTANCE.m152951a())).m146486e(listM123518e2).m146484c());
        __properties = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(v23.INSTANCE.m159520a()))).m146486e(listM123518e3).m146484c());
        __onMultiItemSearchContext = listM123518e4;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MultiItemSearchContext", C41062e.m123518e("MultiItemSearchContext")).m146496c(listM123518e4).m146494a());
        __searchContext = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("adaptExEvents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wr0.INSTANCE.m161879a())))).m146486e(listM123530q).m146484c(), new C46499t.a("mapAction", rl2.INSTANCE.m156847a()).m146486e(listM123530q7).m146484c(), new C46499t.a("disclaimer", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("recommendedPropertiesSelectionInfo", vp0.INSTANCE.m161314a()).m146486e(listM123530q8).m146484c(), new C46499t.a("packageSearchResults", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wj2.INSTANCE.m161763a())))).m146486e(listM123530q9).m146484c(), new C46499t.a("searchContext", C46503v.m146498b(kd2.INSTANCE.m152669a())).m146486e(listM123530q10).m146484c());
        __onPackageSearchResultsSuccessResponse = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageUIButton", C41062e.m123518e("PackageUIButton")).m146496c(C68386ia.f273864a.m214294a()).m146494a());
        __errorAction = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C68500r7.f274445a.m214408a()).m146494a());
        __icon = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C31906j2.f119926a.m94593a()).m146494a());
        __secondaries = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("errorAction", C46503v.m146498b(gk2.INSTANCE.m150582a())).m146486e(listM123530q12).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q13).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(fq0.INSTANCE.m150115a())))).m146486e(listM123530q14).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c());
        __onPackageSearchResultsErrorResponse = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageSearchResultsSuccessResponse", C41062e.m123518e("PackageSearchResultsSuccessResponse")).m146496c(listM123530q11).m146494a(), new C46501u.a("PackageSearchResultsErrorResponse", C41062e.m123518e("PackageSearchResultsErrorResponse")).m146496c(listM123530q15).m146494a());
        __packageSearch = listM123530q16;
        C46499t.a aVar2 = new C46499t.a("packageSearch", C46503v.m146498b(yj2.INSTANCE.m162868a()));
        xj2.Companion companion3 = xj2.INSTANCE;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(aVar2.m146483b(C41062e.m123518e(new C46491p.a(companion3.m162337b()).m146463b(new C46464b0("searchContext")).m146462a())).m146486e(listM123530q16).m146484c());
        __packageSearchResults = listM123518e5;
        __root = C41062e.m123518e(new C46499t.a("packageSearchResults", C46503v.m146498b(companion3.m162336a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160461O6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e5).m146484c());
        f328310x = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250729a() {
        return __root;
    }
}
