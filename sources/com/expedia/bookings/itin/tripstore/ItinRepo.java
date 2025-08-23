package com.expedia.bookings.itin.tripstore;

import androidx.view.C4103j0;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: ItinRepo.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0001\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/ItinRepo;", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifier", "Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;", "itinSyncUtil", "Lcom/expedia/bookings/itin/tripstore/TripSyncCompletionProvider;", "completionProvider", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "liveDataItin", "Lvt3/b;", "", "invalidDataSubject", "refreshItinSubject", "<init>", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;Lcom/expedia/bookings/itin/tripstore/TripSyncCompletionProvider;Landroidx/lifecycle/j0;Lvt3/b;Lvt3/b;)V", "fetchTripDetailsFromApi", "()V", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/itin/tripstore/ItinSyncUtil;", "Lcom/expedia/bookings/itin/tripstore/TripSyncCompletionProvider;", "Landroidx/lifecycle/j0;", "getLiveDataItin", "()Landroidx/lifecycle/j0;", "Lvt3/b;", "getInvalidDataSubject", "()Lvt3/b;", "getRefreshItinSubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinRepo implements ItinRepoInterface {
    public static final int $stable = 8;

    @NotNull
    private final TripSyncCompletionProvider completionProvider;

    @NotNull
    private final C78332b<Unit> invalidDataSubject;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final ItinSyncUtil itinSyncUtil;

    @NotNull
    private final C4103j0<Itin> liveDataItin;

    @NotNull
    private final C78332b<Unit> refreshItinSubject;

    public ItinRepo(@NotNull ItinIdentifier itinIdentifier, @NotNull ItinSyncUtil itinSyncUtil, @NotNull TripSyncCompletionProvider completionProvider, @NotNull C4103j0<Itin> liveDataItin, @NotNull C78332b<Unit> invalidDataSubject, @NotNull C78332b<Unit> refreshItinSubject) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(itinSyncUtil, "itinSyncUtil");
        Intrinsics.checkNotNullParameter(completionProvider, "completionProvider");
        Intrinsics.checkNotNullParameter(liveDataItin, "liveDataItin");
        Intrinsics.checkNotNullParameter(invalidDataSubject, "invalidDataSubject");
        Intrinsics.checkNotNullParameter(refreshItinSubject, "refreshItinSubject");
        this.itinIdentifier = itinIdentifier;
        this.itinSyncUtil = itinSyncUtil;
        this.completionProvider = completionProvider;
        this.liveDataItin = liveDataItin;
        this.invalidDataSubject = invalidDataSubject;
        this.refreshItinSubject = refreshItinSubject;
        Itin tripDetails = itinSyncUtil.getTripDetails(itinIdentifier);
        if (tripDetails != null) {
            getLiveDataItin().mo18675p(tripDetails);
        } else {
            fetchTripDetailsFromApi();
        }
        getRefreshItinSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.ItinRepo.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                ItinRepo.this.fetchTripDetailsFromApi();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchTripDetailsFromApi() {
        this.itinSyncUtil.refreshTripDetails(this.itinIdentifier, this.completionProvider.makeCallRefreshCompletion());
    }

    @Override // com.expedia.bookings.itin.tripstore.ItinRepoInterface
    @NotNull
    public C78332b<Unit> getInvalidDataSubject() {
        return this.invalidDataSubject;
    }

    @Override // com.expedia.bookings.itin.tripstore.ItinRepoInterface
    @NotNull
    public C4103j0<Itin> getLiveDataItin() {
        return this.liveDataItin;
    }

    @Override // com.expedia.bookings.itin.tripstore.ItinRepoInterface
    @NotNull
    public C78332b<Unit> getRefreshItinSubject() {
        return this.refreshItinSubject;
    }
}
