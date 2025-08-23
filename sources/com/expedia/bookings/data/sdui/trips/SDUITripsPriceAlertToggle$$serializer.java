package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import ow3.C58471a;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66231i2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsPriceAlertToggle.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsPriceAlertToggle;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsPriceAlertToggle$$serializer implements InterfaceC66254n0<SDUITripsPriceAlertToggle> {

    @NotNull
    public static final SDUITripsPriceAlertToggle$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsPriceAlertToggle$$serializer sDUITripsPriceAlertToggle$$serializer = new SDUITripsPriceAlertToggle$$serializer();
        INSTANCE = sDUITripsPriceAlertToggle$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsPriceAlertToggle", sDUITripsPriceAlertToggle$$serializer, 5);
        c66231i2.m207728p("disabledIcon", false);
        c66231i2.m207728p("enabledIcon", false);
        c66231i2.m207728p("initialStatus", false);
        c66231i2.m207728p("signal", false);
        c66231i2.m207728p("impressionAnalytics", false);
        descriptor = c66231i2;
    }

    private SDUITripsPriceAlertToggle$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsPriceAlertToggle.$childSerializers;
        SDUITripsCardIcon$$serializer sDUITripsCardIcon$$serializer = SDUITripsCardIcon$$serializer.INSTANCE;
        return new InterfaceC56343d[]{C58471a.m182808u(sDUITripsCardIcon$$serializer), C58471a.m182808u(sDUITripsCardIcon$$serializer), interfaceC56343dArr[2], C58471a.m182808u(SDUITripsSignal$$serializer.INSTANCE), C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsPriceAlertToggle deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUITripsCardIcon sDUITripsCardIcon;
        SDUITripsCardIcon sDUITripsCardIcon2;
        SDUITripsToggleStatus sDUITripsToggleStatus;
        SDUITripsSignal sDUITripsSignal;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsPriceAlertToggle.$childSerializers;
        SDUITripsCardIcon sDUITripsCardIcon3 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUITripsCardIcon$$serializer sDUITripsCardIcon$$serializer = SDUITripsCardIcon$$serializer.INSTANCE;
            SDUITripsCardIcon sDUITripsCardIcon4 = (SDUITripsCardIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, sDUITripsCardIcon$$serializer, null);
            SDUITripsCardIcon sDUITripsCardIcon5 = (SDUITripsCardIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, sDUITripsCardIcon$$serializer, null);
            sDUITripsToggleStatus = (SDUITripsToggleStatus) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            sDUITripsCardIcon2 = sDUITripsCardIcon5;
            sDUITripsSignal = (SDUITripsSignal) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUITripsSignal$$serializer.INSTANCE, null);
            sDUIImpressionAnalytics = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            i14 = 31;
            sDUITripsCardIcon = sDUITripsCardIcon4;
        } else {
            boolean z14 = true;
            int i15 = 0;
            SDUITripsCardIcon sDUITripsCardIcon6 = null;
            SDUITripsToggleStatus sDUITripsToggleStatus2 = null;
            SDUITripsSignal sDUITripsSignal2 = null;
            SDUIImpressionAnalytics sDUIImpressionAnalytics2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    sDUITripsCardIcon3 = (SDUITripsCardIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUITripsCardIcon$$serializer.INSTANCE, sDUITripsCardIcon3);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    sDUITripsCardIcon6 = (SDUITripsCardIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUITripsCardIcon$$serializer.INSTANCE, sDUITripsCardIcon6);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    sDUITripsToggleStatus2 = (SDUITripsToggleStatus) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], sDUITripsToggleStatus2);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    sDUITripsSignal2 = (SDUITripsSignal) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUITripsSignal$$serializer.INSTANCE, sDUITripsSignal2);
                    i15 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    sDUIImpressionAnalytics2 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, sDUIImpressionAnalytics2);
                    i15 |= 16;
                }
            }
            i14 = i15;
            sDUITripsCardIcon = sDUITripsCardIcon3;
            sDUITripsCardIcon2 = sDUITripsCardIcon6;
            sDUITripsToggleStatus = sDUITripsToggleStatus2;
            sDUITripsSignal = sDUITripsSignal2;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsPriceAlertToggle(i14, sDUITripsCardIcon, sDUITripsCardIcon2, sDUITripsToggleStatus, sDUITripsSignal, sDUIImpressionAnalytics, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsPriceAlertToggle value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsPriceAlertToggle.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
