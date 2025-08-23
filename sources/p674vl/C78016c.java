package p674vl;

import c30.C7463o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.cars.utils.CarMessagingCardTestingTags;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.C46834av;
import md0.C46846ax;
import md0.C47069bz;
import md0.C47686ez;
import md0.C47871fv;
import md0.C47877fw;
import md0.C47895fz;
import md0.C48085gv;
import md0.C48091gw;
import md0.C48291hv;
import md0.C48307hy;
import md0.C48719jy;
import md0.C48925ky;
import md0.C49130ly;
import md0.C49339my;
import md0.C49547ny;
import md0.C50372rx;
import md0.C51804yv;
import md0.a10;
import md0.bf1;
import md0.cb3;
import md0.ef1;
import md0.hd2;
import md0.th1;
import md0.v33;
import md0.xq4;
import md0.ye1;
import md0.ye3;
import md0.z63;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;
import p016ak.C1202k1;
import p016ak.C1215p;
import p405le.C43643d;
import p405le.C43666o0;
import p405le.C43680x;
import p645ul.C75888b0;
import p645ul.C75889c;
import p645ul.C75894e0;
import p645ul.C75896f0;
import p645ul.C75909m;
import p645ul.C75915p;
import p645ul.C75916p0;
import p645ul.C75917q;
import p645ul.C75921s;
import p645ul.C75925u;

/* compiled from: CarsSearchResultsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bD\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0007\u001a\u0004\bF\u0010G¨\u0006I"}, m122960d2 = {"Lvl/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__carRecommendationContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__saleBannerInfo", "d", "__map", "e", "__carsShoppingContext", PhoneLaunchActivity.TAG, "__crossIcon", "g", "__analytics", "h", "__appliedSortAndFilters", "i", "__carAppliedSortAndFilters", "j", "__makeModelDisclaimer", "k", "__recommendedSortDisclaimer", "l", "__shareFeedbackAction", "m", "__recommendedSortExplanation", "n", "__dynamicTitle", "o", "__carRecommendations", "p", "__summary", "q", "__carSearchListings", "r", "__analytics1", "s", "__action", "t", "__searchPagination", "u", "__loadMoreAction", Defaults.ABLY_VERSION_PARAM, "__loyaltyInfo", "w", "__carRentalLocations", "x", "__sortAndFilter", "y", "__shoppingContext", "z", "__multiItemPickUpDropOffMessage", "A", "__carSearchResults", "B", "__analytics2", "C", "__icon", "D", "__resetButtonAction", "E", "__carsErrorContent", "F", "__carSearchOrRecommendations", "G", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vl.c */
/* loaded from: classes14.dex */
public final class C78016c {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carSearchResults;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics2;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resetButtonAction;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carsErrorContent;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carSearchOrRecommendations;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: H */
    public static final int f319573H;

