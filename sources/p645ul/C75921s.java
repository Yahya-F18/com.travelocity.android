package p645ul;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46834av;
import md0.C46846ax;
import md0.C47280cz;
import md0.C49530nv;
import md0.C49751ox;
import md0.C50164qw;
import md0.C50378ry;
import md0.C51183vw;
import md0.C51390ww;
import md0.C51598xw;
import md0.ef1;
import md0.k04;
import md0.qh1;
import md0.r04;
import md0.s04;
import md0.xm1;
import md0.yz4;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;
import t30.C71480h4;

/* compiled from: CarOfferCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lul/s;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__vehicle", "d", "__actionableConfidenceMessages", "e", "__offerBadges", PhoneLaunchActivity.TAG, "__tripsSaveItem", "g", "__tripsSaveItemWrapper", "h", "__priceBadges", "i", "__priceSummary", "j", "__richRatingText", "k", "__review", "l", "__image", "m", "__vendor", "n", "__pickUpLocation", "o", "__dropOffLocation", "p", "__tripLocations", "q", "__infositeURL", "r", "__detailsContext", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul.s */
/* loaded from: classes14.dex */
public final class C75921s {

    /* renamed from: a */
    @NotNull
    public static final C75921s f307601a = new C75921s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __vehicle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionableConfidenceMessages;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerBadges;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsSaveItem;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsSaveItemWrapper;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceBadges;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __richRatingText;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __review;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __vendor;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pickUpLocation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dropOffLocation;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripLocations;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infositeURL;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsContext;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: t */
    public static final int f307620t;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(C75885a.f307335a.m237875a()).m146494a());
        __action = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VehicleDetails", C41062e.m123518e("VehicleDetails")).m146496c(C75930w0.f307672a.m237920a()).m146494a());
        __vehicle = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(C75925u.f307643a.m237915a()).m146494a());
        __actionableConfidenceMessages = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("CarOfferBadge", C41062e.m123518e("CarOfferBadge"));
        C75919r c75919r = C75919r.f307592a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c75919r.m237909a()).m146494a());
        __offerBadges = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __tripsSaveItem = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("tripsSaveItem", C46503v.m146498b(k04.INSTANCE.m152472a())).m146486e(listM123530q5).m146484c(), new C46499t.a("variant", r04.INSTANCE.m156524a()).m146484c());
        __tripsSaveItemWrapper = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarOfferBadge", C41062e.m123518e("CarOfferBadge")).m146496c(c75919r.m237909a()).m146494a());
        __priceBadges = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPriceSummary", C41062e.m123518e("CarPriceSummary")).m146496c(C75918q0.f307580a.m237908a()).m146494a());
        __priceSummary = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarsRichText", C41062e.m123518e("CarsRichText")).m146496c(C75904j0.f307487a.m237894a()).m146494a());
        __richRatingText = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("rating", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("superlative", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("totalCount", companion.m149368a()).m146484c(), new C46499t.a("richRatingText", C47280cz.INSTANCE.m148593a()).m146486e(listM123530q9).m146484c());
        __review = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __image = listM123530q11;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q11).m146484c());
        __vendor = listM123518e;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("CarOfferVendorLocationInfo", C41062e.m123518e("CarOfferVendorLocationInfo"));
        C75923t c75923t = C75923t.f307627a;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c75923t.m237913a()).m146494a());
        __pickUpLocation = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarOfferVendorLocationInfo", C41062e.m123518e("CarOfferVendorLocationInfo")).m146496c(c75923t.m237913a()).m146494a());
        __dropOffLocation = listM123530q13;
        C51390ww.Companion companion2 = C51390ww.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("pickUpLocation", C46503v.m146498b(companion2.m161949a())).m146486e(listM123530q12).m146484c(), new C46499t.a("dropOffLocation", companion2.m161949a()).m146486e(listM123530q13).m146484c());
        __tripLocations = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("relativePath", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __infositeURL = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a(CarConstants.CAR_OFFER_TOKEN, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("principalToken", companion.m149368a()).m146484c(), new C46499t.a("continuationContextualId", companion.m149368a()).m146484c());
        __detailsContext = listM123530q16;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("accessibilityString", companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("action", C46503v.m146498b(C46834av.INSTANCE.m147463a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("vehicle", C46503v.m146498b(yz4.INSTANCE.m163137a())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("actionableConfidenceMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C46846ax.INSTANCE.m147487a())))).m146486e(listM123530q3).m146484c();
        C50164qw.Companion companion3 = C50164qw.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("offerBadges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m156436a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("tripsSaveItemWrapper", s04.INSTANCE.m157064a()).m146486e(listM123530q6).m146484c(), new C46499t.a("priceBadges", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m156436a())))).m146486e(listM123530q7).m146484c(), new C46499t.a("priceSummary", C46503v.m146498b(C49751ox.INSTANCE.m155269a())).m146486e(listM123530q8).m146484c(), new C46499t.a(Navigation.NAV_CUSTOMER_RECOMMENDATION, C51183vw.INSTANCE.m161420a()).m146486e(listM123530q10).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_VENDOR, C46503v.m146498b(C50378ry.INSTANCE.m157026a())).m146486e(listM123518e).m146484c(), new C46499t.a("tripLocations", C46503v.m146498b(C51598xw.INSTANCE.m162517a())).m146486e(listM123530q14).m146484c(), new C46499t.a("infositeURL", C46503v.m146498b(qh1.INSTANCE.m156200a())).m146486e(listM123530q15).m146484c(), new C46499t.a("detailsContext", C46503v.m146498b(C49530nv.INSTANCE.m154686a())).m146486e(listM123530q16).m146484c(), new C46499t.a("offerHeading", companion.m149368a()).m146484c(), new C46499t.a("multiItemPriceToken", companion.m149368a()).m146484c());
        f307620t = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m237911a() {
        return __root;
    }
}
