package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import com.expedia.bookings.itin.tripstore.data.TripFolderState;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationTripObserverUtil.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/NotificationTripObserverUtil;", "", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "tripSyncManager", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "findTripFolderHelper", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;)V", "Lio/reactivex/rxjava3/observers/c;", "Lcom/expedia/bookings/itin/tripstore/utils/NotificationTripObserverUtil$Result;", "observer", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "getDisposableObserver", "(Lio/reactivex/rxjava3/observers/c;)Lio/reactivex/rxjava3/observers/c;", "", "uniqueId", "", "getFolderObserver", "(Ljava/lang/String;Lio/reactivex/rxjava3/observers/c;)V", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "Result", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationTripObserverUtil {
    public static final int $stable = 0;

    @NotNull
    private final FindTripFolderHelper findTripFolderHelper;

    @NotNull
    private final ITripSyncManager tripSyncManager;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: NotificationTripObserverUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/NotificationTripObserverUtil$Result;", "", "<init>", "(Ljava/lang/String;I)V", "VALID_NOTIFICATION", "INVALID_NOTIFICATION", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Result {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Result[] $VALUES;
        public static final Result VALID_NOTIFICATION = new Result("VALID_NOTIFICATION", 0);
        public static final Result INVALID_NOTIFICATION = new Result("INVALID_NOTIFICATION", 1);

        private static final /* synthetic */ Result[] $values() {
            return new Result[]{VALID_NOTIFICATION, INVALID_NOTIFICATION};
        }

        static {
            Result[] resultArr$values = $values();
            $VALUES = resultArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(resultArr$values);
        }

        private Result(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Result> getEntries() {
            return $ENTRIES;
        }

        public static Result valueOf(String str) {
            return (Result) Enum.valueOf(Result.class, str);
        }

        public static Result[] values() {
            return (Result[]) $VALUES.clone();
        }
    }

    public NotificationTripObserverUtil(@NotNull ITripSyncManager tripSyncManager, @NotNull FindTripFolderHelper findTripFolderHelper) {
        Intrinsics.checkNotNullParameter(tripSyncManager, "tripSyncManager");
        Intrinsics.checkNotNullParameter(findTripFolderHelper, "findTripFolderHelper");
        this.tripSyncManager = tripSyncManager;
        this.findTripFolderHelper = findTripFolderHelper;
    }

    private final AbstractC35179c<TripFolderDetailsSyncResult> getDisposableObserver(final AbstractC35179c<Result> observer) {
        return new AbstractC35179c<TripFolderDetailsSyncResult>() { // from class: com.expedia.bookings.itin.tripstore.utils.NotificationTripObserverUtil.getDisposableObserver.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                observer.onComplete();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                observer.onNext(Result.VALID_NOTIFICATION);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(TripFolderDetailsSyncResult syncResult) {
                Intrinsics.checkNotNullParameter(syncResult, "syncResult");
                if ((syncResult instanceof TripFolderDetailsSyncResult.Success) && ((TripFolderDetailsSyncResult.Success) syncResult).getFolder().getBookingStatus() == TripFolderState.BOOKED) {
                    observer.onNext(Result.VALID_NOTIFICATION);
                } else {
                    observer.onNext(Result.INVALID_NOTIFICATION);
                }
            }
        };
    }

    public final void getFolderObserver(@NotNull String uniqueId, @NotNull AbstractC35179c<Result> observer) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        String tripFolderIdFromUniqueId = this.findTripFolderHelper.getTripFolderIdFromUniqueId(uniqueId);
        if (tripFolderIdFromUniqueId != null) {
            this.tripSyncManager.fetchTripFolderDetailsFromApi(tripFolderIdFromUniqueId, getDisposableObserver(observer), true);
        }
    }
}
