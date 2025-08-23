package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import rw3.C66228i;
import rw3.C66231i2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsValidatedInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsValidatedInput$$serializer implements InterfaceC66254n0<SDUITripsValidatedInput> {

    @NotNull
    public static final SDUITripsValidatedInput$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsValidatedInput$$serializer sDUITripsValidatedInput$$serializer = new SDUITripsValidatedInput$$serializer();
        INSTANCE = sDUITripsValidatedInput$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsValidatedInput", sDUITripsValidatedInput$$serializer, 10);
        c66231i2.m207728p("egdsElementId", false);
        c66231i2.m207728p("instructions", false);
        c66231i2.m207728p(PillElement.JSON_PROPERTY_LABEL, false);
        c66231i2.m207728p("leftIcon", false);
        c66231i2.m207728p("placeholder", false);
        c66231i2.m207728p("required", false);
        c66231i2.m207728p("rightIcon", false);
        c66231i2.m207728p("inputType", false);
        c66231i2.m207728p("validations", false);
        c66231i2.m207728p("value", false);
        descriptor = c66231i2;
    }

    private SDUITripsValidatedInput$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsValidatedInput.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(c66302x2);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(c66302x2);
        SDUIIcon$$serializer sDUIIcon$$serializer = SDUIIcon$$serializer.INSTANCE;
        return new InterfaceC56343d[]{c66302x2, interfaceC56343dM182808u, interfaceC56343dM182808u2, C58471a.m182808u(sDUIIcon$$serializer), C58471a.m182808u(c66302x2), C66228i.f265743a, C58471a.m182808u(sDUIIcon$$serializer), C58471a.m182808u(interfaceC56343dArr[7]), C58471a.m182808u(interfaceC56343dArr[8]), C58471a.m182808u(c66302x2)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsValidatedInput deserialize(@NotNull InterfaceC63335e decoder) {
        boolean z14;
        List list;
        SDUITripsInputType sDUITripsInputType;
        String str;
        SDUIIcon sDUIIcon;
        SDUIIcon sDUIIcon2;
        String str2;
        String str3;
        String str4;
        int i14;
        String str5;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsValidatedInput.$childSerializers;
        int i15 = 9;
        int i16 = 8;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66302x2, null);
            String str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66302x2, null);
            SDUIIcon$$serializer sDUIIcon$$serializer = SDUIIcon$$serializer.INSTANCE;
            SDUIIcon sDUIIcon3 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, sDUIIcon$$serializer, null);
            String str8 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66302x2, null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 5);
            SDUIIcon sDUIIcon4 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, sDUIIcon$$serializer, null);
            SDUITripsInputType sDUITripsInputType2 = (SDUITripsInputType) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, interfaceC56343dArr[7], null);
            list = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, interfaceC56343dArr[8], null);
            str5 = strMo196948s;
            str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, c66302x2, null);
            sDUIIcon = sDUIIcon4;
            z14 = zMo196951v;
            sDUIIcon2 = sDUIIcon3;
            str = str8;
            str3 = str7;
            sDUITripsInputType = sDUITripsInputType2;
            i14 = 1023;
            str4 = str6;
        } else {
            int i17 = 7;
            boolean z15 = true;
            boolean zMo196951v2 = false;
            List list2 = null;
            SDUITripsInputType sDUITripsInputType3 = null;
            String str9 = null;
            SDUIIcon sDUIIcon5 = null;
            SDUIIcon sDUIIcon6 = null;
            String str10 = null;
            String str11 = null;
            String strMo196948s2 = null;
            int i18 = 0;
            String str12 = null;
            while (z15) {
                int i19 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                        break;
                    case 0:
                        strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i18 |= 1;
                        break;
                    case 1:
                        str12 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str12);
                        i18 |= 2;
                        break;
                    case 2:
                        str11 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str11);
                        i18 |= 4;
                        break;
                    case 3:
                        sDUIIcon6 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIIcon$$serializer.INSTANCE, sDUIIcon6);
                        i18 |= 8;
                        break;
                    case 4:
                        str9 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66302x2.f265857a, str9);
                        i18 |= 16;
                        break;
                    case 5:
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 5);
                        i18 |= 32;
                        break;
                    case 6:
                        sDUIIcon5 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, SDUIIcon$$serializer.INSTANCE, sDUIIcon5);
                        i18 |= 64;
                        break;
                    case 7:
                        sDUITripsInputType3 = (SDUITripsInputType) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i17, interfaceC56343dArr[i17], sDUITripsInputType3);
                        i18 |= 128;
                        i15 = 9;
                        i16 = 8;
                        continue;
                    case 8:
                        list2 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i19, interfaceC56343dArr[i19], list2);
                        i18 |= 256;
                        i16 = i19;
                        i15 = 9;
                        continue;
                    case 9:
                        str10 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66302x2.f265857a, str10);
                        i18 |= 512;
                        i16 = i19;
                        continue;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
                i15 = 9;
                i16 = 8;
                i17 = 7;
            }
            z14 = zMo196951v2;
            list = list2;
            sDUITripsInputType = sDUITripsInputType3;
            str = str9;
            sDUIIcon = sDUIIcon5;
            sDUIIcon2 = sDUIIcon6;
            str2 = str10;
            str3 = str11;
            str4 = str12;
            i14 = i18;
            str5 = strMo196948s2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsValidatedInput(i14, str5, str4, str3, sDUIIcon2, str, z14, sDUIIcon, sDUITripsInputType, list, str2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsValidatedInput value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsValidatedInput.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
