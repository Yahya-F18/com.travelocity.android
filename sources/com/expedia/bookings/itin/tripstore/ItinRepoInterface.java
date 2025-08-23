package com.expedia.bookings.itin.tripstore;

import androidx.view.C4103j0;
import com.expedia.bookings.itin.tripstore.data.Itin;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ItinRepoInterface.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getLiveDataItin", "()Landroidx/lifecycle/j0;", "liveDataItin", "Lvt3/b;", "", "getInvalidDataSubject", "()Lvt3/b;", "invalidDataSubject", "getRefreshItinSubject", "refreshItinSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinRepoInterface {
    @NotNull
    C78332b<Unit> getInvalidDataSubject();

    @NotNull
    C4103j0<Itin> getLiveDataItin();

    @NotNull
    C78332b<Unit> getRefreshItinSubject();
}
