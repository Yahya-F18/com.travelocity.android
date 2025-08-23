package com.expedia.bookings.itin.common;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.utils.FolderProvider;
import com.expedia.bookings.itin.tripstore.utils.TripFolderFilterUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinLaunchScreenUtil.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ItinLaunchScreenUtil;", "", "tripFolderFilterUtil", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "folderProvider", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;)V", "hasUpcomingOrCurrentItin", "", "hasUpcomingOrCurrentTripFolders", "tripFolders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinLaunchScreenUtil {
    public static final int $stable = 8;

    @NotNull
    private final FolderProvider folderProvider;

    @NotNull
    private final TripFolderFilterUtil tripFolderFilterUtil;

    public ItinLaunchScreenUtil(@NotNull TripFolderFilterUtil tripFolderFilterUtil, @NotNull FolderProvider folderProvider) {
        Intrinsics.checkNotNullParameter(tripFolderFilterUtil, "tripFolderFilterUtil");
        Intrinsics.checkNotNullParameter(folderProvider, "folderProvider");
        this.tripFolderFilterUtil = tripFolderFilterUtil;
        this.folderProvider = folderProvider;
    }

    private final boolean hasUpcomingOrCurrentTripFolders(List<TripFolder> tripFolders) {
        return !this.tripFolderFilterUtil.filterCurrentOrUpcomingTripFolders(tripFolders).isEmpty();
    }

    public final boolean hasUpcomingOrCurrentItin() {
        return hasUpcomingOrCurrentTripFolders(this.folderProvider.getTripFolders());
    }
}
