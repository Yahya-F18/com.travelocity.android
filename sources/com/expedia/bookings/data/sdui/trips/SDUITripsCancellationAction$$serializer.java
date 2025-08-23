package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import md0.it3;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66231i2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsDialogButtonAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCancellationAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsCancellationAction$$serializer implements InterfaceC66254n0<SDUITripsCancellationAction> {

    @NotNull
    public static final SDUITripsCancellationAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsCancellationAction$$serializer sDUITripsCancellationAction$$serializer = new SDUITripsCancellationAction$$serializer();
        INSTANCE = sDUITripsCancellationAction$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsCancellationAction", sDUITripsCancellationAction$$serializer, 4);
        c66231i2.m207728p("analytics", false);
        c66231i2.m207728p("cancellationType", false);
        c66231i2.m207728p("item", false);
        c66231i2.m207728p("cancellationAttributes", false);
        descriptor = c66231i2;
    }

    private SDUITripsCancellationAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        return new InterfaceC56343d[]{SDUIAnalytics$$serializer.INSTANCE, SDUITripsCancellationAction.$childSerializers[1], SDUITripItem$$serializer.INSTANCE, SDUITripsCancellationAttributes$$serializer.INSTANCE};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsCancellationAction deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUIAnalytics sDUIAnalytics;
        it3 it3Var;
        SDUITripItem sDUITripItem;
        SDUITripsCancellationAttributes sDUITripsCancellationAttributes;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsCancellationAction.$childSerializers;
        SDUIAnalytics sDUIAnalytics2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIAnalytics sDUIAnalytics3 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, null);
            it3 it3Var2 = (it3) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            SDUITripItem sDUITripItem2 = (SDUITripItem) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, SDUITripItem$$serializer.INSTANCE, null);
            it3Var = it3Var2;
            sDUIAnalytics = sDUIAnalytics3;
            sDUITripsCancellationAttributes = (SDUITripsCancellationAttributes) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, SDUITripsCancellationAttributes$$serializer.INSTANCE, null);
            sDUITripItem = sDUITripItem2;
            i14 = 15;
        } else {
            boolean z14 = true;
            int i15 = 0;
            it3 it3Var3 = null;
            SDUITripItem sDUITripItem3 = null;
            SDUITripsCancellationAttributes sDUITripsCancellationAttributes2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    sDUIAnalytics2 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, sDUIAnalytics2);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    it3Var3 = (it3) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], it3Var3);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    sDUITripItem3 = (SDUITripItem) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, SDUITripItem$$serializer.INSTANCE, sDUITripItem3);
                    i15 |= 4;
                } else {
                    if (iMo196988E != 3) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    sDUITripsCancellationAttributes2 = (SDUITripsCancellationAttributes) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, SDUITripsCancellationAttributes$$serializer.INSTANCE, sDUITripsCancellationAttributes2);
                    i15 |= 8;
                }
            }
            i14 = i15;
            sDUIAnalytics = sDUIAnalytics2;
            it3Var = it3Var3;
            sDUITripItem = sDUITripItem3;
            sDUITripsCancellationAttributes = sDUITripsCancellationAttributes2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsCancellationAction(i14, sDUIAnalytics, it3Var, sDUITripItem, sDUITripsCancellationAttributes, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsCancellationAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsCancellationAction.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
