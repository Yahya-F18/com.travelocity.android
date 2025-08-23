package com.expedia.bookings.itin.tripstore.utils;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolderOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0004\b\b\u0010\tR \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "", "", "reloadFromDisk", "()V", "", "itinNumber", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "loadTripFolderFromItinNumber", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/s0;", "", "getTripFolders", "()Law3/s0;", "tripFolders", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface TripFolderOfflineDataSource {
    @NotNull
    InterfaceC5625s0<List<TripFolder>> getTripFolders();

    Object loadTripFolderFromItinNumber(@NotNull String str, @NotNull Continuation<? super TripFolder> continuation);

    void reloadFromDisk();
}
