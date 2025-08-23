package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.factory.SDUIEmptyStateUIFactory;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p775yg.TripsRecentSearchesResponse;
import p775yg.TripsRecentSearchesResponseError;
import p775yg.TripsRecentSearchesResponseSuccess;

/* compiled from: SDUITripsRecentSearchesFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListFactory;", "actionListFactory", "Lcom/expedia/bookings/data/sdui/factory/SDUIEmptyStateUIFactory;", "emptyStateUIFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListFactory;Lcom/expedia/bookings/data/sdui/factory/SDUIEmptyStateUIFactory;)V", "Lyg/b0;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "createRecentSearches", "(Lyg/b0;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionListFactory;", "Lcom/expedia/bookings/data/sdui/factory/SDUIEmptyStateUIFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsRecentSearchesFactoryImpl implements SDUITripsRecentSearchesFactory {

    @NotNull
    private final SDUITripsActionListFactory actionListFactory;

    @NotNull
    private final SDUIEmptyStateUIFactory emptyStateUIFactory;

    public SDUITripsRecentSearchesFactoryImpl(@NotNull SDUITripsActionListFactory actionListFactory, @NotNull SDUIEmptyStateUIFactory emptyStateUIFactory) {
        Intrinsics.checkNotNullParameter(actionListFactory, "actionListFactory");
        Intrinsics.checkNotNullParameter(emptyStateUIFactory, "emptyStateUIFactory");
        this.actionListFactory = actionListFactory;
        this.emptyStateUIFactory = emptyStateUIFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesFactory
    @NotNull
    public SDUITripsRecentSearches createRecentSearches(@NotNull TripsRecentSearchesResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        TripsRecentSearchesResponseSuccess tripsRecentSearchesResponseSuccess = response.getTripsRecentSearchesResponseSuccess();
        TripsRecentSearchesResponseError tripsRecentSearchesResponseError = response.getTripsRecentSearchesResponseError();
        if (tripsRecentSearchesResponseSuccess == null) {
            if (tripsRecentSearchesResponseError != null) {
                return new SDUITripsRecentSearchesError(tripsRecentSearchesResponseError.getTitle(), this.emptyStateUIFactory.createEmptyState(tripsRecentSearchesResponseError.getMessage().getUiEmptyState()));
            }
            throw new IllegalArgumentException("Must be either Success or Error State");
        }
        String heading = tripsRecentSearchesResponseSuccess.getHeading();
        List<TripsRecentSearchesResponseSuccess.Element> listM268215a = tripsRecentSearchesResponseSuccess.m268215a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM268215a, 10));
        Iterator<T> it = listM268215a.iterator();
        while (it.hasNext()) {
            arrayList.add(this.actionListFactory.createActionList(((TripsRecentSearchesResponseSuccess.Element) it.next()).getTripsActionList()));
        }
        return new SDUITripsRecentSearchesSuccess(heading, arrayList, null, 4, null);
    }
}
