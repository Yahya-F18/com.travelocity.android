package p323ip;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.g21;
import md0.s11;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDetailDialogTriggerTypeFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lip/k;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clientAction", "d", "__onFlightsExperienceActionButton", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ip.k */
/* loaded from: classes14.dex */
public final class C35275k {

    /* renamed from: a */
    @NotNull
    public static final C35275k f134733a = new C35275k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsExperienceActionButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f134738f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C35270f.f134700a.m105490a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClientAction", C41063f.m123530q("FlightsAncillaryContinueAction", "FlightsBookingAction", "FlightsBoundNavigation", "FlightsClickAction", "FlightsCreditClearAction", "FlightsCreditSelectionAction", "FlightsCreditSelectorOpenAction", "FlightsDialogCloseAction", "FlightsDialogTriggerAction", "FlightsFareTypeSelectionAction", "FlightsLegDropdownItemSelection", "FlightsLoadAncillariesAction", "FlightsMerchandisingBookAction", "FlightsNavigateToDetails", "FlightsRedirectOrDialog", "FlightsRefreshAction", "FlightsRemovePriceMatchPromiseAction", "FlightsResourceLinkAction", "FlightsResourceRedirectAction", "FlightsReturnToPreviousAction", "FlightsSearchCriteriaChangeAction", "FlightsSelectionAction", "FlightsStepperAction", "FlightsSwitchToggleAction", "FlightsTriggerDialogOrSheetAction", "InsuranceSwitchToggleAction", "MultiItemSelectPackage", "MultiItemSelectProducts")).m146496c(C35268e.f134692a.m105488a()).m146494a());
        __clientAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("clientAction", C46503v.m146498b(g21.INSTANCE.m150284a())).m146486e(listM123530q2).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("style", C46503v.m146498b(cl0.INSTANCE.m148379a())).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_WIDTH, s11.INSTANCE.m157079a()).m146484c());
        __onFlightsExperienceActionButton = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceActionButton", C41062e.m123518e("FlightsExperienceActionButton")).m146496c(listM123530q3).m146494a());
        f134738f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m105495a() {
        return __root;
    }
}
