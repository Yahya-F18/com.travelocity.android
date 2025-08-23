package com.expedia.bookings.itin.scopes;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: Dependencies.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/itin/scopes/HasTripFolderSubject;", "", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "getTripFolderSubject", "()Lvt3/a;", "tripFolderSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HasTripFolderSubject {
    @NotNull
    C78331a<TripFolder> getTripFolderSubject();
}
