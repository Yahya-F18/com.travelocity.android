package com.expedia.bookings.data.sdui;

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
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUICustomerNotificationContext.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/SDUICustomerNotificationContext.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/SDUICustomerNotificationContext;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUICustomerNotificationContext$$serializer implements InterfaceC66254n0<SDUICustomerNotificationContext> {

    @NotNull
    public static final SDUICustomerNotificationContext$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUICustomerNotificationContext$$serializer sDUICustomerNotificationContext$$serializer = new SDUICustomerNotificationContext$$serializer();
        INSTANCE = sDUICustomerNotificationContext$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.SDUICustomerNotificationContext", sDUICustomerNotificationContext$$serializer, 6);
        c66231i2.m207728p("itinNumber", false);
        c66231i2.m207728p("regionId", false);
        c66231i2.m207728p("regionIds", false);
        c66231i2.m207728p("tripId", false);
        c66231i2.m207728p("tripItemId", false);
        c66231i2.m207728p("journeyCriteria", false);
        descriptor = c66231i2;
    }

    private SDUICustomerNotificationContext$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUICustomerNotificationContext.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), interfaceC56343dArr[2], C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), interfaceC56343dArr[5]};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUICustomerNotificationContext deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        String str2;
        List list;
        String str3;
        String str4;
        List list2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUICustomerNotificationContext.$childSerializers;
        int i15 = 3;
        String str5 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, c66302x2, null);
            String str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66302x2, null);
            List list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            String str8 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66302x2, null);
            String str9 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66302x2, null);
            list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            str4 = str9;
            str3 = str8;
            i14 = 63;
            list = list3;
            str2 = str7;
            str = str6;
        } else {
            boolean z14 = true;
            int i16 = 0;
            String str10 = null;
            List list4 = null;
            String str11 = null;
            String str12 = null;
            List list5 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i15 = 3;
                    case 0:
                        str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66302x2.f265857a, str5);
                        i16 |= 1;
                        i15 = 3;
                    case 1:
                        str10 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str10);
                        i16 |= 2;
                    case 2:
                        list4 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], list4);
                        i16 |= 4;
                    case 3:
                        str11 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66302x2.f265857a, str11);
                        i16 |= 8;
                    case 4:
                        str12 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66302x2.f265857a, str12);
                        i16 |= 16;
                    case 5:
                        list5 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 5, interfaceC56343dArr[5], list5);
                        i16 |= 32;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i16;
            str = str5;
            str2 = str10;
            list = list4;
            str3 = str11;
            str4 = str12;
            list2 = list5;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUICustomerNotificationContext(i14, str, str2, list, str3, str4, list2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUICustomerNotificationContext value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUICustomerNotificationContext.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
