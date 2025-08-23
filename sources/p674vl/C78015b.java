package p674vl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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
import md0.C46840aw;
import md0.C47257cv;
import md0.C48091gw;
import md0.C49124lx;
import md0.C49530nv;
import md0.C49547ny;
import md0.C50378ry;
import md0.C51390ww;
import md0.C51598xw;
import md0.C52009zv;
import md0.ef1;
import md0.j63;
import md0.jj0;
import md0.th1;
import md0.v33;
import md0.xm1;
import md0.yz4;
import md0.zz4;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;
import p405le.C43682z;
import p645ul.C75885a;
import p645ul.C75887b;
import p645ul.C75914o0;
import p645ul.C75915p;
import p645ul.C75923t;

/* compiled from: CarDropOffSearchQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lvl/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__carDropOffTitle", "e", "__image", PhoneLaunchActivity.TAG, "__icon1", "g", "__attributes", "h", "__features", "i", "__fuelInfo", "j", "__vehicle", "k", "__image1", "l", "__vendor", "m", "__pickUpLocation", "n", "__dropOffLocation", "o", "__tripLocations", "p", "__detailsContext", "q", "__carPriceDetail", "r", "__selectButton", "s", "__viewMap", "t", "__carDropOffOfferCard", "u", "__map", Defaults.ABLY_VERSION_PARAM, "__button", "w", "__shareFeedbackAction", "x", "__carDropOffSearch", "y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vl.b */
/* loaded from: classes14.dex */
public final class C78015b {

    /* renamed from: a */
    @NotNull
    public static final C78015b f319540a = new C78015b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carDropOffTitle;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __attributes;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fuelInfo;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __vehicle;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __vendor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pickUpLocation;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dropOffLocation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripLocations;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsContext;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carPriceDetail;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectButton;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewMap;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carDropOffOfferCard;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shareFeedbackAction;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carDropOffSearch;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: z */
    public static final int f319565z;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __icon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(C75885a.f307335a.m237875a()).m146494a());
        __action = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("url", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion2.m158586a())).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(C46834av.INSTANCE.m147463a())).m146486e(listM123530q2).m146484c());
        __carDropOffTitle = listM123530q3;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c4, aVar2.m146496c(c43682z.m137118a()).m146494a());
        __image = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon1 = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q5).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __attributes = listM123530q6;
        C46499t c46499tM146484c5 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("VehicleFeature", C41062e.m123518e("VehicleFeature"));
        C75914o0 c75914o0 = C75914o0.f307550a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c5, aVar3.m146496c(c75914o0.m237904a()).m146494a());
        __features = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("VehicleFeature", C41062e.m123518e("VehicleFeature")).m146496c(c75914o0.m237904a()).m146494a());
        __fuelInfo = listM123530q8;
        xm1.Companion companion3 = xm1.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, companion3.m162376a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("category", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("description", companion.m149368a()).m146484c();
        zz4.Companion companion4 = zz4.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a(C20314k.a.f69536h, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m163690a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("features", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m163690a())))).m146486e(listM123530q7).m146484c(), new C46499t.a("fuelInfo", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m163690a())))).m146486e(listM123530q8).m146484c());
        __vehicle = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __image1 = listM123530q10;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, companion3.m162376a()).m146486e(listM123530q10).m146484c());
        __vendor = listM123518e;
        C46499t c46499tM146484c9 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("CarOfferVendorLocationInfo", C41062e.m123518e("CarOfferVendorLocationInfo"));
        C75923t c75923t = C75923t.f307627a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c9, aVar4.m146496c(c75923t.m237913a()).m146494a());
        __pickUpLocation = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarOfferVendorLocationInfo", C41062e.m123518e("CarOfferVendorLocationInfo")).m146496c(c75923t.m237913a()).m146494a());
        __dropOffLocation = listM123530q12;
        C51390ww.Companion companion5 = C51390ww.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("pickUpLocation", C46503v.m146498b(companion5.m161949a())).m146486e(listM123530q11).m146484c(), new C46499t.a("dropOffLocation", companion5.m161949a()).m146486e(listM123530q12).m146484c());
        __tripLocations = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a(CarConstants.CAR_OFFER_TOKEN, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("selectedAccessories", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("rewardPointsSelection", j63.INSTANCE.m152005a()).m146484c(), new C46499t.a("continuationContextualId", companion.m149368a()).m146484c());
        __detailsContext = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("priceTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("priceSubInfo", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c());
        __carPriceDetail = listM123530q15;
        C46499t c46499tM146484c10 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem"));
        C75887b c75887b = C75887b.f307389a;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c10, aVar5.m146496c(c75887b.m237877a()).m146494a());
        __selectButton = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(c75887b.m237877a()).m146494a());
        __viewMap = listM123530q17;
        C46499t c46499tM146484c11 = new C46499t.a("vehicle", C46503v.m146498b(yz4.INSTANCE.m163137a())).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a(OTUXParamsKeys.OT_UX_VENDOR, C46503v.m146498b(C50378ry.INSTANCE.m157026a())).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("tripLocations", C46503v.m146498b(C51598xw.INSTANCE.m162517a())).m146486e(listM123530q13).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("detailsContext", C46503v.m146498b(C49530nv.INSTANCE.m154686a())).m146486e(listM123530q14).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("carPriceDetail", C46503v.m146498b(C49124lx.INSTANCE.m153524a())).m146486e(listM123530q15).m146484c();
        C47257cv.Companion companion6 = C47257cv.INSTANCE;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, new C46499t.a("selectButton", C46503v.m146498b(companion6.m148523a())).m146486e(listM123530q16).m146484c(), new C46499t.a("viewMap", C46503v.m146498b(companion6.m148523a())).m146486e(listM123530q17).m146484c());
        __carDropOffOfferCard = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarMap", C41062e.m123518e("CarMap")).m146496c(C75915p.f307556a.m237905a()).m146494a());
        __map = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(c75887b.m237877a()).m146494a());
        __button = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("button", C46503v.m146498b(companion6.m148523a())).m146486e(listM123530q20).m146484c());
        __shareFeedbackAction = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("carDropOffTitle", C46503v.m146498b(C46840aw.INSTANCE.m147475a())).m146486e(listM123530q3).m146484c(), new C46499t.a("carDropOffOfferCardTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("carDropOffOfferCard", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C52009zv.INSTANCE.m163616a())))).m146486e(listM123530q18).m146484c(), new C46499t.a("map", C48091gw.INSTANCE.m150747a()).m146486e(listM123530q19).m146484c(), new C46499t.a("shareFeedbackAction", C49547ny.INSTANCE.m154730a()).m146486e(listM123530q21).m146484c());
        __carDropOffSearch = listM123530q22;
        C46499t.a aVar6 = new C46499t.a("carDropOffSearch", C46503v.m146498b(jj0.INSTANCE.m152187a()));
        v33.Companion companion7 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar6.m146483b(C41063f.m123530q(new C46491p.a(companion7.m160497R0()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion7.m160511S0()).m146463b(new C46464b0("primaryCarSearchCriteria")).m146462a(), new C46491p.a(companion7.m160525T0()).m146463b(new C46464b0("secondaryCriteria")).m146462a())).m146486e(listM123530q22).m146484c());
        f319565z = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m245170a() {
        return __root;
    }
}
