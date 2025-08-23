package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.TripFoldersResult;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import com.expedia.bookings.itin.tripstore.data.TripSyncError;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinSyncUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ:\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00110\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ:\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\fH\u0016¢\u0006\u0004\b\u001d\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/ItinSyncUtilImpl;", "Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "jsonUtil", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "tripSyncManager", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "findTripFolderHelper", "<init>", "(Lcom/expedia/bookings/androidcommon/itin/ItinSource;Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;)V", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifier", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult;", "Lkotlin/ParameterName;", "name", "result", "", "callback", "refreshTripFolder", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lkotlin/jvm/functions/Function1;)V", "syncResult", "Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "getFolderDetailsSyncObserver", "(Lkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getTripDetails", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)Lcom/expedia/bookings/itin/tripstore/data/Itin;", "refreshTripDetails", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "", "itinNotFoundErrorMessage", "Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinSyncUtilImpl implements ItinSyncUtil {
    public static final int $stable = 8;

    @NotNull
    private final FindTripFolderHelper findTripFolderHelper;

    @NotNull
    private final String itinNotFoundErrorMessage;

    @NotNull
    private final ItinSource jsonUtil;

    @NotNull
    private final ITripSyncManager tripSyncManager;

    public ItinSyncUtilImpl(@NotNull ItinSource jsonUtil, @NotNull ITripSyncManager tripSyncManager, @NotNull FindTripFolderHelper findTripFolderHelper) {
        Intrinsics.checkNotNullParameter(jsonUtil, "jsonUtil");
        Intrinsics.checkNotNullParameter(tripSyncManager, "tripSyncManager");
        Intrinsics.checkNotNullParameter(findTripFolderHelper, "findTripFolderHelper");
        this.jsonUtil = jsonUtil;
        this.tripSyncManager = tripSyncManager;
        this.findTripFolderHelper = findTripFolderHelper;
        this.itinNotFoundErrorMessage = "Itinerary not found";
    }

    private final AbstractC35179c<TripFolderDetailsSyncResult> getFolderDetailsSyncObserver(final Function1<? super TripFoldersResult, Unit> callback) {
        return new AbstractC35179c<TripFolderDetailsSyncResult>() { // from class: com.expedia.bookings.itin.tripstore.ItinSyncUtilImpl.getFolderDetailsSyncObserver.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                callback.invoke(new TripFoldersResult.Result(new TripFolderDetailsSyncResult.Error(TripSyncError.UNKNOWN_ERROR)));
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(TripFolderDetailsSyncResult syncResult) {
                Intrinsics.checkNotNullParameter(syncResult, "syncResult");
                callback.invoke(new TripFoldersResult.Result(syncResult));
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    private final void refreshTripFolder(ItinIdentifier itinIdentifier, Function1<? super TripFoldersResult, Unit> callback) {
        String tripFolderIdFor = this.findTripFolderHelper.getTripFolderIdFor(itinIdentifier);
        if (tripFolderIdFor != null) {
            this.tripSyncManager.fetchTripFolderDetailsFromApi(tripFolderIdFor, getFolderDetailsSyncObserver(callback), true);
        } else {
            callback.invoke(new TripFoldersResult.Error(this.itinNotFoundErrorMessage));
        }
    }

    @Override // com.expedia.bookings.itin.tripstore.ItinSyncUtil
    public Itin getTripDetails(@NotNull ItinIdentifier itinIdentifier) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        return this.jsonUtil.getItin(itinIdentifier.getItinId());
    }

    @Override // com.expedia.bookings.itin.tripstore.ItinSyncUtil
    public void refreshTripDetails(@NotNull ItinIdentifier itinIdentifier, @NotNull Function1<? super TripFoldersResult, Unit> callback) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(callback, "callback");
        refreshTripFolder(itinIdentifier, callback);
    }
}
