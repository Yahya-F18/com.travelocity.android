package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import java.util.List;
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

/* compiled from: SDUIFlightPathMapCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightPathMapCard;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIFlightPathMapCard$$serializer implements InterfaceC66254n0<SDUIFlightPathMapCard> {

    @NotNull
    public static final SDUIFlightPathMapCard$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIFlightPathMapCard$$serializer sDUIFlightPathMapCard$$serializer = new SDUIFlightPathMapCard$$serializer();
        INSTANCE = sDUIFlightPathMapCard$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUIFlightPathMapCard", sDUIFlightPathMapCard$$serializer, 3);
        c66231i2.m207728p("impressionAnalytics", false);
        c66231i2.m207728p("paths", false);
        c66231i2.m207728p("action", false);
        descriptor = c66231i2;
    }

    private SDUIFlightPathMapCard$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUIFlightPathMapCard.$childSerializers;
        return new InterfaceC56343d[]{C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE), interfaceC56343dArr[1], C58471a.m182808u(interfaceC56343dArr[2])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIFlightPathMapCard deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        List list;
        SDUITripsAction sDUITripsAction;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIFlightPathMapCard.$childSerializers;
        SDUIImpressionAnalytics sDUIImpressionAnalytics2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIImpressionAnalytics sDUIImpressionAnalytics3 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            List list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            sDUITripsAction = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            sDUIImpressionAnalytics = sDUIImpressionAnalytics3;
            i14 = 7;
            list = list2;
        } else {
            boolean z14 = true;
            int i15 = 0;
            List list3 = null;
            SDUITripsAction sDUITripsAction2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    sDUIImpressionAnalytics2 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIImpressionAnalytics$$serializer.INSTANCE, sDUIImpressionAnalytics2);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], list3);
                    i15 |= 2;
                } else {
                    if (iMo196988E != 2) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    sDUITripsAction2 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], sDUITripsAction2);
                    i15 |= 4;
                }
            }
            i14 = i15;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
            list = list3;
            sDUITripsAction = sDUITripsAction2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIFlightPathMapCard(i14, sDUIImpressionAnalytics, list, sDUITripsAction, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIFlightPathMapCard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIFlightPathMapCard.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
