package d10;

import a20.C0139j;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import k10.C38603e;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import m10.C45892e;
import m10.C45900m;
import m10.C45902o;
import m10.C45904q;
import m10.C45908u;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.a10;
import md0.ap0;
import md0.bf1;
import md0.bl0;
import md0.cp0;
import md0.ef1;
import md0.hp0;
import md0.jn0;
import md0.km0;
import md0.tk3;
import md0.w73;
import md0.wy0;
import md0.xo0;
import md0.xy0;
import md0.yo0;
import md0.yy0;
import o10.C56815f;
import org.jetbrains.annotations.NotNull;
import p288he.C31895h;
import p288he.C31943t;
import p405le.C43643d;
import r10.C63550l;
import r10.C63551m;

/* compiled from: FlightSearchFormFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Ld10/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightTypeSelector", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__errorSummary", "d", "__elements", "e", "__search", PhoneLaunchActivity.TAG, "__addLeg", "g", "__removeLeg", "h", "__legHeading", "i", "__locations", "j", "__date", "k", "__legs", "l", "__searchLocation", "m", "__datePrefillImpression", "n", "__searchFormAnalytics", "o", "__travelersComposition", "p", "__playback", "q", "__softPackages", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d10.a */
/* loaded from: classes15.dex */
public final class C21069a {

    /* renamed from: a */
    @NotNull
    public static final C21069a f72773a = new C21069a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightTypeSelector;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorSummary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __search;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addLeg;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __removeLeg;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legHeading;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __locations;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __date;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legs;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchLocation;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __datePrefillImpression;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchFormAnalytics;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelersComposition;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __playback;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __softPackages;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: s */
    public static final int f72791s;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSSearchFormInputField", C41062e.m123518e("EGDSSearchFormInputField"));
        C45908u c45908u = C45908u.f184370a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c45908u.m144614a()).m146494a());
        __flightTypeSelector = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSErrorSummary", C41062e.m123518e("EGDSErrorSummary")).m146496c(C45892e.f184311a.m144598a()).m146494a());
        __errorSummary = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormTravelersField", C41062e.m123518e("EGDSSearchFormTravelersField")).m146496c(C63550l.f253465a.m197900a()).m146494a(), new C46501u.a("EGDSSearchFormInputField", C41062e.m123518e("EGDSSearchFormInputField")).m146495b(C41062e.m123518e(new CompiledCondition("includeCabinClass", false))).m146496c(c45908u.m144614a()).m146494a());
        __elements = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormButton", C41062e.m123518e("EGDSSearchFormButton")).m146496c(C45900m.f184330a.m144606a()).m146494a());
        __search = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE));
        C31943t c31943t = C31943t.f120053a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c31943t.m94630a()).m146494a());
        __addLeg = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __removeLeg = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(C31895h.f119893a.m94582a()).m146494a());
        __legHeading = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormLocationsField", C41062e.m123518e("EGDSSearchFormLocationsField")).m146496c(C45902o.f184337a.m144608a()).m146494a());
        __locations = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormDatePickerField", C41062e.m123518e("EGDSSearchFormDatePickerField")).m146496c(C38603e.f149279a.m115469a()).m146494a());
        __date = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("locations", C46503v.m146498b(cp0.INSTANCE.m148432a())).m146486e(listM123530q8).m146484c(), new C46499t.a("date", C46503v.m146498b(xo0.INSTANCE.m162403a())).m146486e(listM123530q9).m146484c());
        __legs = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SearchLocation", C41062e.m123518e("SearchLocation")).m146496c(C56815f.f225037a.m177190a()).m146494a());
        __searchLocation = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __datePrefillImpression = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("datePrefillImpression", a10.INSTANCE.m147017a()).m146486e(listM123530q12).m146484c());
        __searchFormAnalytics = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightSearchFormTravelersComposition", C41062e.m123518e("FlightSearchFormTravelersComposition")).m146496c(C63551m.f253472a.m197901a()).m146494a());
        __travelersComposition = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchPlayback", C41062e.m123518e("EGDSSearchPlayback")).m146496c(C45904q.f184349a.m144610a()).m146494a());
        __playback = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SoftPackages", C41062e.m123518e("SoftPackages")).m146496c(C0139j.f626a.m372a()).m146494a());
        __softPackages = listM123530q16;
        C46499t c46499tM146484c3 = new C46499t.a("egdsElementId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("actionURL", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("localDateFormat", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("maxAllowedLegs", bf1.INSTANCE.m147782a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("flightTypeSelector", C46503v.m146498b(ap0.INSTANCE.m147388a())).m146485d(C41062e.m123518e(new CompiledCondition("includeFlightType", false))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("errorSummary", km0.INSTANCE.m152787a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(yo0.INSTANCE.m162929a())))).m146486e(listM123530q3).m146484c();
        bl0.Companion companion2 = bl0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, new C46499t.a(ClickstreamConstants.SEARCH_CATEGORY, companion2.m147853a()).m146486e(listM123530q4).m146484c(), new C46499t.a("addLeg", companion2.m147853a()).m146486e(listM123530q5).m146484c(), new C46499t.a("removeLeg", companion2.m147853a()).m146486e(listM123530q6).m146484c(), new C46499t.a("legHeading", jn0.INSTANCE.m152239a()).m146486e(listM123530q7).m146484c(), new C46499t.a("legs", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(xy0.INSTANCE.m162551a())))).m146486e(listM123530q10).m146484c(), new C46499t.a("searchLocation", w73.INSTANCE.m161613a()).m146486e(listM123530q11).m146484c(), new C46499t.a("searchFormAnalytics", wy0.INSTANCE.m161981a()).m146486e(listM123530q13).m146484c(), new C46499t.a("travelersComposition", yy0.INSTANCE.m163118a()).m146486e(listM123530q14).m146484c(), new C46499t.a("playback", hp0.INSTANCE.m151178a()).m146486e(listM123530q15).m146484c(), new C46499t.a("softPackages", tk3.INSTANCE.m158637a()).m146486e(listM123530q16).m146484c());
        f72791s = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m61979a() {
        return __root;
    }
}
