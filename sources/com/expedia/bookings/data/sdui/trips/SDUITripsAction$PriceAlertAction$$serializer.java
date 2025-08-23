package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66228i;
import rw3.C66231i2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsAction.PriceAlertAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$PriceAlertAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$PriceAlertAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$PriceAlertAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsAction$PriceAlertAction$$serializer implements InterfaceC66254n0<SDUITripsAction.PriceAlertAction> {

    @NotNull
    public static final SDUITripsAction$PriceAlertAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsAction$PriceAlertAction$$serializer sDUITripsAction$PriceAlertAction$$serializer = new SDUITripsAction$PriceAlertAction$$serializer();
        INSTANCE = sDUITripsAction$PriceAlertAction$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsAction.PriceAlertAction", sDUITripsAction$PriceAlertAction$$serializer, 5);
        c66231i2.m207728p("analytics", false);
        c66231i2.m207728p("enabledForOfflineView", false);
        c66231i2.m207728p("item", false);
        c66231i2.m207728p("alertStatus", false);
        c66231i2.m207728p("emitSignals", false);
        descriptor = c66231i2;
    }

    private SDUITripsAction$PriceAlertAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsAction.PriceAlertAction.$childSerializers;
        return new InterfaceC56343d[]{SDUIAnalytics$$serializer.INSTANCE, C66228i.f265743a, SDUITripItem$$serializer.INSTANCE, interfaceC56343dArr[3], interfaceC56343dArr[4]};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsAction.PriceAlertAction deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        boolean z14;
        SDUIAnalytics sDUIAnalytics;
        SDUITripItem sDUITripItem;
        SDUITripsToggleStatus sDUITripsToggleStatus;
        List list;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsAction.PriceAlertAction.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIAnalytics sDUIAnalytics2 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
            SDUITripItem sDUITripItem2 = (SDUITripItem) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, SDUITripItem$$serializer.INSTANCE, null);
            SDUITripsToggleStatus sDUITripsToggleStatus2 = (SDUITripsToggleStatus) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            list = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            sDUIAnalytics = sDUIAnalytics2;
            sDUITripItem = sDUITripItem2;
            sDUITripsToggleStatus = sDUITripsToggleStatus2;
            i14 = 31;
            z14 = zMo196951v;
        } else {
            boolean z15 = true;
            int i15 = 0;
            SDUIAnalytics sDUIAnalytics3 = null;
            SDUITripItem sDUITripItem3 = null;
            SDUITripsToggleStatus sDUITripsToggleStatus3 = null;
            List list2 = null;
            boolean zMo196951v2 = false;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z15 = false;
                } else if (iMo196988E == 0) {
                    sDUIAnalytics3 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, sDUIAnalytics3);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    sDUITripItem3 = (SDUITripItem) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, SDUITripItem$$serializer.INSTANCE, sDUITripItem3);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    sDUITripsToggleStatus3 = (SDUITripsToggleStatus) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, interfaceC56343dArr[3], sDUITripsToggleStatus3);
                    i15 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], list2);
                    i15 |= 16;
                }
            }
            i14 = i15;
            z14 = zMo196951v2;
            sDUIAnalytics = sDUIAnalytics3;
            sDUITripItem = sDUITripItem3;
            sDUITripsToggleStatus = sDUITripsToggleStatus3;
            list = list2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsAction.PriceAlertAction(i14, sDUIAnalytics, z14, sDUITripItem, sDUITripsToggleStatus, list, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsAction.PriceAlertAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsAction.PriceAlertAction.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
