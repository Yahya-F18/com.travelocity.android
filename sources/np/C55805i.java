package np;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.f21;
import md0.g21;
import md0.th1;
import md0.u41;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import se.C68500r7;

/* compiled from: FlightsBagExperienceActionLinkFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lnp/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__egcsOnClickAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__egcsAnalytics", "d", "__icon", "e", "__clientAction", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np.i */
/* loaded from: classes14.dex */
public final class C55805i {

    /* renamed from: a */
    @NotNull
    public static final C55805i f221270a = new C55805i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsOnClickAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientAction;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f221276g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics"));
        C55824z c55824z = C55824z.f221392a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c55824z.m174096a()).m146494a());
        __egcsOnClickAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(c55824z.m174096a()).m146494a());
        __egcsAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C68500r7.f274445a.m214408a()).m146494a());
        __icon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClientAction", C41063f.m123530q("FlightsAncillaryContinueAction", "FlightsBookingAction", "FlightsBoundNavigation", "FlightsClickAction", "FlightsCreditClearAction", "FlightsCreditSelectionAction", "FlightsCreditSelectorOpenAction", "FlightsDialogCloseAction", "FlightsDialogTriggerAction", "FlightsFareTypeSelectionAction", "FlightsLegDropdownItemSelection", "FlightsLoadAncillariesAction", "FlightsMerchandisingBookAction", "FlightsNavigateToDetails", "FlightsRedirectOrDialog", "FlightsRefreshAction", "FlightsRemovePriceMatchPromiseAction", "FlightsResourceLinkAction", "FlightsResourceRedirectAction", "FlightsReturnToPreviousAction", "FlightsSearchCriteriaChangeAction", "FlightsSelectionAction", "FlightsStepperAction", "FlightsSwitchToggleAction", "FlightsTriggerDialogOrSheetAction", "InsuranceSwitchToggleAction", "MultiItemSelectPackage", "MultiItemSelectProducts")).m146496c(C55789a.f221162a.m174061a()).m146494a());
        __clientAction = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c();
        f21.Companion companion2 = f21.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("egcsOnClickAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m149733a())))).m146486e(listM123530q).m146484c(), new C46499t.a("egcsAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m149733a())))).m146486e(listM123530q2).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q3).m146484c(), new C46499t.a("clientAction", C46503v.m146498b(g21.INSTANCE.m150284a())).m146486e(listM123530q4).m146484c(), new C46499t.a("iconPosition", u41.INSTANCE.m158973a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        f221276g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174077a() {
        return __root;
    }
}
