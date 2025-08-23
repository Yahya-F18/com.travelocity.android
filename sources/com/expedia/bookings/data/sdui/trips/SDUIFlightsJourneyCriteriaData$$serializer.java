package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIDate;
import com.expedia.bookings.data.sdui.SDUIDate$$serializer;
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
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUIFlightsJourneyCriteriaData;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIFlightsJourneyCriteriaData$$serializer implements InterfaceC66254n0<SDUIFlightsJourneyCriteriaData> {

    @NotNull
    public static final SDUIFlightsJourneyCriteriaData$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIFlightsJourneyCriteriaData$$serializer sDUIFlightsJourneyCriteriaData$$serializer = new SDUIFlightsJourneyCriteriaData$$serializer();
        INSTANCE = sDUIFlightsJourneyCriteriaData$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUIFlightsJourneyCriteriaData", sDUIFlightsJourneyCriteriaData$$serializer, 6);
        c66231i2.m207728p("origin", false);
        c66231i2.m207728p("destination", false);
        c66231i2.m207728p("arrivalDate", false);
        c66231i2.m207728p("departureDate", false);
        c66231i2.m207728p("originAirportLocationType", false);
        c66231i2.m207728p("destinationAirportLocationType", false);
        descriptor = c66231i2;
    }

    private SDUIFlightsJourneyCriteriaData$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = SDUIFlightsJourneyCriteriaData.$childSerializers;
        SDUIDate$$serializer sDUIDate$$serializer = SDUIDate$$serializer.INSTANCE;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(sDUIDate$$serializer);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(interfaceC56343dArr[4]);
        InterfaceC56343d<?> interfaceC56343dM182808u3 = C58471a.m182808u(interfaceC56343dArr[5]);
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, interfaceC56343dM182808u, sDUIDate$$serializer, interfaceC56343dM182808u2, interfaceC56343dM182808u3};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIFlightsJourneyCriteriaData deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        String str2;
        SDUIDate sDUIDate;
        SDUIDate sDUIDate2;
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum;
        SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIFlightsJourneyCriteriaData.$childSerializers;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
            SDUIDate$$serializer sDUIDate$$serializer = SDUIDate$$serializer.INSTANCE;
            SDUIDate sDUIDate3 = (SDUIDate) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, sDUIDate$$serializer, null);
            SDUIDate sDUIDate4 = (SDUIDate) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, sDUIDate$$serializer, null);
            SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum3 = (SDUIAirportLocationTypeEnum) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            sDUIAirportLocationTypeEnum2 = (SDUIAirportLocationTypeEnum) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            str = strMo196948s2;
            sDUIDate2 = sDUIDate4;
            sDUIDate = sDUIDate3;
            i14 = 63;
            sDUIAirportLocationTypeEnum = sDUIAirportLocationTypeEnum3;
            str2 = strMo196948s3;
        } else {
            boolean z14 = true;
            int i15 = 0;
            String strMo196948s4 = null;
            SDUIDate sDUIDate5 = null;
            SDUIDate sDUIDate6 = null;
            SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum4 = null;
            SDUIAirportLocationTypeEnum sDUIAirportLocationTypeEnum5 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        continue;
                    case 0:
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i15 |= 1;
                        continue;
                    case 1:
                        strMo196948s4 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
                        i15 |= 2;
                        break;
                    case 2:
                        sDUIDate5 = (SDUIDate) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIDate$$serializer.INSTANCE, sDUIDate5);
                        i15 |= 4;
                        break;
                    case 3:
                        sDUIDate6 = (SDUIDate) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, SDUIDate$$serializer.INSTANCE, sDUIDate6);
                        i15 |= 8;
                        break;
                    case 4:
                        sDUIAirportLocationTypeEnum4 = (SDUIAirportLocationTypeEnum) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], sDUIAirportLocationTypeEnum4);
                        i15 |= 16;
                        break;
                    case 5:
                        sDUIAirportLocationTypeEnum5 = (SDUIAirportLocationTypeEnum) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], sDUIAirportLocationTypeEnum5);
                        i15 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i15;
            str = strMo196948s;
            str2 = strMo196948s4;
            sDUIDate = sDUIDate5;
            sDUIDate2 = sDUIDate6;
            sDUIAirportLocationTypeEnum = sDUIAirportLocationTypeEnum4;
            sDUIAirportLocationTypeEnum2 = sDUIAirportLocationTypeEnum5;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIFlightsJourneyCriteriaData(i14, str, str2, sDUIDate, sDUIDate2, sDUIAirportLocationTypeEnum, sDUIAirportLocationTypeEnum2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIFlightsJourneyCriteriaData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIFlightsJourneyCriteriaData.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
