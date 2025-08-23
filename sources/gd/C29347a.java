package gd;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import md0.a40;
import md0.bl0;
import md0.dk0;
import md0.ef1;
import md0.v33;
import md0.xm1;
import md0.y30;
import org.jetbrains.annotations.NotNull;
import p288he.C31943t;
import p405le.C43637a;
import p405le.C43682z;

/* compiled from: ConfirmationSummaryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lgd/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analyticsEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__confirmationSummarySections", "d", "__image", "e", "__redirectToTripButton", PhoneLaunchActivity.TAG, "__confirmationSummary", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gd.a */
/* loaded from: classes12.dex */
public final class C29347a {

    /* renamed from: a */
    @NotNull
    public static final C29347a f109504a = new C29347a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsEvent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __confirmationSummarySections;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __redirectToTripButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __confirmationSummary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f109511h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(C43637a.f174749a.m137073a()).m146494a());
        __analyticsEvent = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("confirmationSummarySectionDescription", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("confirmationSummarySectionValue", C46503v.m146498b(companion.m149368a())).m146484c());
        __confirmationSummarySections = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __image = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __redirectToTripButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("assuranceHeading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("analyticsEvent", dk0.INSTANCE.m148885a()).m146486e(listM123530q).m146484c(), new C46499t.a("confirmationSummarySections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a40.INSTANCE.m147069a())))).m146486e(listM123530q2).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123530q3).m146484c(), new C46499t.a("redirectToTripButton", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q4).m146484c(), new C46499t.a("url", C46503v.m146498b(companion.m149368a())).m146484c());
        __confirmationSummary = listM123530q5;
        C46499t.a aVar = new C46499t.a("confirmationSummary", C46503v.m146498b(y30.INSTANCE.m162638a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160316E1()).m146463b(new C46464b0("confirmationSummaryParams")).m146462a(), new C46491p.a(companion2.m160330F1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160344G1()).m146463b(new C46464b0("orderId")).m146462a())).m146486e(listM123530q5).m146484c());
        f109511h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m87257a() {
        return __root;
    }
}
