package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TripSyncStateModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "", "Lvt3/b;", "", "getTripFoldersOnDiskChanged", "()Lvt3/b;", "tripFoldersOnDiskChanged", "getSyncCompletedSubject", "syncCompletedSubject", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "getTripFolderDetailsFetched", "tripFolderDetailsFetched", "", "getSyncInProgressSubject", "syncInProgressSubject", "", "getTripFoldersOverviewFetched", "tripFoldersOverviewFetched", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripSyncStateModel {
    @NotNull
    C78332b<Unit> getSyncCompletedSubject();

    @NotNull
    C78332b<Boolean> getSyncInProgressSubject();

    @NotNull
    C78332b<TripFolder> getTripFolderDetailsFetched();

    @NotNull
    C78332b<Unit> getTripFoldersOnDiskChanged();

    @NotNull
    C78332b<List<TripFolder>> getTripFoldersOverviewFetched();
}
