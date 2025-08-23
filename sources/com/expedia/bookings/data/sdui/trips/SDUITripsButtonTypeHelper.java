package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIButtonType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripsButtonTypeHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsButtonTypeHelper;", "", "<init>", "()V", "getButtonType", "Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "typeName", "", "getButtonTypeOrDefault", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsButtonTypeHelper {

    @NotNull
    public static final SDUITripsButtonTypeHelper INSTANCE = new SDUITripsButtonTypeHelper();

    private SDUITripsButtonTypeHelper() {
    }

    public final SDUIButtonType getButtonType(@NotNull String typeName) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        switch (typeName.hashCode()) {
            case -1436260954:
                if (typeName.equals("TripsPrimaryButton")) {
                    return SDUIButtonType.PRIMARY;
                }
                return null;
            case -981390988:
                if (typeName.equals("TripsOverlayButton")) {
                    return SDUIButtonType.OVERLAY;
                }
                return null;
            case -163594472:
                if (typeName.equals("TripsSecondaryButton")) {
                    return SDUIButtonType.SECONDARY;
                }
                return null;
            case 1569555090:
                if (typeName.equals("TripsTertiaryButton")) {
                    return SDUIButtonType.TERTIARY;
                }
                return null;
            default:
                return null;
        }
    }

    @NotNull
    public final SDUIButtonType getButtonTypeOrDefault(@NotNull String typeName) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        SDUIButtonType buttonType = getButtonType(typeName);
        return buttonType == null ? SDUIButtonType.SECONDARY : buttonType;
    }
}
