package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: TripSyncStateModelImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\tR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR&\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModelImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "<init>", "()V", "Lvt3/b;", "", "tripFoldersOnDiskChanged", "Lvt3/b;", "getTripFoldersOnDiskChanged", "()Lvt3/b;", "syncCompletedSubject", "getSyncCompletedSubject", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "tripFolderDetailsFetched", "getTripFolderDetailsFetched", "", "syncInProgressSubject", "getSyncInProgressSubject", "", "tripFoldersOverviewFetched", "getTripFoldersOverviewFetched", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripSyncStateModelImpl implements TripSyncStateModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> syncCompletedSubject;

    @NotNull
    private final C78332b<Boolean> syncInProgressSubject;

    @NotNull
    private final C78332b<TripFolder> tripFolderDetailsFetched;

    @NotNull
    private final C78332b<Unit> tripFoldersOnDiskChanged;

    @NotNull
    private final C78332b<List<TripFolder>> tripFoldersOverviewFetched;

    public TripSyncStateModelImpl() {
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.tripFoldersOnDiskChanged = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.syncCompletedSubject = c78332bM246056c2;
        C78332b<TripFolder> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.tripFolderDetailsFetched = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.syncInProgressSubject = c78332bM246056c4;
        C78332b<List<TripFolder>> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.tripFoldersOverviewFetched = c78332bM246056c5;
        getTripFoldersOnDiskChanged().observeOn(C76443a.m239500d()).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.TripSyncStateModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                TripSyncStateModelImpl.this.getSyncCompletedSubject().onNext(Unit.f159932a);
            }
        });
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel
    @NotNull
    public C78332b<Unit> getSyncCompletedSubject() {
        return this.syncCompletedSubject;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel
    @NotNull
    public C78332b<Boolean> getSyncInProgressSubject() {
        return this.syncInProgressSubject;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel
    @NotNull
    public C78332b<TripFolder> getTripFolderDetailsFetched() {
        return this.tripFolderDetailsFetched;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel
    @NotNull
    public C78332b<Unit> getTripFoldersOnDiskChanged() {
        return this.tripFoldersOnDiskChanged;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel
    @NotNull
    public C78332b<List<TripFolder>> getTripFoldersOverviewFetched() {
        return this.tripFoldersOverviewFetched;
    }
}
