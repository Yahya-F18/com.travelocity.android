package com.expedia.bookings.data.sdui;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import md0.xr3;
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

/* compiled from: SDUIJourneyCriteria.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/SDUIJourneyCriteria.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/SDUIJourneyCriteria;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIJourneyCriteria$$serializer implements InterfaceC66254n0<SDUIJourneyCriteria> {

    @NotNull
    public static final SDUIJourneyCriteria$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIJourneyCriteria$$serializer sDUIJourneyCriteria$$serializer = new SDUIJourneyCriteria$$serializer();
        INSTANCE = sDUIJourneyCriteria$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.SDUIJourneyCriteria", sDUIJourneyCriteria$$serializer, 5);
        c66231i2.m207728p("dateRange", false);
        c66231i2.m207728p("origin", false);
        c66231i2.m207728p("destination", false);
        c66231i2.m207728p("scheduleChangeStatus", false);
        c66231i2.m207728p("tripsData", false);
        descriptor = c66231i2;
    }

    private SDUIJourneyCriteria$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = SDUIJourneyCriteria.$childSerializers;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(SDUIDateRange$$serializer.INSTANCE);
        SDUIJourneyCriteriaLocation$$serializer sDUIJourneyCriteriaLocation$$serializer = SDUIJourneyCriteriaLocation$$serializer.INSTANCE;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, C58471a.m182808u(sDUIJourneyCriteriaLocation$$serializer), C58471a.m182808u(sDUIJourneyCriteriaLocation$$serializer), C58471a.m182808u(interfaceC56343dArr[3]), C58471a.m182808u(SDUIJourneyCriteriaTripsData$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIJourneyCriteria deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUIDateRange sDUIDateRange;
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation;
        SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation2;
        xr3 xr3Var;
        SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIJourneyCriteria.$childSerializers;
        SDUIDateRange sDUIDateRange2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIDateRange sDUIDateRange3 = (SDUIDateRange) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIDateRange$$serializer.INSTANCE, null);
            SDUIJourneyCriteriaLocation$$serializer sDUIJourneyCriteriaLocation$$serializer = SDUIJourneyCriteriaLocation$$serializer.INSTANCE;
            SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation3 = (SDUIJourneyCriteriaLocation) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, sDUIJourneyCriteriaLocation$$serializer, null);
            SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation4 = (SDUIJourneyCriteriaLocation) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, sDUIJourneyCriteriaLocation$$serializer, null);
            xr3Var = (xr3) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            sDUIDateRange = sDUIDateRange3;
            sDUIJourneyCriteriaTripsData = (SDUIJourneyCriteriaTripsData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIJourneyCriteriaTripsData$$serializer.INSTANCE, null);
            sDUIJourneyCriteriaLocation2 = sDUIJourneyCriteriaLocation4;
            i14 = 31;
            sDUIJourneyCriteriaLocation = sDUIJourneyCriteriaLocation3;
        } else {
            boolean z14 = true;
            int i15 = 0;
            SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation5 = null;
            SDUIJourneyCriteriaLocation sDUIJourneyCriteriaLocation6 = null;
            xr3 xr3Var2 = null;
            SDUIJourneyCriteriaTripsData sDUIJourneyCriteriaTripsData2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    sDUIDateRange2 = (SDUIDateRange) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIDateRange$$serializer.INSTANCE, sDUIDateRange2);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    sDUIJourneyCriteriaLocation5 = (SDUIJourneyCriteriaLocation) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUIJourneyCriteriaLocation$$serializer.INSTANCE, sDUIJourneyCriteriaLocation5);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    sDUIJourneyCriteriaLocation6 = (SDUIJourneyCriteriaLocation) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIJourneyCriteriaLocation$$serializer.INSTANCE, sDUIJourneyCriteriaLocation6);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    xr3Var2 = (xr3) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], xr3Var2);
                    i15 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    sDUIJourneyCriteriaTripsData2 = (SDUIJourneyCriteriaTripsData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIJourneyCriteriaTripsData$$serializer.INSTANCE, sDUIJourneyCriteriaTripsData2);
                    i15 |= 16;
                }
            }
            i14 = i15;
            sDUIDateRange = sDUIDateRange2;
            sDUIJourneyCriteriaLocation = sDUIJourneyCriteriaLocation5;
            sDUIJourneyCriteriaLocation2 = sDUIJourneyCriteriaLocation6;
            xr3Var = xr3Var2;
            sDUIJourneyCriteriaTripsData = sDUIJourneyCriteriaTripsData2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIJourneyCriteria(i14, sDUIDateRange, sDUIJourneyCriteriaLocation, sDUIJourneyCriteriaLocation2, xr3Var, sDUIJourneyCriteriaTripsData, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIJourneyCriteria value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIJourneyCriteria.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
