package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIContainerTheme;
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
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUISectionContainer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUISectionContainer.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUISectionContainer;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUISectionContainer$$serializer implements InterfaceC66254n0<SDUISectionContainer> {

    @NotNull
    public static final SDUISectionContainer$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUISectionContainer$$serializer sDUISectionContainer$$serializer = new SDUISectionContainer$$serializer();
        INSTANCE = sDUISectionContainer$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUISectionContainer", sDUISectionContainer$$serializer, 6);
        c66231i2.m207728p("elements", false);
        c66231i2.m207728p("heading", false);
        c66231i2.m207728p("subHeadings", false);
        c66231i2.m207728p("subTexts", false);
        c66231i2.m207728p("theme", false);
        c66231i2.m207728p("signal", true);
        descriptor = c66231i2;
    }

    private SDUISectionContainer$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUISectionContainer.$childSerializers;
        return new InterfaceC56343d[]{interfaceC56343dArr[0], C58471a.m182808u(C66302x2.f265857a), interfaceC56343dArr[2], interfaceC56343dArr[3], interfaceC56343dArr[4], C58471a.m182808u(SDUITripsSignal$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUISectionContainer deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        List list;
        String str;
        List list2;
        List list3;
        SDUIContainerTheme sDUIContainerTheme;
        SDUITripsSignal sDUITripsSignal;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUISectionContainer.$childSerializers;
        int i15 = 5;
        int i16 = 0;
        List list4 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            List list5 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            String str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, null);
            List list6 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            List list7 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            sDUIContainerTheme = (SDUIContainerTheme) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            list = list5;
            sDUITripsSignal = (SDUITripsSignal) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUITripsSignal$$serializer.INSTANCE, null);
            list3 = list7;
            i14 = 63;
            list2 = list6;
            str = str2;
        } else {
            int i17 = 1;
            int i18 = 0;
            String str3 = null;
            List list8 = null;
            List list9 = null;
            SDUIContainerTheme sDUIContainerTheme2 = null;
            SDUITripsSignal sDUITripsSignal2 = null;
            while (i17 != 0) {
                int i19 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        i16 = i19;
                        i17 = i16;
                        i15 = 5;
                    case 0:
                        list4 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i19, interfaceC56343dArr[i19], list4);
                        i18 |= 1;
                        i16 = i19;
                        i15 = 5;
                    case 1:
                        str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str3);
                        i18 |= 2;
                        i16 = i19;
                    case 2:
                        list8 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], list8);
                        i18 |= 4;
                        i16 = i19;
                    case 3:
                        list9 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, interfaceC56343dArr[3], list9);
                        i18 |= 8;
                        i16 = i19;
                    case 4:
                        sDUIContainerTheme2 = (SDUIContainerTheme) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], sDUIContainerTheme2);
                        i18 |= 16;
                        i16 = i19;
                    case 5:
                        sDUITripsSignal2 = (SDUITripsSignal) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, SDUITripsSignal$$serializer.INSTANCE, sDUITripsSignal2);
                        i18 |= 32;
                        i16 = i19;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i18;
            list = list4;
            str = str3;
            list2 = list8;
            list3 = list9;
            sDUIContainerTheme = sDUIContainerTheme2;
            sDUITripsSignal = sDUITripsSignal2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUISectionContainer(i14, list, str, list2, list3, sDUIContainerTheme, sDUITripsSignal, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUISectionContainer value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUISectionContainer.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
