package com.expedia.performance;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.performance.tracker.model.ScreenId;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.ComponentReadyForInteraction;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.ViewInit;

/* compiled from: TripsPerformanceTracker.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/performance/TripsPerformanceTracker;", "", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/performance/TripsKeyComponents;", "tripsComponents", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "offlineNetworkUtil", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Ltj0/c0;Lcom/expedia/performance/TripsKeyComponents;Lcom/expedia/offline/util/OfflineNetworkUtil;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "trackManageBooking", "()V", "trackTripsList", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "track", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)V", "componentReadyForInteraction", "trackItemCancellation", "Ltj0/c0;", "Lcom/expedia/performance/TripsKeyComponents;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsPerformanceTracker {
    public static final int $stable = 8;

    @NotNull
    private final OfflineNetworkUtil offlineNetworkUtil;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final TripsKeyComponents tripsComponents;

    public TripsPerformanceTracker(@NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull TripsKeyComponents tripsComponents, @NotNull OfflineNetworkUtil offlineNetworkUtil, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(tripsComponents, "tripsComponents");
        Intrinsics.checkNotNullParameter(offlineNetworkUtil, "offlineNetworkUtil");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.rumTrackerProvider = rumTrackerProvider;
        this.tripsComponents = tripsComponents;
        this.offlineNetworkUtil = offlineNetworkUtil;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final void trackManageBooking() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.TRIP_ITEM_MANAGE_BOOKING;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.tripsComponents.getItemManageBookingComponents().getIds(), null, 8, null));
    }

    private final void trackTripsList() {
        if (TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2, false, 2, null)) {
            Map mapM123584f = OfflineNetworkUtil.isOffline$default(this.offlineNetworkUtil, TnLMVTValue.TRIPS_OFFLINE_APP_M2_TRIP_LIST, false, 2, null) ? C41076s.m123584f(TuplesKt.m122991a("offline", InterfaceC20301b.a.f69438p)) : C41077t.m123590j();
            InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
            ScreenId screenId = ScreenId.TRIPS_LIST;
            interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.tripsComponents.getTripsListComponents().getIds(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293465e, mapM123584f))));
        }
    }

    public final void componentReadyForInteraction(@NotNull TripsViewArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if ((args instanceof TripsViewArgs.Trips) && TnLEvaluator.DefaultImpls.isControl$default(this.tnLEvaluator, TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2, false, 2, null)) {
            Iterator<T> it = this.tripsComponents.getTripsListComponents().getIds().iterator();
            while (it.hasNext()) {
                this.rumTrackerProvider.trackEvent(new ComponentReadyForInteraction(ScreenId.TRIPS_LIST.getId(), (String) it.next(), 0, null, 12, null));
            }
        }
    }

    public final void track(@NotNull TripsViewArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (args instanceof TripsViewArgs.Trips) {
            trackTripsList();
        } else if (args instanceof TripsViewArgs.ManageBooking) {
            trackManageBooking();
        }
    }

    public final void trackItemCancellation() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.TRIP_ITEM_CANCEL;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.tripsComponents.getItemCancelComponents().getIds(), null, 8, null));
    }
}
