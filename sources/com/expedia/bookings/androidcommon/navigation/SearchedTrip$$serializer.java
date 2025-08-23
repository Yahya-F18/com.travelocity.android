package com.expedia.bookings.androidcommon.navigation;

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

/* compiled from: SearchedTrip.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/androidcommon/navigation/SearchedTrip.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/androidcommon/navigation/SearchedTrip;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class SearchedTrip$$serializer implements InterfaceC66254n0<SearchedTrip> {
    public static final int $stable;

    @NotNull
    public static final SearchedTrip$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SearchedTrip$$serializer searchedTrip$$serializer = new SearchedTrip$$serializer();
        INSTANCE = searchedTrip$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.androidcommon.navigation.SearchedTrip", searchedTrip$$serializer, 8);
        c66231i2.m207728p("tripName", false);
        c66231i2.m207728p("displayDateRange", false);
        c66231i2.m207728p("imageUrl", false);
        c66231i2.m207728p("imageContentDescription", false);
        c66231i2.m207728p("startDate", false);
        c66231i2.m207728p("endDate", false);
        c66231i2.m207728p("gaiaId", false);
        c66231i2.m207728p("regionType", false);
        descriptor = c66231i2;
    }

    private SearchedTrip$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), c66302x2, c66302x2, c66302x2, C58471a.m182808u(c66302x2)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SearchedTrip deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        int i15 = 7;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str9 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66302x2, null);
            String str10 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66302x2, null);
            String str11 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66302x2, null);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 4);
            String strMo196948s4 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 5);
            String strMo196948s5 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 6);
            str2 = strMo196948s2;
            str = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, c66302x2, null);
            str8 = strMo196948s5;
            str7 = strMo196948s4;
            str5 = str11;
            str6 = strMo196948s3;
            str4 = str10;
            str3 = str9;
            i14 = 255;
        } else {
            boolean z15 = true;
            int i16 = 0;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            String strMo196948s6 = null;
            String strMo196948s7 = null;
            String strMo196948s8 = null;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                    case 0:
                        z14 = true;
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i16 |= 1;
                        i15 = 7;
                    case 1:
                        z14 = true;
                        str13 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str13);
                        i16 |= 2;
                        i15 = 7;
                    case 2:
                        str14 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str14);
                        i16 |= 4;
                    case 3:
                        str15 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, str15);
                        i16 |= 8;
                    case 4:
                        strMo196948s6 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 4);
                        i16 |= 16;
                    case 5:
                        strMo196948s7 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 5);
                        i16 |= 32;
                    case 6:
                        strMo196948s8 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 6);
                        i16 |= 64;
                    case 7:
                        str12 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66302x2.f265857a, str12);
                        i16 |= 128;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i16;
            str = str12;
            str2 = strMo196948s;
            str3 = str13;
            str4 = str14;
            str5 = str15;
            str6 = strMo196948s6;
            str7 = strMo196948s7;
            str8 = strMo196948s8;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SearchedTrip(i14, str2, str3, str4, str5, str6, str7, str8, str, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SearchedTrip value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SearchedTrip.write$Self$AndroidCommon_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
