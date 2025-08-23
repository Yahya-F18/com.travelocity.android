package com.expedia.p125lx.infosite.viewmodel;

import androidx.view.AbstractC4088e0;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsNavigationEventProducer;
import com.expedia.bookings.androidcommon.socialshare.GrowthShareViewModel;
import com.expedia.bookings.androidcommon.trips.SaveTripItemKt;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.trips.TripsViewDataHandler;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.extensions.SaveTripItemGraphQLExtensionsKt;
import com.expedia.p125lx.checkout.LXCreateTripExtensionsKt;
import com.expedia.p125lx.checkout.LXCreateTripViewModel;
import com.expedia.p125lx.checkout.LXWebCheckoutViewViewModel;
import com.expedia.p125lx.common.LXHelperProvider;
import com.expedia.p125lx.common.LXHelperSource;
import com.expedia.p125lx.common.LXState;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.gallery.FullScreenGalleryWidgetViewModel;
import com.expedia.p125lx.infosite.map.viewmodel.LXMapViewModelProvider;
import com.expedia.p125lx.infosite.offer.viewholder.ticket.data.TicketCheckoutInfo;
import com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel;
import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import com.google.gson.C19436n;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kb2.TripsSaveItemVM;
import ke.Image;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import sk.AndroidActivityDetailsActivityInfoQuery;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88518h;

