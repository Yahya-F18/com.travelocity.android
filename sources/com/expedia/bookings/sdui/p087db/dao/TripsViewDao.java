package com.expedia.bookings.sdui.p087db.dao;

import aw3.InterfaceC5604i;
import com.expedia.bookings.sdui.p087db.dbo.FilteredTrips;
import com.expedia.bookings.sdui.p087db.dbo.ItemEmailItinerary;
import com.expedia.bookings.sdui.p087db.dbo.TripDetails;
import com.expedia.bookings.sdui.p087db.dbo.TripOverview;
import com.expedia.bookings.sdui.p087db.dbo.Trips;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewDao.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J-\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H§@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0011H§@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bH§@¢\u0006\u0004\b\u0016\u0010\u000fJ5\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0018H§@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000bH§@¢\u0006\u0004\b\u001e\u0010\u000fJ5\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00062\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H'¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\"H§@¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\"H§@¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u000bH'¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00062\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020+H§@¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u000bH§@¢\u0006\u0004\b0\u0010\u000fJ\u0010\u00101\u001a\u00020\u000bH§@¢\u0006\u0004\b1\u0010\u000f¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/dao/TripsViewDao;", "", "", "userId", "", "segments", "Law3/i;", "Lcom/expedia/bookings/sdui/db/dbo/Trips;", "tripsView", "(Ljava/lang/String;Ljava/util/List;)Law3/i;", "trips", "", "saveTrips", "(Lcom/expedia/bookings/sdui/db/dbo/Trips;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearTrips", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filter", "Lcom/expedia/bookings/sdui/db/dbo/FilteredTrips;", "filteredTrips", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "saveFilteredTrips", "(Lcom/expedia/bookings/sdui/db/dbo/FilteredTrips;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearFilteredTrips", "tripViewId", "Lcom/expedia/bookings/sdui/db/dbo/TripOverview;", "tripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "overview", "saveTripOverview", "(Lcom/expedia/bookings/sdui/db/dbo/TripOverview;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearTripOverview", "tripItemId", "", "pageName", "Lcom/expedia/bookings/sdui/db/dbo/TripDetails;", "tripItemDetails", "(Ljava/lang/String;ILjava/util/List;)Law3/i;", "details", "saveTripItemDetails", "(Lcom/expedia/bookings/sdui/db/dbo/TripDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePendingInviteInfo", "clearTripItemDetails", "()V", "Lcom/expedia/bookings/sdui/db/dbo/ItemEmailItinerary;", "itemEmailItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", "saveItemEmailItinerary", "(Lcom/expedia/bookings/sdui/db/dbo/ItemEmailItinerary;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearItemEmailItinerary", "clearTripCreation", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewDao {
    Object clearFilteredTrips(@NotNull Continuation<? super Unit> continuation);

    Object clearItemEmailItinerary(@NotNull Continuation<? super Unit> continuation);

    Object clearTripCreation(@NotNull Continuation<? super Unit> continuation);

    void clearTripItemDetails();

    Object clearTripOverview(@NotNull Continuation<? super Unit> continuation);

    Object clearTrips(@NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<FilteredTrips> filteredTrips(@NotNull String userId, @NotNull String filter);

    @NotNull
    InterfaceC5604i<ItemEmailItinerary> itemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String userId);

    Object saveFilteredTrips(@NotNull FilteredTrips filteredTrips, @NotNull Continuation<? super Unit> continuation);

    Object saveItemEmailItinerary(@NotNull ItemEmailItinerary itemEmailItinerary, @NotNull Continuation<? super Unit> continuation);

    Object savePendingInviteInfo(@NotNull TripDetails tripDetails, @NotNull Continuation<? super Unit> continuation);

    Object saveTripItemDetails(@NotNull TripDetails tripDetails, @NotNull Continuation<? super Unit> continuation);

    Object saveTripOverview(@NotNull TripOverview tripOverview, @NotNull Continuation<? super Unit> continuation);

    Object saveTrips(@NotNull Trips trips, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<TripDetails> tripItemDetails(@NotNull String tripItemId, int pageName, @NotNull List<String> segments);

    @NotNull
    InterfaceC5604i<TripOverview> tripOverview(@NotNull String userId, @NotNull String tripViewId, @NotNull List<String> segments);

    @NotNull
    InterfaceC5604i<Trips> tripsView(@NotNull String userId, @NotNull List<String> segments);
}
