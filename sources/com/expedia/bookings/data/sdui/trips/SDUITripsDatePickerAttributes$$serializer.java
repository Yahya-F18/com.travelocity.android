package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.data.sdui.SDUIDateRange;
import com.expedia.bookings.data.sdui.SDUIDateRange$$serializer;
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
import rw3.C66296w0;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsDatePickerAttributes.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDatePickerAttributes;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsDatePickerAttributes$$serializer implements InterfaceC66254n0<SDUITripsDatePickerAttributes> {

    @NotNull
    public static final SDUITripsDatePickerAttributes$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsDatePickerAttributes$$serializer sDUITripsDatePickerAttributes$$serializer = new SDUITripsDatePickerAttributes$$serializer();
        INSTANCE = sDUITripsDatePickerAttributes$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsDatePickerAttributes", sDUITripsDatePickerAttributes$$serializer, 6);
        c66231i2.m207728p("itemDates", false);
        c66231i2.m207728p(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, false);
        c66231i2.m207728p("daysBookableInAdvance", false);
        c66231i2.m207728p("midnightBookingOffset", false);
        c66231i2.m207728p("maxDateRange", false);
        c66231i2.m207728p("minDateRange", false);
        descriptor = c66231i2;
    }

    private SDUITripsDatePickerAttributes$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(SDUIDateRange$$serializer.INSTANCE);
        C66296w0 c66296w0 = C66296w0.f265848a;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, C66302x2.f265857a, c66296w0, C58471a.m182808u(c66296w0), c66296w0, c66296w0};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsDatePickerAttributes deserialize(@NotNull InterfaceC63335e decoder) {
        int iMo196924B;
        int i14;
        int i15;
        int i16;
        SDUIDateRange sDUIDateRange;
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        int i17 = 5;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIDateRange sDUIDateRange2 = (SDUIDateRange) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIDateRange$$serializer.INSTANCE, null);
            String strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
            int iMo196924B2 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
            Integer num2 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66296w0.f265848a, null);
            int iMo196924B3 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 4);
            sDUIDateRange = sDUIDateRange2;
            iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 5);
            num = num2;
            i14 = iMo196924B3;
            i15 = iMo196924B2;
            str = strMo196948s;
            i16 = 63;
        } else {
            boolean z14 = true;
            int iMo196924B4 = 0;
            int iMo196924B5 = 0;
            int i18 = 0;
            SDUIDateRange sDUIDateRange3 = null;
            String strMo196948s2 = null;
            Integer num3 = null;
            int iMo196924B6 = 0;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i17 = 5;
                    case 0:
                        sDUIDateRange3 = (SDUIDateRange) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIDateRange$$serializer.INSTANCE, sDUIDateRange3);
                        i18 |= 1;
                        i17 = 5;
                    case 1:
                        strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
                        i18 |= 2;
                    case 2:
                        iMo196924B5 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
                        i18 |= 4;
                    case 3:
                        num3 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66296w0.f265848a, num3);
                        i18 |= 8;
                    case 4:
                        iMo196924B6 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 4);
                        i18 |= 16;
                    case 5:
                        iMo196924B4 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, i17);
                        i18 |= 32;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            iMo196924B = iMo196924B4;
            i14 = iMo196924B6;
            i15 = iMo196924B5;
            i16 = i18;
            sDUIDateRange = sDUIDateRange3;
            str = strMo196948s2;
            num = num3;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsDatePickerAttributes(i16, sDUIDateRange, str, i15, num, i14, iMo196924B, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsDatePickerAttributes value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsDatePickerAttributes.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