/* compiled from: LXInfositePresenterViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010,R%\u0010/\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u000e0\u000e0-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R(\u00103\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u001c0\u001c0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R0\u00106\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u000105050-8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00109R(\u0010:\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u00102R(\u0010<\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b=\u00102R(\u0010>\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u00100\u001a\u0004\b?\u00102R(\u0010@\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u00100\u001a\u0004\bA\u00102R(\u0010C\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010B0B0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u00100\u001a\u0004\bD\u00102R(\u0010E\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u00100\u001a\u0004\bF\u00102R(\u0010G\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u00100\u001a\u0004\bH\u00102R(\u0010I\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u00100\u001a\u0004\bJ\u00102R(\u0010K\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u00100\u001a\u0004\bL\u00102R(\u0010M\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u00100\u001a\u0004\bN\u00102R(\u0010O\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u00100\u001a\u0004\bP\u00102R(\u0010Q\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\u00100\u00100-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u00100\u001a\u0004\bR\u00102R(\u0010S\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010B0B0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u00100\u001a\u0004\bT\u00102R&\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0V0U8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R(\u0010]\u001a\u0010\u0012\f\u0012\n .*\u0004\u0018\u00010\\0\\0-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u00100\u001a\u0004\b^\u00102R\u001a\u0010_\u001a\u00020B8\u0016X\u0096D¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bj\u0010e\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bo\u0010e\u001a\u0004\bp\u0010qR\u001b\u0010w\u001a\u00020s8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bt\u0010e\u001a\u0004\bu\u0010vR\u001b\u0010|\u001a\u00020x8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\by\u0010e\u001a\u0004\bz\u0010{R\u001d\u0010\u0081\u0001\u001a\u00020}8VX\u0096\u0084\u0002¢\u0006\r\n\u0004\b~\u0010e\u001a\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0082\u0001\u001a\u00020B8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010`\u001a\u0005\b\u0083\u0001\u0010b\"\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0091\u0001\u001a\u00030\u0090\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R \u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R&\u0010\u009b\u0001\u001a\u0012\u0012\u000e\u0012\f .*\u0005\u0018\u00010\u009a\u00010\u009a\u00010-8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u00100¨\u0006\u009c\u0001"}, m122960d2 = {"Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModelImpl;", "Lcom/expedia/lx/infosite/viewmodel/LXInfositePresenterViewModel;", "Lcom/expedia/lx/dependency/LXDependencySource;", "dependencySource", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "tripsViewDataHandler", "Lcom/expedia/lx/common/LXHelperSource;", "lxHelper", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "tripsNavigationEventProducer", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "tripsNavUtils", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;Lcom/expedia/lx/common/LXHelperSource;Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "Lsk/i$b;", "activityInfo", "", "updateShareViewModel", "(Lsk/i$b;)V", "Lsk/i$o0;", "data", "tripsFavoriteIconObserverEmit", "(Lsk/i$o0;)V", "setUpFullScreenMap", "()V", "handleTicketBooking", "handleSharedUiOfferBookAction", "handleCreateTripResponse", "", "bookedTripID", "showConfirmationScreen", "(Ljava/lang/String;)V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "getTripsViewDataHandler", "()Lcom/expedia/bookings/androidcommon/trips/TripsViewDataHandler;", "Lcom/expedia/lx/common/LXHelperSource;", "Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "getTripsNavigationEventProducer", "()Lcom/expedia/bookings/androidcommon/navigation/TripsNavigationEventProducer;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "Lvt3/b;", "kotlin.jvm.PlatformType", "bexActivityDetailsStream", "Lvt3/b;", "getBexActivityDetailsStream", "()Lvt3/b;", "activityTitleStream", "getActivityTitleStream", "Lkb2/s1;", "tripsFavoriteIconVisibilityObserver", "getTripsFavoriteIconVisibilityObserver", "setTripsFavoriteIconVisibilityObserver", "(Lvt3/b;)V", "showFullScreenGalleryStream", "getShowFullScreenGalleryStream", "showFullScreenMapStream", "getShowFullScreenMapStream", "showInfositeContentStream", "getShowInfositeContentStream", "checkSelectTicketVisibilityStream", "getCheckSelectTicketVisibilityStream", "", "stickySelectTicketVisibilityStream", "getStickySelectTicketVisibilityStream", "showNoInternetRetryDialogStream", "getShowNoInternetRetryDialogStream", "closeWebCheckoutViewStream", "getCloseWebCheckoutViewStream", "backClickStream", "getBackClickStream", "blankViewStream", "getBlankViewStream", "showSearchFormStream", "getShowSearchFormStream", "prepareWebCKOLoadingOverlayStream", "getPrepareWebCKOLoadingOverlayStream", "stickySelectTicketClickStream", "getStickySelectTicketClickStream", "lxToolbarCloseBtn", "getLxToolbarCloseBtn", "Landroidx/lifecycle/e0;", "Lcom/expedia/bookings/androidcommon/utils/Event;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "navigateToTrips", "Landroidx/lifecycle/e0;", "getNavigateToTrips", "()Landroidx/lifecycle/e0;", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "searchParamStream", "getSearchParamStream", "shouldShowDateRange", "Z", "getShouldShowDateRange", "()Z", "Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModelImpl;", "infositeContentViewModel$delegate", "Lkotlin/Lazy;", "getInfositeContentViewModel", "()Lcom/expedia/lx/infosite/viewmodel/LXInfositeContentWidgetViewModelImpl;", "infositeContentViewModel", "Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidgetViewModel;", "fullScreenGalleryViewModel$delegate", "getFullScreenGalleryViewModel", "()Lcom/expedia/lx/infosite/gallery/FullScreenGalleryWidgetViewModel;", "fullScreenGalleryViewModel", "Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelProvider;", "fullScreenMapViewModel$delegate", "getFullScreenMapViewModel", "()Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelProvider;", "fullScreenMapViewModel", "Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "lxCreateTripViewModel$delegate", "getLxCreateTripViewModel", "()Lcom/expedia/lx/checkout/LXCreateTripViewModel;", "lxCreateTripViewModel", "Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "webCheckoutViewModel$delegate", "getWebCheckoutViewModel", "()Lcom/expedia/lx/checkout/LXWebCheckoutViewViewModel;", "webCheckoutViewModel", "Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "shareViewModel$delegate", "getShareViewModel", "()Lcom/expedia/bookings/androidcommon/socialshare/GrowthShareViewModel;", "shareViewModel", "hasActivityOffers", "getHasActivityOffers", "setHasActivityOffers", "(Z)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/lx/common/LXState;", "lxState", "Lcom/expedia/lx/common/LXState;", "getLxState", "()Lcom/expedia/lx/common/LXState;", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "infositeTracking", "Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "getInfositeTracking", "()Lcom/expedia/lx/tracking/LXInfositeTrackingSource;", "Lcom/expedia/lx/infosite/offer/viewholder/ticket/data/TicketCheckoutInfo;", "ticketInfo", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXInfositePresenterViewModelImpl implements LXInfositePresenterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> activityTitleStream;

    @NotNull
    private final C78332b<Unit> backClickStream;

    @NotNull
    private final C78332b<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> bexActivityDetailsStream;

    @NotNull
    private final C78332b<Unit> blankViewStream;

    @NotNull
    private final C78332b<Unit> checkSelectTicketVisibilityStream;

    @NotNull
    private final C78332b<Unit> closeWebCheckoutViewStream;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final LXDependencySource dependencySource;

    /* renamed from: fullScreenGalleryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenGalleryViewModel;

    /* renamed from: fullScreenMapViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenMapViewModel;
    private boolean hasActivityOffers;

    /* renamed from: infositeContentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy infositeContentViewModel;

    @NotNull
    private final LXInfositeTrackingSource infositeTracking;

    /* renamed from: lxCreateTripViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxCreateTripViewModel;

    @NotNull
    private final LXHelperSource lxHelper;

    @NotNull
    private final LXState lxState;

    @NotNull
    private final C78332b<Boolean> lxToolbarCloseBtn;

    @NotNull
    private final AbstractC4088e0<Event<TripsAction>> navigateToTrips;

    @NotNull
    private final C78332b<Unit> prepareWebCKOLoadingOverlayStream;

    @NotNull
    private final C78332b<LXInfositeParcelableParams> searchParamStream;

    /* renamed from: shareViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shareViewModel;
    private final boolean shouldShowDateRange;

    @NotNull
    private final C78332b<Unit> showFullScreenGalleryStream;

    @NotNull
    private final C78332b<Unit> showFullScreenMapStream;

    @NotNull
    private final C78332b<Unit> showInfositeContentStream;

    @NotNull
    private final C78332b<Unit> showNoInternetRetryDialogStream;

    @NotNull
    private final C78332b<Unit> showSearchFormStream;

    @NotNull
    private final C78332b<Unit> stickySelectTicketClickStream;

    @NotNull
    private final C78332b<Boolean> stickySelectTicketVisibilityStream;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final C78332b<TicketCheckoutInfo> ticketInfo;

    @NotNull
    private C78332b<TripsSaveItemVM> tripsFavoriteIconVisibilityObserver;

    @NotNull
    private final TripsNavUtils tripsNavUtils;

    @NotNull
    private final TripsNavigationEventProducer tripsNavigationEventProducer;

    @NotNull
    private final TripsViewDataHandler tripsViewDataHandler;

    /* renamed from: webCheckoutViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy webCheckoutViewModel;

    public LXInfositePresenterViewModelImpl(@NotNull LXDependencySource dependencySource, @NotNull TripsViewDataHandler tripsViewDataHandler, @NotNull LXHelperSource lxHelper, @NotNull TripsNavigationEventProducer tripsNavigationEventProducer, @NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        Intrinsics.checkNotNullParameter(tripsViewDataHandler, "tripsViewDataHandler");
        Intrinsics.checkNotNullParameter(lxHelper, "lxHelper");
        Intrinsics.checkNotNullParameter(tripsNavigationEventProducer, "tripsNavigationEventProducer");
        Intrinsics.checkNotNullParameter(tripsNavUtils, "tripsNavUtils");
        this.dependencySource = dependencySource;
        this.tripsViewDataHandler = tripsViewDataHandler;
        this.lxHelper = lxHelper;
        this.tripsNavigationEventProducer = tripsNavigationEventProducer;
        this.tripsNavUtils = tripsNavUtils;
        C78332b<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.bexActivityDetailsStream = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.activityTitleStream = c78332bM246056c2;
        C78332b<TripsSaveItemVM> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.tripsFavoriteIconVisibilityObserver = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showFullScreenGalleryStream = c78332bM246056c4;
        C78332b<Unit> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.showFullScreenMapStream = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showInfositeContentStream = c78332bM246056c6;
        C78332b<Unit> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.checkSelectTicketVisibilityStream = c78332bM246056c7;
        C78332b<Boolean> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.stickySelectTicketVisibilityStream = c78332bM246056c8;
        C78332b<Unit> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.showNoInternetRetryDialogStream = c78332bM246056c9;
        C78332b<Unit> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.closeWebCheckoutViewStream = c78332bM246056c10;
        C78332b<Unit> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.backClickStream = c78332bM246056c11;
        C78332b<Unit> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.blankViewStream = c78332bM246056c12;
        C78332b<Unit> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.showSearchFormStream = c78332bM246056c13;
        C78332b<Unit> c78332bM246056c14 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c14, "create(...)");
        this.prepareWebCKOLoadingOverlayStream = c78332bM246056c14;
        C78332b<Unit> c78332bM246056c15 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c15, "create(...)");
        this.stickySelectTicketClickStream = c78332bM246056c15;
        C78332b<Boolean> c78332bM246056c16 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c16, "create(...)");
        this.lxToolbarCloseBtn = c78332bM246056c16;
        this.navigateToTrips = getTripsNavigationEventProducer().getNavigateToTrips();
        C78332b<LXInfositeParcelableParams> c78332bM246056c17 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c17, "create(...)");
        this.searchParamStream = c78332bM246056c17;
        this.infositeContentViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenterViewModelImpl.infositeContentViewModel_delegate$lambda$0(this.f53270d);
            }
        });
        this.fullScreenGalleryViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenterViewModelImpl.fullScreenGalleryViewModel_delegate$lambda$1(this.f53271d);
            }
        });
        this.fullScreenMapViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenterViewModelImpl.fullScreenMapViewModel_delegate$lambda$2(this.f53272d);
            }
        });
        this.lxCreateTripViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenterViewModelImpl.lxCreateTripViewModel_delegate$lambda$3(this.f53273d);
            }
        });
        this.webCheckoutViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenterViewModelImpl.webCheckoutViewModel_delegate$lambda$4(this.f53274d);
            }
        });
        this.shareViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.viewmodel.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXInfositePresenterViewModelImpl.shareViewModel_delegate$lambda$5(this.f53275d);
            }
        });
        this.compositeDisposable = new C83961b();
        this.stringSource = getDependencySource().getStringSource();
        this.lxState = getDependencySource().getLxState();
        this.infositeTracking = getDependencySource().getLxInfositeTracking();
        this.ticketInfo = getInfositeContentViewModel().getOffersWidgetViewModel().getTicketInfoForCheckout();
        getCompositeDisposable().mo25118a(c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo) {
                final AndroidActivityDetailsActivityInfoQuery.SaveItem saveItem;
                LXInfositePresenterViewModelImpl.this.setHasActivityOffers(!activityInfo.m215490h().isEmpty());
                LXInfositePresenterViewModelImpl.this.getActivityTitleStream().onNext(activityInfo.getPresentation().getTitle());
                AndroidActivityDetailsActivityInfoQuery.NavigationBar navigationBar = activityInfo.getNavigationBar();
                if (navigationBar != null && (saveItem = navigationBar.getSaveItem()) != null) {
                    final LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl = LXInfositePresenterViewModelImpl.this;
                    InterfaceC83962c interfaceC83962cSubscribe = lXInfositePresenterViewModelImpl.getDependencySource().getUserLoginStateChangeListener().getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl$1$1$1
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean bool) {
                            Intrinsics.checkNotNullParameter(bool, "<unused var>");
                            lXInfositePresenterViewModelImpl.tripsFavoriteIconObserverEmit(saveItem);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                    DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, lXInfositePresenterViewModelImpl.getCompositeDisposable());
                    lXInfositePresenterViewModelImpl.tripsFavoriteIconObserverEmit(saveItem);
                }
                LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getBexActivityDetailsStream().onNext(activityInfo);
                LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getLxDetailsManager().getRedemptionLocationsStream().onNext(activityInfo.getLocation().m215574b());
                LXInfositePresenterViewModelImpl.this.getShowInfositeContentStream().onNext(Unit.f159932a);
                LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl2 = LXInfositePresenterViewModelImpl.this;
                Intrinsics.m123812g(activityInfo);
                lXInfositePresenterViewModelImpl2.updateShareViewModel(activityInfo);
                LXInfositePresenterViewModelImpl.this.getFullScreenGalleryViewModel().getTitleStream().onNext(activityInfo.getPresentation().getTitle());
                List<AndroidActivityDetailsActivityInfoQuery.Availability> listM215484b = activityInfo.m215484b();
                LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl3 = LXInfositePresenterViewModelImpl.this;
                lXInfositePresenterViewModelImpl3.getFullScreenGalleryViewModel().getSubTitleStream().onNext(lXInfositePresenterViewModelImpl3.lxHelper.getToolbarSearchDateText(lXInfositePresenterViewModelImpl3.getStringSource(), new LocalDate(((AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123361v0(listM215484b)).getDate().getIsoFormat()), new LocalDate(((AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123304G0(listM215484b)).getDate().getIsoFormat()), false));
            }
        }));
        setUp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullScreenGalleryWidgetViewModel fullScreenGalleryViewModel_delegate$lambda$1(LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl) {
        return new FullScreenGalleryWidgetViewModel(lXInfositePresenterViewModelImpl.getDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXMapViewModelProvider fullScreenMapViewModel_delegate$lambda$2(LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl) {
        return new LXMapViewModelProvider(lXInfositePresenterViewModelImpl.getDependencySource(), lXInfositePresenterViewModelImpl.lxHelper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXInfositeContentWidgetViewModelImpl infositeContentViewModel_delegate$lambda$0(LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl) {
        return new LXInfositeContentWidgetViewModelImpl(lXInfositePresenterViewModelImpl.getDependencySource(), lXInfositePresenterViewModelImpl.getShouldShowDateRange(), lXInfositePresenterViewModelImpl.getTripsViewDataHandler(), lXInfositePresenterViewModelImpl.getTripsNavigationEventProducer(), lXInfositePresenterViewModelImpl.getTripsNavUtils());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXCreateTripViewModel lxCreateTripViewModel_delegate$lambda$3(LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl) {
        return new LXCreateTripViewModel(lXInfositePresenterViewModelImpl.getDependencySource());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GrowthShareViewModel shareViewModel_delegate$lambda$5(LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl) {
        return lXInfositePresenterViewModelImpl.getDependencySource().getSocialSharingViewModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tripsFavoriteIconObserverEmit(AndroidActivityDetailsActivityInfoQuery.SaveItem data) {
        getTripsFavoriteIconVisibilityObserver().onNext(SaveTripItemKt.toTripsSaveItemVM$default(SaveTripItemGraphQLExtensionsKt.toSDUITripsSaveItem(data.getTripsSaveItem()), mt0.f195965g, null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateShareViewModel(AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityInfo) {
        Object next;
        Iterator<T> it = activityInfo.getGallery().m215560a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((AndroidActivityDetailsActivityInfoQuery.Media) next).getImage() != null) {
                    break;
                }
            }
        }
        AndroidActivityDetailsActivityInfoQuery.Media media = (AndroidActivityDetailsActivityInfoQuery.Media) next;
        if (media != null) {
            GrowthShareViewModel shareViewModel = getShareViewModel();
            Image image = media.getImage();
            shareViewModel.setImageUrlPath(image != null ? image.m120543g() : null);
        }
        getShareViewModel().setShareTitle(activityInfo.getPresentation().getTitle());
        GrowthShareViewModel shareViewModel2 = getShareViewModel();
        String regionName = activityInfo.getLocation().getEvent().getRegion().getRegionName();
        if (regionName == null) {
            regionName = "";
        }
        shareViewModel2.setShareMessage(regionName);
        getShareViewModel().setUrlParams(activityInfo.getPresentation().getTitle() + ";" + activityInfo.getActivity().getId());
        getShareViewModel().setMcicidParams(activityInfo.getActivity().getId() + ";LX.Infosite");
        List<AndroidActivityDetailsActivityInfoQuery.Availability> listM215484b = activityInfo.m215484b();
        getShareViewModel().getDeepLinkParams().put("startDate", ((AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123361v0(listM215484b)).getDate().getIsoFormat());
        getShareViewModel().getDeepLinkParams().put("endDate", ((AndroidActivityDetailsActivityInfoQuery.Availability) CollectionsKt.m123304G0(listM215484b)).getDate().getIsoFormat());
        Map<String, String> deepLinkParams = getShareViewModel().getDeepLinkParams();
        String regionName2 = activityInfo.getLocation().getEvent().getRegion().getRegionName();
        deepLinkParams.put("location", regionName2 != null ? regionName2 : "");
        getShareViewModel().getDeepLinkParams().put("regionId", activityInfo.getLocation().getEvent().getRegion().getRegionId());
        getShareViewModel().setPropertyId(activityInfo.getActivity().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXWebCheckoutViewViewModel webCheckoutViewModel_delegate$lambda$4(LXInfositePresenterViewModelImpl lXInfositePresenterViewModelImpl) {
        LXWebCheckoutViewViewModel lXWebCheckoutViewViewModel = new LXWebCheckoutViewViewModel(lXInfositePresenterViewModelImpl.getDependencySource(), lXInfositePresenterViewModelImpl.getLxCreateTripViewModel());
        lXWebCheckoutViewViewModel.setup();
        return lXWebCheckoutViewViewModel;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void cleanUp() {
        LXInfositePresenterViewModel.DefaultImpls.cleanUp(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<String> getActivityTitleStream() {
        return this.activityTitleStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getBackClickStream() {
        return this.backClickStream;
    }

    @NotNull
    public final C78332b<AndroidActivityDetailsActivityInfoQuery.ActivityInfo> getBexActivityDetailsStream() {
        return this.bexActivityDetailsStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getBlankViewStream() {
        return this.blankViewStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getCheckSelectTicketVisibilityStream() {
        return this.checkSelectTicketVisibilityStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public String getClearWebUrl() {
        return LXInfositePresenterViewModel.DefaultImpls.getClearWebUrl(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getCloseWebCheckoutViewStream() {
        return this.closeWebCheckoutViewStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXDependencySource getDependencySource() {
        return this.dependencySource;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public FullScreenGalleryWidgetViewModel getFullScreenGalleryViewModel() {
        return (FullScreenGalleryWidgetViewModel) this.fullScreenGalleryViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public boolean getHasActivityOffers() {
        return this.hasActivityOffers;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXInfositeTrackingSource getInfositeTracking() {
        return this.infositeTracking;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public String getLoadingCheckoutString() {
        return LXInfositePresenterViewModel.DefaultImpls.getLoadingCheckoutString(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public int getLoadingOverlayBackgroundColor() {
        return LXInfositePresenterViewModel.DefaultImpls.getLoadingOverlayBackgroundColor(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXCreateTripViewModel getLxCreateTripViewModel() {
        return (LXCreateTripViewModel) this.lxCreateTripViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXState getLxState() {
        return this.lxState;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Boolean> getLxToolbarCloseBtn() {
        return this.lxToolbarCloseBtn;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public AbstractC4088e0<Event<TripsAction>> getNavigateToTrips() {
        return this.navigateToTrips;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getPrepareWebCKOLoadingOverlayStream() {
        return this.prepareWebCKOLoadingOverlayStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<LXInfositeParcelableParams> getSearchParamStream() {
        return this.searchParamStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public GrowthShareViewModel getShareViewModel() {
        return (GrowthShareViewModel) this.shareViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public boolean getShouldShowDateRange() {
        return this.shouldShowDateRange;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getShowFullScreenGalleryStream() {
        return this.showFullScreenGalleryStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getShowFullScreenMapStream() {
        return this.showFullScreenMapStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getShowInfositeContentStream() {
        return this.showInfositeContentStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getShowNoInternetRetryDialogStream() {
        return this.showNoInternetRetryDialogStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getShowSearchFormStream() {
        return this.showSearchFormStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Unit> getStickySelectTicketClickStream() {
        return this.stickySelectTicketClickStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<Boolean> getStickySelectTicketVisibilityStream() {
        return this.stickySelectTicketVisibilityStream;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public StringSource getStringSource() {
        return this.stringSource;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public C78332b<TripsSaveItemVM> getTripsFavoriteIconVisibilityObserver() {
        return this.tripsFavoriteIconVisibilityObserver;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public TripsNavUtils getTripsNavUtils() {
        return this.tripsNavUtils;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public TripsNavigationEventProducer getTripsNavigationEventProducer() {
        return this.tripsNavigationEventProducer;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public TripsViewDataHandler getTripsViewDataHandler() {
        return this.tripsViewDataHandler;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public int getWebCKOLoadingOverlayBackgroundColor() {
        return LXInfositePresenterViewModel.DefaultImpls.getWebCKOLoadingOverlayBackgroundColor(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXWebCheckoutViewViewModel getWebCheckoutViewModel() {
        return (LXWebCheckoutViewViewModel) this.webCheckoutViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void handleCreateTripResponse() {
        AbstractC80849q<R> abstractC80849qWithLatestFrom = getWebCheckoutViewModel().getLxCreateTripViewModel().getCreateTripIdStream().withLatestFrom(this.ticketInfo, this.bexActivityDetailsStream, new InterfaceC88518h<String, T1, T2, R>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl$handleCreateTripResponse$$inlined$withLatestFrom$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // zs3.InterfaceC88518h
            public final R apply(String t14, T1 t15, T2 t24) {
                Intrinsics.checkNotNullExpressionValue(t14, "t");
                Intrinsics.checkNotNullExpressionValue(t15, "t1");
                Intrinsics.checkNotNullExpressionValue(t24, "t2");
                return (R) new Pair((TicketCheckoutInfo) t15, (AndroidActivityDetailsActivityInfoQuery.ActivityInfo) t24);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qWithLatestFrom, "withLatestFrom(o1, o2, F…iner.invoke(t, t1, t2) })");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849qWithLatestFrom.subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl.handleCreateTripResponse.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<TicketCheckoutInfo, AndroidActivityDetailsActivityInfoQuery.ActivityInfo> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getLxDetailsManager().getCreateTripLoadingVisibilityStream().onNext(Boolean.FALSE);
                LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getLxDetailsManager().getShowWebCheckoutView().onNext(Unit.f159932a);
                LXInfositePresenterViewModelImpl.this.getDependencySource().getLxInfositeTracking().trackLXCheckoutStarted(it.m122971f().getLocation().getEvent().getRegion().getRegionName(), it.m122970e().getTotalPrice().getLeadPrice(), it.m122970e().getSelectedOffer().getAvailableTime().getFormatted(), it.m122970e().getTotalSelectedTicketCount(), it.m122971f().getPresentation().getTitle(), it.m122971f().getLocation().getEvent().getRegion().getRegionId(), it.m122971f().getActivity().getId());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void handleSharedUiOfferBookAction() {
        InterfaceC83962c interfaceC83962cSubscribe = getInfositeContentViewModel().getPrepareCreateTripResponseStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl.handleSharedUiOfferBookAction.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                if (str == null || StringsKt.m130339n0(str)) {
                    return;
                }
                LXInfositePresenterViewModelImpl.this.getLxCreateTripViewModel().getCreateTripObjectStream().onNext(new C19436n().m53979a(str).m53956k());
                C78332b<Unit> prepareWebCKOLoadingOverlayStream = LXInfositePresenterViewModelImpl.this.getPrepareWebCKOLoadingOverlayStream();
                Unit unit = Unit.f159932a;
                prepareWebCKOLoadingOverlayStream.onNext(unit);
                LXInfositePresenterViewModelImpl.this.getWebCheckoutViewModel().doCreateTrip();
                LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getLxDetailsManager().getCreateTripLoadingVisibilityStream().onNext(Boolean.FALSE);
                LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getLxDetailsManager().getShowWebCheckoutView().onNext(unit);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void handleTicketBooking() {
        AbstractC80849q<R> abstractC80849qWithLatestFrom = this.ticketInfo.withLatestFrom(this.bexActivityDetailsStream, new InterfaceC88513c<TicketCheckoutInfo, AndroidActivityDetailsActivityInfoQuery.ActivityInfo, R>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl$handleTicketBooking$$inlined$withLatestFrom$1
            @Override // zs3.InterfaceC88513c
            public final R apply(TicketCheckoutInfo t14, AndroidActivityDetailsActivityInfoQuery.ActivityInfo u14) {
                Intrinsics.checkNotNullExpressionValue(t14, "t");
                Intrinsics.checkNotNullExpressionValue(u14, "u");
                return (R) new Pair(t14, u14);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qWithLatestFrom, "withLatestFrom(other, Bi… combiner.invoke(t, u) })");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849qWithLatestFrom.subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl.handleTicketBooking.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<TicketCheckoutInfo, AndroidActivityDetailsActivityInfoQuery.ActivityInfo> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXInfositePresenterViewModelImpl.this.getLxCreateTripViewModel().getCreateTripRequestStream().onNext(LXCreateTripExtensionsKt.toCreateTripParams(it.m122971f(), LXInfositePresenterViewModelImpl.this.lxHelper, it.m122970e()));
                LXInfositePresenterViewModelImpl.this.getPrepareWebCKOLoadingOverlayStream().onNext(Unit.f159932a);
                LXInfositePresenterViewModelImpl.this.getWebCheckoutViewModel().doCreateTrip();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void setHasActivityOffers(boolean z14) {
        this.hasActivityOffers = z14;
    }

    public void setTripsFavoriteIconVisibilityObserver(@NotNull C78332b<TripsSaveItemVM> c78332b) {
        Intrinsics.checkNotNullParameter(c78332b, "<set-?>");
        this.tripsFavoriteIconVisibilityObserver = c78332b;
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void setUp() {
        LXInfositePresenterViewModel.DefaultImpls.setUp(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void setUpFullScreenMap() {
        AbstractC80849q<R> abstractC80849qWithLatestFrom = getInfositeContentViewModel().getMapClickedStream().withLatestFrom(this.bexActivityDetailsStream, new InterfaceC88513c<Unit, AndroidActivityDetailsActivityInfoQuery.ActivityInfo, R>() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl$setUpFullScreenMap$$inlined$withLatestFrom$1
            @Override // zs3.InterfaceC88513c
            public final R apply(Unit t14, AndroidActivityDetailsActivityInfoQuery.ActivityInfo u14) {
                Intrinsics.checkNotNullExpressionValue(t14, "t");
                Intrinsics.checkNotNullExpressionValue(u14, "u");
                return (R) u14;
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qWithLatestFrom, "withLatestFrom(other, Bi… combiner.invoke(t, u) })");
        InterfaceC83962c interfaceC83962cSubscribe = abstractC80849qWithLatestFrom.subscribe((InterfaceC88517g<? super R>) new InterfaceC88517g() { // from class: com.expedia.lx.infosite.viewmodel.LXInfositePresenterViewModelImpl.setUpFullScreenMap.2
            @Override // zs3.InterfaceC88517g
            public final void accept(AndroidActivityDetailsActivityInfoQuery.ActivityInfo activityDetails) {
                Intrinsics.checkNotNullParameter(activityDetails, "activityDetails");
                LXInfositePresenterViewModelImpl.this.getFullScreenMapViewModel().bindData(activityDetails.getPresentation().getTitle(), activityDetails.getLocation(), activityDetails.getOffersSummary().getLeadTicketView().getTicket(), activityDetails.getActivity().getFeatures().getVolumePricing());
                LXInfositePresenterViewModelImpl.this.getFullScreenMapViewModel().getSelectTicketClickStream().subscribe(LXInfositePresenterViewModelImpl.this.getInfositeContentViewModel().getScrollToOffersStream());
                LXInfositePresenterViewModelImpl.this.getShowFullScreenMapStream().onNext(Unit.f159932a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getCompositeDisposable());
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void setUpGalleryItem() {
        LXInfositePresenterViewModel.DefaultImpls.setUpGalleryItem(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void setUpScrollToOffersOnSelectTicketClick() {
        LXInfositePresenterViewModel.DefaultImpls.setUpScrollToOffersOnSelectTicketClick(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void setupWebCheckoutView() {
        LXInfositePresenterViewModel.DefaultImpls.setupWebCheckoutView(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public boolean shouldShowSeeTicketsCTAVariantEGTnL() {
        return LXInfositePresenterViewModel.DefaultImpls.shouldShowSeeTicketsCTAVariantEGTnL(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void showConfirmationScreen(@NotNull String bookedTripID) {
        Intrinsics.checkNotNullParameter(bookedTripID, "bookedTripID");
        if (getWebCheckoutViewModel().getWebViewConfirmationUtils().getWebConfirmationShown()) {
            return;
        }
        getWebCheckoutViewModel().getConfirmationTripIdObservable().onNext(bookedTripID);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void trackAppLXAATestInfosite() {
        LXInfositePresenterViewModel.DefaultImpls.trackAppLXAATestInfosite(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void trackLXFullScreenMapDisplayed() {
        LXInfositePresenterViewModel.DefaultImpls.trackLXFullScreenMapDisplayed(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    public void trackLinkLXMapClose() {
        LXInfositePresenterViewModel.DefaultImpls.trackLinkLXMapClose(this);
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXMapViewModelProvider getFullScreenMapViewModel() {
        return (LXMapViewModelProvider) this.fullScreenMapViewModel.getValue();
    }

    @Override // com.expedia.p125lx.infosite.viewmodel.LXInfositePresenterViewModel
    @NotNull
    public LXInfositeContentWidgetViewModelImpl getInfositeContentViewModel() {
        return (LXInfositeContentWidgetViewModelImpl) this.infositeContentViewModel.getValue();
    }

    public /* synthetic */ LXInfositePresenterViewModelImpl(LXDependencySource lXDependencySource, TripsViewDataHandler tripsViewDataHandler, LXHelperSource lXHelperSource, TripsNavigationEventProducer tripsNavigationEventProducer, TripsNavUtils tripsNavUtils, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(lXDependencySource, tripsViewDataHandler, (i14 & 4) != 0 ? new LXHelperProvider(lXDependencySource.getStringSource()) : lXHelperSource, tripsNavigationEventProducer, tripsNavUtils);
    }
}
