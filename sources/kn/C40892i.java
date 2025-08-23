package kn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.gf0;
import md0.jq4;
import md0.mf0;
import md0.of0;
import md0.pr4;
import md0.qr4;
import md0.up0;
import md0.uq4;
import md0.v33;
import md0.vp0;
import md0.xm1;
import md0.xq4;
import org.jetbrains.annotations.NotNull;
import p215en.C25215q;
import p215en.C25223u;
import p215en.C25225v;
import p288he.C31937r1;
import p288he.C31941s1;
import p405le.C43643d;

/* compiled from: DestinationTravelGuideRecommendationQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lkn/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cards", "d", "__impression", "e", "__bottomLink", PhoneLaunchActivity.TAG, "__onImage", "g", "__backgroundImage", "h", "__badge", "i", "__resource", "j", "__analytics", "k", "__onUILinkAction", "l", "__action", "m", "__onUIPrimaryButton", "n", "__button", "o", "__travelGuideRecommendation", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kn.i */
/* loaded from: classes14.dex */
public final class C40892i {

    /* renamed from: a */
    @NotNull
    public static final C40892i f159133a = new C40892i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bottomLink;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onImage;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backgroundImage;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUILinkAction;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onUIPrimaryButton;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelGuideRecommendation;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationHeading", C41062e.m123518e("DestinationRecommendationHeading")).m146496c(C25225v.f90813a.m74894a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationCard", C41062e.m123518e("DestinationRecommendationCard")).m146496c(C25223u.f90796a.m74892a()).m146494a());
        __cards = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C25215q.f90752a.m74884a()).m146494a());
        __impression = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __bottomLink = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __onImage = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(listM123530q5).m146494a());
        __backgroundImage = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __badge = listM123530q7;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __resource = listM123518e;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q8;
        C46499t c46499tM146484c = new C46499t.a("target", C46503v.m146498b(uq4.INSTANCE.m159326a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("resource", C46503v.m146498b(pr4.INSTANCE.m155782a())).m146482a("buttonLinkResource").m146486e(listM123518e).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q8).m146484c());
        __onUILinkAction = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(listM123530q9).m146494a());
        __action = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("action", jq4.INSTANCE.m152290a()).m146482a("buttonAction").m146486e(listM123530q10).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onUIPrimaryButton = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(listM123530q11).m146494a());
        __button = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(of0.INSTANCE.m155009a())).m146486e(listM123530q).m146484c(), new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(gf0.INSTANCE.m150488a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("impression", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("bottomLink", vp0.INSTANCE.m161314a()).m146486e(listM123530q4).m146484c(), new C46499t.a("backgroundImage", xm1.INSTANCE.m162376a()).m146486e(listM123530q6).m146484c(), new C46499t.a("badge", up0.INSTANCE.m159273a()).m146486e(listM123530q7).m146484c(), new C46499t.a("button", xq4.INSTANCE.m162441a()).m146486e(listM123530q12).m146484c());
        __travelGuideRecommendation = listM123530q13;
        C46499t.a aVar = new C46499t.a("travelGuideRecommendation", mf0.INSTANCE.m153823a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160630aa()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160644ba()).m146463b(new C46464b0("policy")).m146462a(), new C46491p.a(companion3.m160658ca()).m146463b(new C46464b0("travelGuidePageContextInput")).m146462a())).m146486e(listM123530q13).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122644a() {
        return __root;
    }
}
