package bs;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.cl0;
import md0.ef1;
import md0.f21;
import md0.g21;
import md0.s11;
import md0.th1;
import md0.u41;
import md0.ye1;
import mq.C52922b2;
import mq.C52927d;
import np.C55824z;
import org.jetbrains.annotations.NotNull;
import p218eq.C25416b;
import p218eq.C25418d;
import p218eq.C25423i;
import p750xr.C83653k0;

/* compiled from: FlightsExperienceActionButtonFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lbs/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clientAction", "d", "__icon", "e", "__egcsOnClickAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bs.q */
/* loaded from: classes14.dex */
public final class C6965q {

    /* renamed from: a */
    @NotNull
    public static final C6965q f36383a = new C6965q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsOnClickAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f36389g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52927d.f212077a.m166412a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClientAction", C41063f.m123530q("FlightsAncillaryContinueAction", "FlightsBookingAction", "FlightsBoundNavigation", "FlightsClickAction", "FlightsCreditClearAction", "FlightsCreditSelectionAction", "FlightsCreditSelectorOpenAction", "FlightsDialogCloseAction", "FlightsDialogTriggerAction", "FlightsFareTypeSelectionAction", "FlightsLegDropdownItemSelection", "FlightsLoadAncillariesAction", "FlightsMerchandisingBookAction", "FlightsNavigateToDetails", "FlightsRedirectOrDialog", "FlightsRefreshAction", "FlightsRemovePriceMatchPromiseAction", "FlightsResourceLinkAction", "FlightsResourceRedirectAction", "FlightsReturnToPreviousAction", "FlightsSearchCriteriaChangeAction", "FlightsSelectionAction", "FlightsStepperAction", "FlightsSwitchToggleAction", "FlightsTriggerDialogOrSheetAction", "InsuranceSwitchToggleAction", "MultiItemSelectPackage", "MultiItemSelectProducts")).m146496c(C83653k0.f344985a.m263591a()).m146494a(), new C46501u.a("FlightsSelectionAction", C41062e.m123518e("FlightsSelectionAction")).m146496c(C52922b2.f212051a.m166407a()).m146494a(), new C46501u.a("FlightsStepperAction", C41062e.m123518e("FlightsStepperAction")).m146496c(C25423i.f91673a.m75380a()).m146494a(), new C46501u.a("FlightsResourceLinkAction", C41062e.m123518e("FlightsResourceLinkAction")).m146496c(C25418d.f91643a.m75375a()).m146494a(), new C46501u.a("FlightsTriggerDialogOrSheetAction", C41062e.m123518e("FlightsTriggerDialogOrSheetAction")).m146496c(C6962o0.f36368a.m29780a()).m146494a(), new C46501u.a("FlightsClickAction", C41062e.m123518e("FlightsClickAction")).m146496c(C25416b.f91618a.m75373a()).m146494a());
        __clientAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C6967r.f36394a.m29785a()).m146494a());
        __icon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(C55824z.f221392a.m174096a()).m146494a());
        __egcsOnClickAnalytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("clientAction", C46503v.m146498b(g21.INSTANCE.m150284a())).m146486e(listM123530q2).m146484c(), new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q3).m146484c(), new C46499t.a("iconPosition", u41.INSTANCE.m158973a()).m146484c(), new C46499t.a("egcsOnClickAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("style", C46503v.m146498b(cl0.INSTANCE.m148379a())).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_WIDTH, s11.INSTANCE.m157079a()).m146484c());
        f36389g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m29783a() {
        return __root;
    }
}