    /* renamed from: a */
    @NotNull
    public static final C78016c f319574a = new C78016c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carRecommendationContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saleBannerInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carsShoppingContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __crossIcon;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __appliedSortAndFilters;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carAppliedSortAndFilters;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __makeModelDisclaimer;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendedSortDisclaimer;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shareFeedbackAction;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendedSortExplanation;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dynamicTitle;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carRecommendations;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carSearchListings;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchPagination;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loadMoreAction;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyInfo;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carRentalLocations;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sortAndFilter;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __multiItemPickUpDropOffMessage;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CarRecommendations", C41062e.m123518e("CarRecommendations"));
        C75888b0 c75888b0 = C75888b0.f307396a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c75888b0.m237878a()).m146494a());
        __carRecommendationContent = listM123530q;
        ye1.Companion companion2 = ye1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("isSaleBannerApplicableForGuestUser", C46503v.m146498b(companion2.m162790a())).m146484c());
        __saleBannerInfo = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarMap", C41062e.m123518e("CarMap")).m146496c(C75915p.f307556a.m237905a()).m146494a());
        __map = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("searchId", companion.m149368a()).m146484c());
        __carsShoppingContext = listM123518e2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43680x.m137116a()).m146494a());
        __crossIcon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q4;
        th1.Companion companion3 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("crossIcon", C46503v.m146498b(companion3.m158586a())).m146486e(listM123530q3).m146484c(), new C46499t.a("analytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q4).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __appliedSortAndFilters = listM123530q5;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("appliedSortAndFilters", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C48085gv.INSTANCE.m150735a())))).m146486e(listM123530q5).m146484c());
        __carAppliedSortAndFilters = listM123518e3;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText"));
        C75925u c75925u = C75925u.f307643a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c75925u.m237915a()).m146494a());
        __makeModelDisclaimer = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __recommendedSortDisclaimer = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarShareFeedbackAction", C41062e.m123518e("CarShareFeedbackAction")).m146496c(C75896f0.f307437a.m237886a()).m146494a());
        __shareFeedbackAction = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarDisclaimerDialog", C41062e.m123518e("CarDisclaimerDialog")).m146496c(C75909m.f307514a.m237899a()).m146494a());
        __recommendedSortExplanation = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __dynamicTitle = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarRecommendations", C41062e.m123518e("CarRecommendations")).m146496c(c75888b0.m237878a()).m146494a());
        __carRecommendations = listM123530q11;
        C46499t c46499tM146484c4 = new C46499t.a("pageTitle", C46503v.m146498b(companion.m149368a())).m146484c();
        C46846ax.Companion companion4 = C46846ax.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("dynamicTitle", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147487a())))))).m146486e(listM123530q10).m146484c();
        C50372rx.Companion companion5 = C50372rx.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a("carRecommendations", C46503v.m146497a(companion5.m157012a())).m146486e(listM123530q11).m146484c());
        __summary = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(CarMessagingCardTestingTags.CAR_MESSAGING_CARD, C41062e.m123518e(CarMessagingCardTestingTags.CAR_MESSAGING_CARD)).m146496c(C75917q.f307568a.m237907a()).m146494a(), new C46501u.a("CarOfferCard", C41062e.m123518e("CarOfferCard")).m146496c(C75921s.f307601a.m237911a()).m146494a(), new C46501u.a("SponsoredContentPlacement", C41062e.m123518e("SponsoredContentPlacement")).m146496c(C7463o.f38571a.m31336a()).m146494a(), new C46501u.a("InsurtechPrimingCarListingCard", C41062e.m123518e("InsurtechPrimingCarListingCard")).m146496c(C1215p.f6196a.m3760a()).m146494a());
        __carSearchListings = listM123530q13;
        C46499t c46499tM146484c6 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("CarAnalytics", C41062e.m123518e("CarAnalytics"));
        C75889c c75889c = C75889c.f307401a;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c6, aVar4.m146496c(c75889c.m237879a()).m146494a());
        __analytics1 = listM123530q14;
        C46499t c46499tM146484c7 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C47871fv.Companion companion6 = C47871fv.INSTANCE;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(c46499tM146484c7, new C46499t.a("analytics", companion6.m150174a()).m146486e(listM123530q14).m146484c());
        __action = listM123530q15;
        bf1.Companion companion7 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("size", C46503v.m146498b(companion7.m147782a())).m146484c(), new C46499t.a("startingIndex", C46503v.m146498b(companion7.m147782a())).m146484c());
        __searchPagination = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(C46834av.INSTANCE.m147463a())).m146486e(listM123530q15).m146484c(), new C46499t.a("searchPagination", C46503v.m146498b(C48925ky.INSTANCE.m152977a())).m146486e(listM123530q16).m146484c());
        __loadMoreAction = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __loyaltyInfo = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarSearchLocations", C41062e.m123518e("CarSearchLocations")).m146496c(C75894e0.f307429a.m237884a()).m146494a());
        __carRentalLocations = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingSortAndFilters", C41062e.m123518e("ShoppingSortAndFilters")).m146496c(C1202k1.f6123a.m3747a()).m146494a());
        __sortAndFilter = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(C1192h0.f6081a.m3737a()).m146494a());
        __shoppingContext = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MultiItemPickUpDropOffMessage", C41062e.m123518e("MultiItemPickUpDropOffMessage")).m146496c(C75916p0.f307564a.m237906a()).m146494a());
        __multiItemPickUpDropOffMessage = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("isCaliforniaUser", companion2.m162790a()).m146484c(), new C46499t.a("saleBannerInfo", C46503v.m146498b(z63.INSTANCE.m163250a())).m146486e(listM123518e).m146484c(), new C46499t.a("map", C48091gw.INSTANCE.m150747a()).m146486e(listM123530q2).m146484c(), new C46499t.a("carsShoppingContext", C46503v.m146498b(C47895fz.INSTANCE.m150234a())).m146486e(listM123518e2).m146484c(), new C46499t.a("carAppliedSortAndFilters", C46503v.m146498b(C48291hv.INSTANCE.m151267a())).m146486e(listM123518e3).m146484c(), new C46499t.a("makeModelDisclaimer", C46503v.m146498b(companion4.m147487a())).m146486e(listM123530q6).m146484c(), new C46499t.a("recommendedSortDisclaimer", companion4.m147487a()).m146486e(listM123530q7).m146484c(), new C46499t.a("shareFeedbackAction", C49547ny.INSTANCE.m154730a()).m146486e(listM123530q8).m146484c(), new C46499t.a("recommendedSortExplanation", C46503v.m146498b(C51804yv.INSTANCE.m163070a())).m146486e(listM123530q9).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(C49339my.INSTANCE.m154134a())).m146486e(listM123530q12).m146484c(), new C46499t.a("carSearchListings", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C48307hy.INSTANCE.m151320a())))).m146486e(listM123530q13).m146484c(), new C46499t.a("loadMoreAction", C47877fw.INSTANCE.m150190a()).m146486e(listM123530q17).m146484c(), new C46499t.a("loyaltyInfo", C46503v.m146497a(C46503v.m146498b(companion4.m147487a()))).m146486e(listM123530q18).m146484c(), new C46499t.a("carRentalLocations", C46503v.m146498b(C48719jy.INSTANCE.m152404a())).m146486e(listM123530q19).m146484c(), new C46499t.a("sortAndFilter", C46503v.m146498b(ye3.INSTANCE.m162798a())).m146486e(listM123530q20).m146484c(), new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, cb3.INSTANCE.m148242a()).m146486e(listM123530q21).m146484c(), new C46499t.a("multiItemPickUpDropOffMessage", hd2.INSTANCE.m151013a()).m146486e(listM123530q22).m146484c());
        __carSearchResults = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAnalytics", C41062e.m123518e("CarAnalytics")).m146496c(c75889c.m237879a()).m146494a());
        __analytics2 = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a());
        __resetButtonAction = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("analytics", C46503v.m146498b(companion6.m150174a())).m146486e(listM123530q24).m146484c(), new C46499t.a("errorEventName", companion.m149368a()).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion3.m158586a()).m146486e(listM123530q25).m146484c(), new C46499t.a("resetButtonAction", xq4.INSTANCE.m162441a()).m146486e(listM123530q26).m146484c());
        __carsErrorContent = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("carRecommendationContent", C46503v.m146497a(C46503v.m146498b(companion5.m157012a()))).m146486e(listM123530q).m146484c(), new C46499t.a("carSearchResults", C49130ly.INSTANCE.m153540a()).m146486e(listM123530q23).m146484c(), new C46499t.a("carsErrorContent", C47069bz.INSTANCE.m148046a()).m146486e(listM123530q27).m146484c());
        __carSearchOrRecommendations = listM123530q28;
        C46499t.a aVar5 = new C46499t.a("carSearchOrRecommendations", C46503v.m146498b(C47686ez.INSTANCE.m149681a()));
        v33.Companion companion8 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar5.m146483b(C41063f.m123530q(new C46491p.a(companion8.m160539U0()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion8.m160553V0()).m146463b(new C46464b0("primaryCarSearchCriteria")).m146462a(), new C46491p.a(companion8.m160567W0()).m146463b(new C46464b0("shoppingCarSearchCriteria")).m146462a(), new C46491p.a(companion8.m160581X0()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q28).m146484c());
        f319573H = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m245171a() {
        return __root;
    }
}
