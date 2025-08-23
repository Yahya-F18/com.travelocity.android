package t30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.gs3;
import md0.h10;
import md0.l50;
import md0.pv3;
import md0.rv3;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFlightPathMapCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lt30/z1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__impressionTracking", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__coordinates", "d", "__paths", "e", "__data", PhoneLaunchActivity.TAG, "__action", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t30.z1 */
/* loaded from: classes16.dex */
public final class C71593z1 {

    /* renamed from: a */
    @NotNull
    public static final C71593z1 f286899a = new C71593z1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paths;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __data;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionAnalytics", C41062e.m123518e("ClientSideImpressionAnalytics")).m146496c(C71447d.f286309a.m223332a()).m146494a());
        __impressionTracking = listM123530q;
        ze1.Companion companion2 = ze1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(C20311h.a.f69492b, C46503v.m146498b(companion2.m163346a())).m146484c(), new C46499t.a(C20311h.a.f69493c, C46503v.m146498b(companion2.m163346a())).m146484c());
        __coordinates = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("coordinates", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(l50.INSTANCE.m153105a())))).m146486e(listM123530q2).m146484c());
        __paths = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("paths", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(pv3.INSTANCE.m155840a())))).m146486e(listM123518e).m146484c());
        __data = listM123518e2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsAction", C41063f.m123530q("CopyToClipboardAction", "TripsAcceptInviteAndNavigateToOverviewAction", "TripsAddToCalendarAction", "TripsAddToWalletAction", "TripsCancelActivityAction", "TripsCancelAssuranceAction", "TripsCancelCarAction", "TripsCancelFlightAction", "TripsCancelInsuranceAction", "TripsCancellationAction", "TripsChangeItemDatesAction", "TripsCloseDialogAction", "TripsCreateNewTripAction", "TripsCreateTripFromItemAction", "TripsCustomerNotificationOpenInAppAction", "TripsDeleteTripAction", "TripsDismissAction", "TripsDismissDrawerAction", "TripsExploreItinerariesAction", "TripsFormAction", "TripsInviteAcceptAction", "TripsInviteAction", "TripsLinkAction", "TripsMapAction", "TripsMapDirectionsAction", "TripsMoveItemToTripAction", "TripsNavigateToFilteredViewAction", "TripsNavigateToItemDetailsAction", "TripsNavigateToItemPricingAndRewardsAction", "TripsNavigateToItemReceiptAction", "TripsNavigateToItemVoucherAction", "TripsNavigateToListViewAction", "TripsNavigateToManageBookingAction", "TripsNavigateToManageTripAction", "TripsNavigateToTripOverviewAction", "TripsNavigateToViewAction", "TripsOpenBottomSheetAction", "TripsOpenChangeDatesDatePickerAction", "TripsOpenCreateNewTripDrawerAction", "TripsOpenCreateNewTripDrawerForItemAction", "TripsOpenDialogAction", "TripsOpenDrawerAction", "TripsOpenEditTripDrawerAction", "TripsOpenEmailDrawerAction", "TripsOpenFullScreenDialogAction", "TripsOpenInviteDrawerAction", "TripsOpenInviteTripItemDrawerAction", "TripsOpenMenuAction", "TripsOpenMoveTripItemDrawerAction", "TripsOpenMultiSectionDialogAction", "TripsOpenRequestSystemNotificationsDialogAction", "TripsOpenSaveToTripDrawerAction", "TripsPriceAlertAction", "TripsRecentSearchPriceAlertAction", "TripsSaveItemToTripAction", "TripsSaveNewTripAction", "TripsSendItineraryEmailAction", "TripsShareTripAction", "TripsUnsaveItemFromTripAction", "TripsUpdateTripAction", "TripsVirtualAgentInitAction")).m146496c(C71567v.f286815a.m223452a()).m146494a());
        __action = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impressionTracking", h10.INSTANCE.m150832a()).m146486e(listM123530q).m146484c(), new C46499t.a("data", C46503v.m146498b(rv3.INSTANCE.m156994a())).m146486e(listM123518e2).m146484c(), new C46499t.a("action", gs3.INSTANCE.m150697a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m223478a() {
        return __root;
    }
}
