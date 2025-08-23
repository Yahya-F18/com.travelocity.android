package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsPriceAlertAction;

/* compiled from: SDUITripsToggleActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToggleActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "emitSignalFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;)V", "Ls30/si;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$PriceAlertAction;", "create", "(Ls30/si;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$PriceAlertAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsToggleActionFactoryImpl implements SDUITripsToggleActionFactory {

    @NotNull
    private final SDUITripsEmitSignalFactory emitSignalFactory;

    public SDUITripsToggleActionFactoryImpl(@NotNull SDUITripsEmitSignalFactory emitSignalFactory) {
        Intrinsics.checkNotNullParameter(emitSignalFactory, "emitSignalFactory");
        this.emitSignalFactory = emitSignalFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsToggleActionFactory
    public SDUITripsAction.PriceAlertAction create(@NotNull TripsPriceAlertAction action) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(action, "action");
        SDUIAnalytics sDUIAnalytics$default = SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null);
        boolean enabledForOfflineView = action.getTripsActionFields().getEnabledForOfflineView();
        TripsPriceAlertAction.TripItem tripItem = action.getTripItem();
        SDUITripItem sDUITripItem = new SDUITripItem(tripItem.getTripItemId(), tripItem.getTripViewId(), tripItem.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null);
        SDUITripsToggleStatus sDUITripsToggleStatus = SDUITripsToggleStatusKt.toSDUITripsToggleStatus(action.getAlertStatus());
        List<TripsPriceAlertAction.EmitSignal> listM212402b = action.m212402b();
        if (listM212402b != null) {
            listM123527n = new ArrayList();
            Iterator<T> it = listM212402b.iterator();
            while (it.hasNext()) {
                SDUITripsEmitSignal sDUITripsEmitSignalCreate = this.emitSignalFactory.create(((TripsPriceAlertAction.EmitSignal) it.next()).getTripsEmitSignal());
                if (sDUITripsEmitSignalCreate != null) {
                    listM123527n.add(sDUITripsEmitSignalCreate);
                }
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new SDUITripsAction.PriceAlertAction(sDUIAnalytics$default, enabledForOfflineView, sDUITripItem, sDUITripsToggleStatus, listM123527n);
    }
}
