package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsExtensionsKt;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomainKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.it3;
import org.jetbrains.annotations.NotNull;
import s30.TripsCancelActivityAction;
import s30.TripsCancelAssuranceAction;
import s30.TripsCancelCarAction;
import s30.TripsCancelInsuranceAction;
import s30.TripsCancellationAction;
import s30.TripsDeleteTripAction;
import s30.TripsDialogButtonAction;
import s30.TripsOpenMoveTripItemDrawerAction;
import s30.TripsUnsaveItemFromTripAction;

/* compiled from: SDUITripsDialogButtonActionFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonActionFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonActionFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "emitSignalFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;)V", "Ls30/t8;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "create", "(Ls30/t8;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsDialogButtonActionFactoryImpl implements SDUITripsDialogButtonActionFactory {

    @NotNull
    private final SDUITripsEmitSignalFactory emitSignalFactory;

    public SDUITripsDialogButtonActionFactoryImpl(@NotNull SDUITripsEmitSignalFactory emitSignalFactory) {
        Intrinsics.checkNotNullParameter(emitSignalFactory, "emitSignalFactory");
        this.emitSignalFactory = emitSignalFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsDialogButtonActionFactory
    @NotNull
    public SDUITripsDialogButtonAction create(@NotNull TripsDialogButtonAction action) {
        String orderNumber;
        String penaltyAmount;
        String refundAmount;
        String filter;
        String tripViewId;
        String tripItemId;
        List listM123527n;
        Intrinsics.checkNotNullParameter(action, "action");
        SDUIAnalytics sDUIAnalytics$default = SDUIAnalyticsExtensionsKt.toSDUIAnalytics$default(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics(), null, 1, null);
        TripsCancelCarAction tripsCancelCarAction = action.getTripsCancelCarAction();
        TripsCancelInsuranceAction tripsCancelInsuranceAction = action.getTripsCancelInsuranceAction();
        TripsCancelActivityAction tripsCancelActivityAction = action.getTripsCancelActivityAction();
        TripsCancelAssuranceAction tripsCancelAssuranceAction = action.getTripsCancelAssuranceAction();
        TripsDeleteTripAction tripsDeleteTripAction = action.getTripsDeleteTripAction();
        TripsOpenMoveTripItemDrawerAction tripsOpenMoveTripItemDrawerAction = action.getTripsOpenMoveTripItemDrawerAction();
        TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripAction = action.getTripsUnsaveItemFromTripAction();
        TripsCancellationAction tripsCancellationAction = action.getTripsCancellationAction();
        if (tripsCancelCarAction != null) {
            TripsCancelCarAction.Item item = tripsCancelCarAction.getItem();
            return new SDUICancelCarAction(sDUIAnalytics$default, new SDUITripItem(item.getTripItemId(), item.getTripViewId(), item.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null), tripsCancelCarAction.m212186b());
        }
        if (tripsCancelInsuranceAction != null) {
            TripsCancelInsuranceAction.Item item2 = tripsCancelInsuranceAction.getItem();
            return new SDUICancelInsuranceAction(sDUIAnalytics$default, new SDUITripItem(item2.getTripItemId(), item2.getTripViewId(), item2.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null), tripsCancelInsuranceAction.getOrderLineNumber());
        }
        if (tripsCancelAssuranceAction != null) {
            TripsCancelAssuranceAction.Item item3 = tripsCancelAssuranceAction.getItem();
            return new SDUICancelAssuranceAction(sDUIAnalytics$default, new SDUITripItem(item3.getTripItemId(), item3.getTripViewId(), item3.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null), tripsCancelAssuranceAction.getOrderLineNumber());
        }
        if (tripsCancelActivityAction != null) {
            TripsCancelActivityAction.Item item4 = tripsCancelActivityAction.getItem();
            SDUITripItem sDUITripItem = new SDUITripItem(item4.getTripItemId(), item4.getTripViewId(), item4.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null);
            List<String> listM211648b = tripsCancelActivityAction.m211648b();
            if (listM211648b == null) {
                listM211648b = C41063f.m123527n();
            }
            return new SDUICancelActivityAction(sDUIAnalytics$default, sDUITripItem, listM211648b, tripsCancelActivityAction.getOrderNumber());
        }
        if (tripsDeleteTripAction != null) {
            return new SDUIDeleteTripAction(sDUIAnalytics$default, new SDUITripOverviewItem(tripsDeleteTripAction.getOverview().getTripViewId(), (String) null, (String) null, (List) null, 8, (DefaultConstructorMarker) null));
        }
        if (tripsOpenMoveTripItemDrawerAction != null) {
            TripsOpenMoveTripItemDrawerAction.Item item5 = tripsOpenMoveTripItemDrawerAction.getItem();
            return new SDUIOpenMoveTripItemDrawerAction(sDUIAnalytics$default, new SDUITripItem(item5.getTripItemId(), item5.getTripViewId(), item5.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null));
        }
        if (tripsUnsaveItemFromTripAction != null) {
            SDUILineOfBusinessDomain sDUILineOfBusiness = SDUILineOfBusinessDomainKt.toSDUILineOfBusiness(tripsUnsaveItemFromTripAction.getLineOfBusiness());
            String tripItemId2 = tripsUnsaveItemFromTripAction.getTripItem().getTripItemId();
            String tripViewId2 = tripsUnsaveItemFromTripAction.getTripItem().getTripViewId();
            String filter2 = tripsUnsaveItemFromTripAction.getTripItem().getFilter();
            List<TripsUnsaveItemFromTripAction.EmitSignal> listM212165b = tripsUnsaveItemFromTripAction.m212165b();
            if (listM212165b != null) {
                listM123527n = new ArrayList();
                Iterator<T> it = listM212165b.iterator();
                while (it.hasNext()) {
                    SDUITripsEmitSignal sDUITripsEmitSignalCreate = this.emitSignalFactory.create(((TripsUnsaveItemFromTripAction.EmitSignal) it.next()).getTripsEmitSignal());
                    if (sDUITripsEmitSignalCreate != null) {
                        listM123527n.add(sDUITripsEmitSignalCreate);
                    }
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            return new SDUIUnsaveTripItemAction(sDUIAnalytics$default, sDUILineOfBusiness, tripItemId2, tripViewId2, filter2, listM123527n, tripsUnsaveItemFromTripAction.getTripEntity());
        }
        if (tripsCancellationAction == null) {
            return new SDUICloseDialogAction(sDUIAnalytics$default);
        }
        it3 cancellationType = tripsCancellationAction.getCancellationType();
        TripsCancellationAction.ItemToCancel itemToCancel = tripsCancellationAction.getItemToCancel();
        String str = "";
        SDUITripItem sDUITripItem2 = new SDUITripItem((itemToCancel == null || (tripItemId = itemToCancel.getTripItemId()) == null) ? "" : tripItemId, (itemToCancel == null || (tripViewId = itemToCancel.getTripViewId()) == null) ? "" : tripViewId, (itemToCancel == null || (filter = itemToCancel.getFilter()) == null) ? "" : filter, (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null);
        TripsCancellationAction.CancellationAttributes cancellationAttributes = tripsCancellationAction.getCancellationAttributes();
        List<String> listM212797a = cancellationAttributes != null ? cancellationAttributes.m212797a() : null;
        if (cancellationAttributes == null || (orderNumber = cancellationAttributes.getOrderNumber()) == null) {
            orderNumber = "";
        }
        if (cancellationAttributes == null || (penaltyAmount = cancellationAttributes.getPenaltyAmount()) == null) {
            penaltyAmount = "";
        }
        if (cancellationAttributes != null && (refundAmount = cancellationAttributes.getRefundAmount()) != null) {
            str = refundAmount;
        }
        return new SDUITripsCancellationAction(sDUIAnalytics$default, cancellationType, sDUITripItem2, new SDUITripsCancellationAttributes(listM212797a, orderNumber, penaltyAmount, str));
    }
}
