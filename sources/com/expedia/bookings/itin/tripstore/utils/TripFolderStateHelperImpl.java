package com.expedia.bookings.itin.tripstore.utils;

import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.launch.displaylogic.TripState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolderStateHelper.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0016\u0010\u000e\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelperImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderStateHelper;", "folderFilter", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/TripFolderFilterUtil;)V", "getTripState", "Lcom/expedia/bookings/launch/displaylogic/TripState;", "folders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "hasCurrentTripFolder", "", "hasUpcomingTripFolder", "hasPastAndNoUpcomingTripFolder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderStateHelperImpl implements TripFolderStateHelper {
    public static final int $stable = TripFolderFilterUtil.$stable;

    @NotNull
    private final TripFolderFilterUtil folderFilter;

    public TripFolderStateHelperImpl(@NotNull TripFolderFilterUtil folderFilter) {
        Intrinsics.checkNotNullParameter(folderFilter, "folderFilter");
        this.folderFilter = folderFilter;
    }

    private final boolean hasCurrentTripFolder(List<TripFolder> folders) {
        return !this.folderFilter.filterCurrentTripFolders(folders).isEmpty();
    }

    private final boolean hasPastAndNoUpcomingTripFolder(List<TripFolder> folders) {
        return (this.folderFilter.filterPastTripFolders(folders).isEmpty() || hasUpcomingTripFolder(folders)) ? false : true;
    }

    private final boolean hasUpcomingTripFolder(List<TripFolder> folders) {
        return !this.folderFilter.filterUpcomingTripFolders(folders).isEmpty();
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFolderStateHelper
    @NotNull
    public TripState getTripState(@NotNull List<TripFolder> folders) {
        Intrinsics.checkNotNullParameter(folders, "folders");
        return folders.isEmpty() ? TripState.NONE : hasCurrentTripFolder(folders) ? TripState.f48601IN : hasPastAndNoUpcomingTripFolder(folders) ? TripState.POST : hasUpcomingTripFolder(folders) ? TripState.PRE : TripState.NONE;
    }
}
