package p743xk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47490e0;
import md0.C48138h4;
import md0.C48531j1;
import md0.C48559j5;
import md0.C48964l4;
import md0.C49351n0;
import md0.C49580o3;
import md0.C50615t3;
import md0.a10;
import md0.ef1;
import md0.fq0;
import md0.gr2;
import md0.hk0;
import md0.hl0;
import md0.th1;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31898h2;
import p288he.C31906j2;
import p288he.C31920n0;
import p288he.C31928p0;
import p288he.C31937r1;
import p288he.C31958x;
import p288he.C31960x1;
import p405le.C43643d;
import p405le.C43680x;
import p673vk.C77893h;

/* compiled from: ActivityTileFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lxk/z0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__imageCarousel", "d", "__cardBadges", "e", "__activityDuration", PhoneLaunchActivity.TAG, "__averageScorePhraseParts", "g", "__disclaimer", "h", "__reviewRatingBadge", "i", "__reviewSuperlative", "j", "__reviewSummary", "k", "__selectedOfferDetails", "l", "__enhancedCleaningFeature", "m", "__freeCancellationFeature", "n", "__tileTop", "o", "__pinnedTopBottom", "p", "__features", "q", "__detailsLink", "r", "__leadTicketPrice", "s", "__tripUpdateButtons", "t", "__tripUpdateButtonsAction", "u", "__clientSideAnalytics", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk.z0 */
/* loaded from: classes13.dex */
public final class C83126z0 {

    /* renamed from: a */
    @NotNull
    public static final C83126z0 f343155a = new C83126z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageCarousel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardBadges;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityDuration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __averageScorePhraseParts;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewRatingBadge;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSuperlative;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSummary;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedOfferDetails;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __enhancedCleaningFeature;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __freeCancellationFeature;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tileTop;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pinnedTopBottom;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsLink;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leadTicketPrice;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripUpdateButtons;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripUpdateButtonsAction;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: w */
    public static final int f343177w;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C31920n0.f119972a.m94607a()).m146494a());
        __primary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCarousel", C41062e.m123518e("EGDSCarousel")).m146496c(C31958x.f120120a.m94645a()).m146494a());
        __imageCarousel = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityCardBadges", C41062e.m123518e("ActivityCardBadges")).m146496c(C83085g.f342904a.m262294a()).m146494a());
        __cardBadges = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem"));
        C31906j2 c31906j2 = C31906j2.f119926a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31906j2.m94593a()).m146494a());
        __activityDuration = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText"));
        C31960x1 c31960x1 = C31960x1.f120128a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c31960x1.m94647a()).m146494a());
        __averageScorePhraseParts = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityDisclaimerDialog", C41062e.m123518e("ActivityDisclaimerDialog")).m146496c(C83099m.f343002a.m262308a()).m146494a());
        __disclaimer = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __reviewRatingBadge = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c31960x1.m94647a()).m146494a());
        __reviewSuperlative = listM123530q8;
        zp0.Companion companion2 = zp0.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("averageScorePhraseParts", C46503v.m146497a(C46503v.m146498b(companion2.m163516a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("disclaimer", C48531j1.INSTANCE.m151903a()).m146486e(listM123530q6).m146484c(), new C46499t.a("reviewRatingBadge", hk0.INSTANCE.m151098a()).m146486e(listM123530q7).m146484c(), new C46499t.a("reviewSuperlative", companion2.m163516a()).m146486e(listM123530q8).m146484c(), new C46499t.a("reviewCountMessage", companion.m149368a()).m146484c());
        __reviewSummary = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSIconText", C41062e.m123518e("EGDSIconText")).m146496c(C31928p0.f119997a.m94615a()).m146494a());
        __selectedOfferDetails = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C31898h2.f119902a.m94585a()).m146494a());
        __enhancedCleaningFeature = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(c31906j2.m94593a()).m146494a());
        __freeCancellationFeature = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __tileTop = listM123530q13;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("tileTop", th1.INSTANCE.m158586a()).m146486e(listM123530q13).m146484c());
        __pinnedTopBottom = listM123518e;
        fq0.Companion companion3 = fq0.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("selectedOfferDetails", C46503v.m146497a(C46503v.m146498b(companion3.m150115a()))).m146486e(listM123530q10).m146484c(), new C46499t.a("enhancedCleaningFeature", companion3.m150115a()).m146486e(listM123530q11).m146484c(), new C46499t.a("freeCancellationFeature", companion3.m150115a()).m146486e(listM123530q12).m146484c(), new C46499t.a("pinnedTopBottom", gr2.INSTANCE.m150675a()).m146486e(listM123518e).m146484c());
        __features = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityAnchoredMessage", C41062e.m123518e("ActivityAnchoredMessage")).m146496c(C83076d.f342851a.m262285a()).m146494a());
        __detailsLink = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityPriceDisplay", C41062e.m123518e("ActivityPriceDisplay")).m146496c(C77893h.f319081a.m244863a()).m146494a());
        __leadTicketPrice = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityTripUpdateButtons", C41062e.m123518e("ActivityTripUpdateButtons")).m146496c(C83090h1.f342958a.m262299a()).m146494a());
        __tripUpdateButtons = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityOpenXsellOffersModalAction", C41062e.m123518e("ActivityOpenXsellOffersModalAction")).m146496c(C83096k0.f342987a.m262305a()).m146494a());
        __tripUpdateButtonsAction = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q19;
        __root = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion3.m150115a())).m146486e(listM123530q).m146484c(), new C46499t.a("imageCarousel", hl0.INSTANCE.m151114a()).m146486e(listM123530q2).m146484c(), new C46499t.a("cardBadges", C49351n0.INSTANCE.m154160a()).m146486e(listM123530q3).m146484c(), new C46499t.a("activityDuration", companion3.m150115a()).m146486e(listM123530q4).m146484c(), new C46499t.a("reviewSummary", C48138h4.INSTANCE.m150890a()).m146486e(listM123530q9).m146484c(), new C46499t.a("features", C46503v.m146498b(C48964l4.INSTANCE.m153083a())).m146486e(listM123530q14).m146484c(), new C46499t.a("detailsLink", C47490e0.INSTANCE.m149151a()).m146486e(listM123530q15).m146484c(), new C46499t.a("leadTicketPrice", C46503v.m146498b(C50615t3.INSTANCE.m158370a())).m146486e(listM123530q16).m146484c(), new C46499t.a("tripUpdateButtons", C48559j5.INSTANCE.m151977a()).m146486e(listM123530q17).m146484c(), new C46499t.a("tripUpdateButtonsAction", C49580o3.INSTANCE.m154811a()).m146486e(listM123530q18).m146484c(), new C46499t.a("clientSideAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q19).m146484c());
        f343177w = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m262335a() {
        return __root;
    }
}
