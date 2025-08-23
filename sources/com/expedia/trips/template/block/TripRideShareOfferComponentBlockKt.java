package com.expedia.trips.template.block;

import com.expedia.bookings.androidcommon.utils.DeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.TripsUIRideShareDeviceInfoInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripRideShareOfferComponentBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;", "Lmd0/zj4;", "toTripsUIRideShareDeviceInfoInput", "(Lcom/expedia/bookings/androidcommon/utils/DeviceInfo;)Lmd0/zj4;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripRideShareOfferComponentBlockKt {
    @NotNull
    public static final TripsUIRideShareDeviceInfoInput toTripsUIRideShareDeviceInfoInput(@NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new TripsUIRideShareDeviceInfoInput(companion.m146519c(deviceInfo.getDeviceMCC()), companion.m146519c(deviceInfo.getDeviceMNC()), companion.m146519c(deviceInfo.getDeviceCarrierName()), companion.m146519c(Boolean.valueOf(deviceInfo.isEmulator())), companion.m146519c(deviceInfo.isRooted()), deviceInfo.getDeviceTimezone());
    }
}
