package com.expedia.bookings.itin.common.tripassist;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.tripstore.data.Delay;
import com.expedia.bookings.itin.tripstore.data.TripAssistance;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.data.TripNotifications;
import com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripAssistanceFolderProvider.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/tripassist/TripAssistanceFolderProvider;", "", "finder", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "dateTimeSource", "Lcom/expedia/bookings/utils/DateTimeSource;", "<init>", "(Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/utils/DateTimeSource;)V", "folderData", "Lcom/expedia/bookings/itin/common/tripassist/FolderData;", "getFolderData", "()Lcom/expedia/bookings/itin/common/tripassist/FolderData;", "isTripAssisted", "", "()Z", "delay", "Lcom/expedia/bookings/itin/tripstore/data/Delay;", "getDelay", "()Lcom/expedia/bookings/itin/tripstore/data/Delay;", "delayV2", "getDelayV2", "tripAssistance", "Lcom/expedia/bookings/itin/tripstore/data/TripAssistance;", "getTripAssistance", "()Lcom/expedia/bookings/itin/tripstore/data/TripAssistance;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripAssistanceFolderProvider {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final FindTripFolderHelper finder;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    public TripAssistanceFolderProvider(@NotNull FindTripFolderHelper finder, @NotNull ItinIdentifier itinIdentifier, @NotNull DateTimeSource dateTimeSource) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        this.finder = finder;
        this.itinIdentifier = itinIdentifier;
        this.dateTimeSource = dateTimeSource;
    }

    private final TripAssistance getTripAssistance() {
        TripFolderProduct tripFolderProductFor;
        String uniqueId = this.itinIdentifier.getUniqueId();
        if (uniqueId == null || (tripFolderProductFor = this.finder.getTripFolderProductFor(uniqueId, this.itinIdentifier.getLegNumber())) == null) {
            return null;
        }
        return tripFolderProductFor.getTripAssistance();
    }

    public final Delay getDelay() {
        TripAssistance tripAssistance = getTripAssistance();
        if (tripAssistance != null) {
            return tripAssistance.getNotifications().getDelay();
        }
        return null;
    }

    public final Delay getDelayV2() {
        TripNotifications notifications;
        TripAssistance tripAssistance = getTripAssistance();
        if (tripAssistance == null || (notifications = tripAssistance.getNotifications()) == null) {
            return null;
        }
        return notifications.getDelayV2();
    }

    public final FolderData getFolderData() {
        TripFolder tripFolderFor;
        String tripFolderIdFor = this.finder.getTripFolderIdFor(this.itinIdentifier);
        if (tripFolderIdFor == null || (tripFolderFor = this.finder.getTripFolderFor(tripFolderIdFor)) == null) {
            return null;
        }
        return new FolderData(tripFolderFor.getStartTime(), tripFolderFor.getEndTime(), TripFolderExtensionsKt.isUpcomingAndNotCancelled(tripFolderFor, this.dateTimeSource));
    }

    public final boolean isTripAssisted() {
        return getTripAssistance() != null;
    }
}
