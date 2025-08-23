package com.expedia.bookings.sdui.p087db.datasource;

import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0011\u0010\tJ1\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0012\u0010\tJ1\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0013\u0010\tJ1\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0014\u0010\tJ1\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0016\u0010\tJ1\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\r\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0017\u0010\tJ/\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00072\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H¦@¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\u001f\u0010 J8\u0010!\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b!\u0010\"J0\u0010#\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b#\u0010$J \u0010%\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b%\u0010&J \u0010'\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b'\u0010&J \u0010(\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b(\u0010&J0\u0010)\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0018H¦@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b+\u0010&J \u0010,\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b,\u0010&J \u0010.\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007H¦@¢\u0006\u0004\b.\u0010&¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "Lcom/expedia/bookings/androidcommon/Clearable;", "", "userId", "", "segments", "Law3/i;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "trips", "(Ljava/lang/String;Ljava/util/List;)Law3/i;", "filter", "filteredTrips", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "tripViewId", "tripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "tripItemId", "tripItemDetails", "manageBooking", "pricingAndRewards", "itemVoucher", "essentialInfoItemId", "itemEssentialInfo", "itemManageGuests", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "itemEmailItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", "tripsView", "", "saveTrips", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFilteredTrips", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTripItemDetails", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveManageBooking", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePricingAndRewards", "saveItemVoucher", "saveItemEmailItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveItemEssentialInfo", "saveItemManageGuests", "inviteId", "savePendingInviteInfo", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsViewOfflineDataSource extends Clearable {

    /* compiled from: TripsViewOfflineDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i itemEssentialInfo$default(TripsViewOfflineDataSource tripsViewOfflineDataSource, String str, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: itemEssentialInfo");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return tripsViewOfflineDataSource.itemEssentialInfo(str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i itemManageGuests$default(TripsViewOfflineDataSource tripsViewOfflineDataSource, String str, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: itemManageGuests");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return tripsViewOfflineDataSource.itemManageGuests(str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i itemVoucher$default(TripsViewOfflineDataSource tripsViewOfflineDataSource, String str, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: itemVoucher");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return tripsViewOfflineDataSource.itemVoucher(str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i manageBooking$default(TripsViewOfflineDataSource tripsViewOfflineDataSource, String str, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: manageBooking");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return tripsViewOfflineDataSource.manageBooking(str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i pricingAndRewards$default(TripsViewOfflineDataSource tripsViewOfflineDataSource, String str, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pricingAndRewards");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return tripsViewOfflineDataSource.pricingAndRewards(str, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InterfaceC5604i tripItemDetails$default(TripsViewOfflineDataSource tripsViewOfflineDataSource, String str, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tripItemDetails");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return tripsViewOfflineDataSource.tripItemDetails(str, list);
        }
    }

    @NotNull
    InterfaceC5604i<SDUITripsView> filteredTrips(@NotNull String userId, @NotNull String filter);

    @NotNull
    InterfaceC5604i<SDUITripsDrawer> itemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String userId);

    @NotNull
    InterfaceC5604i<SDUITripsView> itemEssentialInfo(@NotNull String essentialInfoItemId, List<String> segments);

    @NotNull
    InterfaceC5604i<SDUITripsView> itemManageGuests(@NotNull String tripViewId, List<String> segments);

    @NotNull
    InterfaceC5604i<SDUITripsView> itemVoucher(@NotNull String tripItemId, List<String> segments);

    @NotNull
    InterfaceC5604i<SDUITripsView> manageBooking(@NotNull String tripItemId, List<String> segments);

    @NotNull
    InterfaceC5604i<SDUITripsView> pricingAndRewards(@NotNull String tripItemId, List<String> segments);

    Object saveFilteredTrips(@NotNull String str, @NotNull String str2, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveItemEmailItinerary(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull SDUITripsDrawer sDUITripsDrawer, @NotNull Continuation<? super Unit> continuation);

    Object saveItemEssentialInfo(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveItemManageGuests(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveItemVoucher(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveManageBooking(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object savePendingInviteInfo(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object savePricingAndRewards(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveTripItemDetails(@NotNull String str, List<String> list, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveTripOverview(@NotNull String str, @NotNull String str2, List<String> list, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation);

    Object saveTrips(@NotNull String str, @NotNull SDUITripsView sDUITripsView, List<String> list, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    InterfaceC5604i<SDUITripsView> tripItemDetails(@NotNull String tripItemId, List<String> segments);

    @NotNull
    InterfaceC5604i<SDUITripsView> tripOverview(@NotNull String userId, @NotNull String tripViewId, List<String> segments);

    @NotNull
    InterfaceC5604i<SDUITripsView> trips(@NotNull String userId, List<String> segments);
}
