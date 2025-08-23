package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.androidcommon.itin.FetchTripSource;
import com.expedia.bookings.itin.tripstore.data.TripFolderAddResult;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import com.expedia.bookings.itin.tripstore.data.TripFoldersSyncResult;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80858z;
import ws3.InterfaceC80856x;

/* compiled from: ITripSyncManager.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0011J%\u0010\u0013\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012H&¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012H&¢\u0006\u0004\b\u001b\u0010\u0014J\u000f\u0010\u001c\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\bR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00020\u001e0\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "Lcom/expedia/bookings/androidcommon/itin/FetchTripSource;", "", "forceRefresh", "", "fetchTripFoldersFromApi", "(Z)V", "fetchTripFoldersFromLocalStorage", "()V", "", "tripFolderId", "Lws3/x;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "observer", "fetchTripFolderDetailsFromApi", "(Ljava/lang/String;Lws3/x;Z)V", "Lws3/z;", "(Ljava/lang/String;Z)Lws3/z;", "Lio/reactivex/rxjava3/observers/c;", "fetchTripFolderDetailsFromLocalStorage", "(Ljava/lang/String;Lio/reactivex/rxjava3/observers/c;)V", "email", "itineraryNumber", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult;", "addGuestBookedItinerary", "(Ljava/lang/String;Ljava/lang/String;Lio/reactivex/rxjava3/observers/c;)V", "shareUrl", "addSharedItinerary", "clearTripFolders", "Lvt3/b;", "Lkotlin/Pair;", "Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult;", "getTripFoldersSyncResultPairSubject", "()Lvt3/b;", "tripFoldersSyncResultPairSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ITripSyncManager extends FetchTripSource {

    /* compiled from: ITripSyncManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void fetchTripFolderDetailsFromApi$default(ITripSyncManager iTripSyncManager, String str, InterfaceC80856x interfaceC80856x, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTripFolderDetailsFromApi");
            }
            if ((i14 & 4) != 0) {
                z14 = false;
            }
            iTripSyncManager.fetchTripFolderDetailsFromApi(str, interfaceC80856x, z14);
        }

        public static /* synthetic */ AbstractC80858z fetchTripFolderDetailsFromApi$default(ITripSyncManager iTripSyncManager, String str, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTripFolderDetailsFromApi");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return iTripSyncManager.fetchTripFolderDetailsFromApi(str, z14);
        }
    }

    void addGuestBookedItinerary(@NotNull String email, @NotNull String itineraryNumber, @NotNull AbstractC35179c<TripFolderAddResult> observer);

    void addSharedItinerary(@NotNull String shareUrl, @NotNull AbstractC35179c<TripFolderAddResult> observer);

    void clearTripFolders();

    @NotNull
    AbstractC80858z<TripFolderDetailsSyncResult> fetchTripFolderDetailsFromApi(@NotNull String tripFolderId, boolean forceRefresh);

    void fetchTripFolderDetailsFromApi(@NotNull String tripFolderId, @NotNull InterfaceC80856x<TripFolderDetailsSyncResult> observer, boolean forceRefresh);

    void fetchTripFolderDetailsFromLocalStorage(@NotNull String tripFolderId, @NotNull AbstractC35179c<TripFolderDetailsSyncResult> observer);

    @Override // com.expedia.bookings.androidcommon.itin.FetchTripSource
    void fetchTripFoldersFromApi(boolean forceRefresh);

    void fetchTripFoldersFromLocalStorage();

    @NotNull
    C78332b<Pair<TripFoldersSyncResult, Boolean>> getTripFoldersSyncResultPairSubject();
}
