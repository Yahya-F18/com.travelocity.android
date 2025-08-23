package v90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import f60.C26429a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.fd4;
import md0.ni4;
import md0.qo4;
import md0.we4;
import md0.xe4;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;
import y60.C84891r;
import z40.C86774d;

/* compiled from: TripsUIItinerarySavedItemSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lv90/p0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cardAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__image", "d", "__pricePrimer", "e", "__secondaries", PhoneLaunchActivity.TAG, "__trigger", "g", "__unsaveTrigger", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v90.p0 */
/* loaded from: classes16.dex */
public final class C77466p0 {

    /* renamed from: a */
    @NotNull
    public static final C77466p0 f315059a = new C77466p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePrimer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __unsaveTrigger;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f315067i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIPlannedItemCardAction", C41063f.m123530q("TripsUIItemCardNoAction", "TripsUIViewPackageAction", "UILinkAction")).m146496c(C86774d.f358244a.m272432a()).m146494a());
        __cardAction = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __image = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemPricePrimer", C41062e.m123518e("TripsUIItemPricePrimer")).m146496c(C26429a.f96366a.m78619a()).m146494a());
        __pricePrimer = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItinerarySavedItemSecondary", C41063f.m123530q("EGDSGraphicText", "EGDSPlainText", "Image", "TripsUIRatingText", "TripsUITruncatedText")).m146496c(C77464o0.f315053a.m243018a()).m146494a());
        __secondaries = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItinerarySavedItemTrigger", C41063f.m123530q("TripsUIScheduleItemTrigger", "TripsUIUnsaveTrigger")).m146496c(C77468q0.f315071a.m243022a()).m146494a());
        __trigger = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIUnsaveTrigger", C41062e.m123518e("TripsUIUnsaveTrigger")).m146496c(C84891r.f349639a.m267098a()).m146494a());
        __unsaveTrigger = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("cardAction", C46503v.m146498b(ni4.INSTANCE.m154435a())).m146486e(listM123530q).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q2).m146484c(), new C46499t.a("pricePrimer", fd4.INSTANCE.m149933a()).m146486e(listM123530q3).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(we4.INSTANCE.m161703a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("trigger", C46503v.m146498b(xe4.INSTANCE.m162273a())).m146486e(listM123530q5).m146484c(), new C46499t.a("unsaveTrigger", C46503v.m146498b(qo4.INSTANCE.m156315a())).m146486e(listM123530q6).m146484c());
        f315067i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m243020a() {
        return __root;
    }
}
