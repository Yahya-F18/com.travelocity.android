package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsActionFactory;
import com.expedia.bookings.androidcommon.trips.TripsSnackbarViewModelFactory;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIFloatingActionButton;
import com.expedia.bookings.data.sdui.SDUIInlineNotification;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.SDUITripsSideEffect;
import com.expedia.bookings.data.sdui.trips.SDUIButton;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.data.sdui.trips.SDUITripsComposableElement;
import com.expedia.bookings.data.sdui.trips.SDUITripsPrefetchOperation;
import com.expedia.bookings.data.sdui.trips.SDUITripsToolbar;
import com.expedia.bookings.data.sdui.trips.SDUITripsToolbarActions;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewHeader;
import com.expedia.bookings.sdui.SearchedTrip;
import com.expedia.bookings.sdui.TripsFabViewModel;
import com.expedia.bookings.sdui.TripsPrefetchItem;
import com.expedia.bookings.sdui.TripsSpacingViewModel;
import com.expedia.bookings.sdui.TripsViewItems;
import com.expedia.bookings.utils.raf.ReferFriendItem;
import com.expediagroup.egds.tokens.C18515R;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsViewItemsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\"\u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#JM\u0010.\u001a\u00020-2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00105R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00106R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00107R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00108R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00109R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010:¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsViewItemsFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsViewItemsFactory;", "Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactory;", "tripsEgcItemFactory", "Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "topNavFactory", "Lcom/expedia/bookings/sdui/factory/TripsFabViewModelFactory;", "fabViewModelFactory", "Lcom/expedia/bookings/sdui/factory/TripsInlineNotificationBannerFactory;", "notificationFactory", "Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;", "rafBannerDelegate", "Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;", "tripPlanningEGCItemFactory", "Lcom/expedia/bookings/sdui/TripsPrefetchItem;", "prefetchItem", "Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;", "viewHeadingFactory", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "tripsSnackbarViewModelFactory", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "tripsActionFactory", "Lxv3/o0;", "ioScope", "<init>", "(Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactory;Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;Lcom/expedia/bookings/sdui/factory/TripsFabViewModelFactory;Lcom/expedia/bookings/sdui/factory/TripsInlineNotificationBannerFactory;Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;Lcom/expedia/bookings/sdui/TripsPrefetchItem;Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;Lxv3/o0;)V", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "tripsView", "", "Lj23/d;", "items", "", "isTripsListingPage", "", "addViewHeading", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Ljava/util/List;Z)V", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "fallbackNavIcon", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;", "inlineNotification", "Lcom/expedia/bookings/utils/raf/ReferFriendItem;", "inlineNotificationRafBanner", "", "Lcom/expedia/bookings/sdui/SearchedTrip;", "searchedTrips", "Lcom/expedia/bookings/sdui/TripsViewItems;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/sdui/SDUIInlineNotification;Lcom/expedia/bookings/utils/raf/ReferFriendItem;Ljava/util/List;Z)Lcom/expedia/bookings/sdui/TripsViewItems;", "Lcom/expedia/bookings/sdui/factory/TripsEGCItemFactory;", "Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "Lcom/expedia/bookings/sdui/factory/TripsFabViewModelFactory;", "Lcom/expedia/bookings/sdui/factory/TripsInlineNotificationBannerFactory;", "Lcom/expedia/bookings/sdui/factory/TripsRafBannerDelegate;", "Lcom/expedia/bookings/sdui/factory/TripPlanningEGCItemFactory;", "Lcom/expedia/bookings/sdui/TripsPrefetchItem;", "Lcom/expedia/bookings/sdui/factory/TripsViewHeadingFactory;", "Lcom/expedia/bookings/androidcommon/trips/TripsSnackbarViewModelFactory;", "Lcom/expedia/bookings/androidcommon/navigation/TripsActionFactory;", "Lxv3/o0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsViewItemsFactoryImpl implements TripsViewItemsFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripsFabViewModelFactory fabViewModelFactory;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    @NotNull
    private final TripsInlineNotificationBannerFactory notificationFactory;

    @NotNull
    private final TripsPrefetchItem prefetchItem;

    @NotNull
    private final TripsRafBannerDelegate rafBannerDelegate;

    @NotNull
    private final TripsTopNavFactory topNavFactory;

    @NotNull
    private final TripPlanningEGCItemFactory tripPlanningEGCItemFactory;

    @NotNull
    private final TripsActionFactory tripsActionFactory;

    @NotNull
    private final TripsEGCItemFactory tripsEgcItemFactory;

    @NotNull
    private final TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory;

    @NotNull
    private final TripsViewHeadingFactory viewHeadingFactory;

    public TripsViewItemsFactoryImpl(@NotNull TripsEGCItemFactory tripsEgcItemFactory, @NotNull TripsTopNavFactory topNavFactory, @NotNull TripsFabViewModelFactory fabViewModelFactory, @NotNull TripsInlineNotificationBannerFactory notificationFactory, @NotNull TripsRafBannerDelegate rafBannerDelegate, @NotNull TripPlanningEGCItemFactory tripPlanningEGCItemFactory, @NotNull TripsPrefetchItem prefetchItem, @NotNull TripsViewHeadingFactory viewHeadingFactory, @NotNull TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, @NotNull TripsActionFactory tripsActionFactory, @NotNull InterfaceC84103o0 ioScope) {
        Intrinsics.checkNotNullParameter(tripsEgcItemFactory, "tripsEgcItemFactory");
        Intrinsics.checkNotNullParameter(topNavFactory, "topNavFactory");
        Intrinsics.checkNotNullParameter(fabViewModelFactory, "fabViewModelFactory");
        Intrinsics.checkNotNullParameter(notificationFactory, "notificationFactory");
        Intrinsics.checkNotNullParameter(rafBannerDelegate, "rafBannerDelegate");
        Intrinsics.checkNotNullParameter(tripPlanningEGCItemFactory, "tripPlanningEGCItemFactory");
        Intrinsics.checkNotNullParameter(prefetchItem, "prefetchItem");
        Intrinsics.checkNotNullParameter(viewHeadingFactory, "viewHeadingFactory");
        Intrinsics.checkNotNullParameter(tripsSnackbarViewModelFactory, "tripsSnackbarViewModelFactory");
        Intrinsics.checkNotNullParameter(tripsActionFactory, "tripsActionFactory");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        this.tripsEgcItemFactory = tripsEgcItemFactory;
        this.topNavFactory = topNavFactory;
        this.fabViewModelFactory = fabViewModelFactory;
        this.notificationFactory = notificationFactory;
        this.rafBannerDelegate = rafBannerDelegate;
        this.tripPlanningEGCItemFactory = tripPlanningEGCItemFactory;
        this.prefetchItem = prefetchItem;
        this.viewHeadingFactory = viewHeadingFactory;
        this.tripsSnackbarViewModelFactory = tripsSnackbarViewModelFactory;
        this.tripsActionFactory = tripsActionFactory;
        this.ioScope = ioScope;
    }

    private final void addViewHeading(SDUITripsView tripsView, List<AbstractC36062d<?>> items, boolean isTripsListingPage) {
        SDUITripsViewHeader header;
        String primary;
        SDUITripsViewHeader header2;
        SDUITripsToolbar toolbar;
        SDUITripsToolbarActions actions;
        List<SDUIButton> secondaries;
        if (tripsView == null || (header = tripsView.getHeader()) == null || (primary = header.getPrimary()) == null) {
            return;
        }
        TripsViewHeadingFactory tripsViewHeadingFactory = this.viewHeadingFactory;
        SDUITripsViewHeader header3 = tripsView.getHeader();
        SDUIButton sDUIButton = null;
        String secondary = header3 != null ? header3.getSecondary() : null;
        if (isTripsListingPage && (header2 = tripsView.getHeader()) != null && (toolbar = header2.getToolbar()) != null && (actions = toolbar.getActions()) != null && (secondaries = actions.getSecondaries()) != null) {
            sDUIButton = (SDUIButton) CollectionsKt.firstOrNull(secondaries);
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "PRIMARY".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        items.add(tripsViewHeadingFactory.create(primary, secondary, sDUIButton, lowerCase));
    }

    @Override // com.expedia.bookings.sdui.factory.TripsViewItemsFactory
    @NotNull
    public TripsViewItems create(SDUITripsView tripsView, DrawableResource.ResIdHolder fallbackNavIcon, SDUIInlineNotification inlineNotification, ReferFriendItem inlineNotificationRafBanner, @NotNull List<SearchedTrip> searchedTrips, boolean isTripsListingPage) {
        List listM123527n;
        ArrayList arrayList;
        SDUIToast toast;
        List<SDUIFloatingActionButton> fab;
        List<SDUITripsSideEffect> sideEffect;
        Intrinsics.checkNotNullParameter(searchedTrips, "searchedTrips");
        InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572kCreate = this.topNavFactory.create(tripsView != null ? tripsView.getHeader() : null, fallbackNavIcon);
        if (tripsView == null || (sideEffect = tripsView.getSideEffect()) == null) {
            listM123527n = C41063f.m123527n();
        } else {
            listM123527n = new ArrayList();
            Iterator<T> it = sideEffect.iterator();
            while (it.hasNext()) {
                SDUITripsAction action = ((SDUITripsSideEffect) it.next()).getAction();
                TripsAction tripsActionCreate = action != null ? this.tripsActionFactory.create(action) : null;
                if (tripsActionCreate != null) {
                    listM123527n.add(tripsActionCreate);
                }
            }
        }
        List list = listM123527n;
        ArrayList arrayList2 = new ArrayList();
        addViewHeading(tripsView, arrayList2, isTripsListingPage);
        if (tripsView != null) {
            if (inlineNotification != null) {
                arrayList2.add(this.notificationFactory.create(inlineNotification));
            }
            List<SDUITripsComposableElement> elements = tripsView.getElements();
            TripsEGCItemFactory tripsEGCItemFactory = this.tripsEgcItemFactory;
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it4 = elements.iterator();
            while (it4.hasNext()) {
                C41068k.m123544E(arrayList3, tripsEGCItemFactory.create((SDUITripsComposableElement) it4.next()));
            }
            C41068k.m123544E(arrayList2, arrayList3);
            C41068k.m123544E(arrayList2, this.tripPlanningEGCItemFactory.create(searchedTrips, false));
            List<SDUIFloatingActionButton> fab2 = tripsView.getFab();
            if (fab2 != null && !fab2.isEmpty()) {
                arrayList2.add(new AbstractC36062d.Spacing(new TripsSpacingViewModel(C18515R.dimen.spacing__6x)));
            }
            if (inlineNotificationRafBanner != null) {
                arrayList2.add(this.rafBannerDelegate.getRAFItem(inlineNotificationRafBanner));
            }
            List<SDUITripsPrefetchOperation> prefetchOperations = tripsView.getPrefetchOperations();
            if (prefetchOperations != null) {
                Iterator<T> it5 = prefetchOperations.iterator();
                while (it5.hasNext()) {
                    C84086k.m264625d(this.ioScope, null, null, new TripsViewItemsFactoryImpl$create$1$4$1(this, (SDUITripsPrefetchOperation) it5.next(), null), 3, null);
                }
            }
        }
        if (tripsView == null || (fab = tripsView.getFab()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (SDUIFloatingActionButton sDUIFloatingActionButton : fab) {
                TripsFabViewModel tripsFabViewModelCreate = sDUIFloatingActionButton != null ? this.fabViewModelFactory.create(sDUIFloatingActionButton) : null;
                if (tripsFabViewModelCreate != null) {
                    arrayList4.add(tripsFabViewModelCreate);
                }
            }
            arrayList = arrayList4;
        }
        return new TripsViewItems(interfaceViewOnClickListenerC81572kCreate, arrayList2, arrayList, null, (tripsView == null || (toast = tripsView.getToast()) == null) ? null : this.tripsSnackbarViewModelFactory.create(toast, null, null), list, tripsView != null ? tripsView.getSurveyInputInfo() : null, tripsView != null ? tripsView.getCreationTimestamp() : null);
    }
}
