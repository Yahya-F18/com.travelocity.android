package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.helpers.FindTripFolderHelper;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderProduct;
import com.expedia.bookings.itin.tripstore.extensions.TripFolderExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GuestAndSharedHelperImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/GuestAndSharedHelperImpl;", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "findTripFolderHelper", "Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;", "<init>", "(Lcom/expedia/bookings/itin/helpers/FindTripFolderHelper;)V", "isProductGuestOrShared", "", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "checkIfProductIsGuestOrShared", "checkFolderIfGuestOrShared", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GuestAndSharedHelperImpl implements GuestAndSharedHelper {
    public static final int $stable = 8;

    @NotNull
    private final FindTripFolderHelper findTripFolderHelper;

    public GuestAndSharedHelperImpl(@NotNull FindTripFolderHelper findTripFolderHelper) {
        Intrinsics.checkNotNullParameter(findTripFolderHelper, "findTripFolderHelper");
        this.findTripFolderHelper = findTripFolderHelper;
    }

    private final boolean checkFolderIfGuestOrShared(ItinIdentifier itinIdentifier) {
        TripFolder tripFolderFor;
        Object next;
        String tripFolderIdFor = this.findTripFolderHelper.getTripFolderIdFor(itinIdentifier);
        if (tripFolderIdFor == null || (tripFolderFor = this.findTripFolderHelper.getTripFolderFor(tripFolderIdFor)) == null) {
            return false;
        }
        Iterator<T> it = tripFolderFor.getProducts().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripFolderProduct tripFolderProduct = (TripFolderProduct) next;
            if (Intrinsics.m123810e(tripFolderProduct.getSourceId().getTripId(), itinIdentifier.getItinId()) && Intrinsics.m123810e(tripFolderProduct.getSourceId().getUniqueID(), itinIdentifier.getUniqueId()) && Intrinsics.m123810e(tripFolderProduct.getSourceId().getLegNumber(), itinIdentifier.getLegNumber())) {
                break;
            }
        }
        TripFolderProduct tripFolderProduct2 = (TripFolderProduct) next;
        if (tripFolderProduct2 != null) {
            return TripFolderExtensionsKt.isGuestOrShared(tripFolderProduct2);
        }
        return false;
    }

    private final boolean checkIfProductIsGuestOrShared(ItinIdentifier itinIdentifier) {
        return checkFolderIfGuestOrShared(itinIdentifier);
    }

    @Override // com.expedia.bookings.itin.helpers.GuestAndSharedHelper
    public boolean isProductGuestOrShared(@NotNull ItinIdentifier itinIdentifier) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        return checkIfProductIsGuestOrShared(itinIdentifier);
    }
}
