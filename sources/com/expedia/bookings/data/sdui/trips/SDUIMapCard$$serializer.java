package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.p125lx.common.MapConstants;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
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
import rw3.C66199c0;
import rw3.C66231i2;
import rw3.C66296w0;
import rw3.InterfaceC66254n0;

/* compiled from: SDUIMapCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUIMapCard.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUIMapCard;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIMapCard$$serializer implements InterfaceC66254n0<SDUIMapCard> {

    @NotNull
    public static final SDUIMapCard$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIMapCard$$serializer sDUIMapCard$$serializer = new SDUIMapCard$$serializer();
        INSTANCE = sDUIMapCard$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUIMapCard", sDUIMapCard$$serializer, 5);
        c66231i2.m207728p(C20311h.a.f69492b, false);
        c66231i2.m207728p(C20311h.a.f69493c, false);
        c66231i2.m207728p("zoom", false);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p("impressionAnalytics", false);
        descriptor = c66231i2;
    }

    private SDUIMapCard$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(SDUIMapCard.$childSerializers[3]);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE);
        C66199c0 c66199c0 = C66199c0.f265698a;
        return new InterfaceC56343d[]{c66199c0, c66199c0, C66296w0.f265848a, interfaceC56343dM182808u, interfaceC56343dM182808u2};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIMapCard deserialize(@NotNull InterfaceC63335e decoder) {
        int iMo196924B;
        int i14;
        double d14;
        SDUITripsAction sDUITripsAction;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        double d15;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIMapCard.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            double dMo196947r = interfaceC63333cMo196933c.mo196947r(interfaceC61517f, 0);
            double dMo196947r2 = interfaceC63333cMo196933c.mo196947r(interfaceC61517f, 1);
            iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
            sDUITripsAction = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            sDUIImpressionAnalytics = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            i14 = 31;
            d14 = dMo196947r2;
            d15 = dMo196947r;
        } else {
            double dMo196947r3 = MapConstants.DEFAULT_COORDINATE;
            boolean z14 = true;
            iMo196924B = 0;
            SDUITripsAction sDUITripsAction2 = null;
            SDUIImpressionAnalytics sDUIImpressionAnalytics2 = null;
            double dMo196947r4 = 0.0d;
            int i15 = 0;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    dMo196947r4 = interfaceC63333cMo196933c.mo196947r(interfaceC61517f, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    dMo196947r3 = interfaceC63333cMo196933c.mo196947r(interfaceC61517f, 1);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    sDUITripsAction2 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], sDUITripsAction2);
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
            d14 = dMo196947r3;
            sDUITripsAction = sDUITripsAction2;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
            d15 = dMo196947r4;
        }
        int i16 = iMo196924B;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIMapCard(i14, d15, d14, i16, sDUITripsAction, sDUIImpressionAnalytics, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIMapCard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIMapCard.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
