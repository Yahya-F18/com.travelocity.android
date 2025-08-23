package com.expedia.bookings.data.pricepresentation;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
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

/* compiled from: AdditionalInformation.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/pricepresentation/AdditionalInformation.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class AdditionalInformation$$serializer implements InterfaceC66254n0<AdditionalInformation> {

    @NotNull
    public static final AdditionalInformation$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        AdditionalInformation$$serializer additionalInformation$$serializer = new AdditionalInformation$$serializer();
        INSTANCE = additionalInformation$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.pricepresentation.AdditionalInformation", additionalInformation$$serializer, 8);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p(MJExtensionShareKt.SHARE_TRIP_ICON_ID, false);
        c66231i2.m207728p(MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, false);
        c66231i2.m207728p("closeLabel", false);
        c66231i2.m207728p("secondaries", false);
        c66231i2.m207728p("enrichedSecondariesPair", true);
        c66231i2.m207728p("enrichedSecondaries", false);
        c66231i2.m207728p("analytics", false);
        descriptor = c66231i2;
    }

    private AdditionalInformation$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = AdditionalInformation.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), c66302x2, interfaceC56343dArr[4], C58471a.m182808u(interfaceC56343dArr[5]), interfaceC56343dArr[6], C58471a.m182808u(interfaceC56343dArr[7])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final AdditionalInformation deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        List list;
        List list2;
        List list3;
        List list4;
        String str;
        String str2;
        String str3;
        String str4;
        int i15;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = AdditionalInformation.$childSerializers;
        int i16 = 7;
        int i17 = 6;
        int i18 = 4;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66302x2, null);
            String str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66302x2, null);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 3);
            List list5 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            List list6 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            List list7 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 6, interfaceC56343dArr[6], null);
            list = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, interfaceC56343dArr[7], null);
            str = strMo196948s2;
            str4 = strMo196948s3;
            str3 = str6;
            i14 = 255;
            list2 = list7;
            list3 = list6;
            list4 = list5;
            str2 = str5;
        } else {
            boolean z14 = true;
            int i19 = 0;
            List list8 = null;
            List list9 = null;
            List list10 = null;
            List list11 = null;
            String str7 = null;
            String str8 = null;
            String strMo196948s4 = null;
            while (z14) {
                int i24 = i18;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i16 = 7;
                        i18 = 4;
                    case 0:
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i19 |= 1;
                        i16 = 7;
                        i17 = 6;
                        i18 = 4;
                    case 1:
                        str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str7);
                        i19 |= 2;
                        i16 = 7;
                        i17 = 6;
                        i18 = 4;
                    case 2:
                        str8 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str8);
                        i19 |= 4;
                        i16 = 7;
                        i17 = 6;
                        i18 = 4;
                    case 3:
                        i15 = i24;
                        strMo196948s4 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 3);
                        i19 |= 8;
                        i18 = i15;
                        i16 = 7;
                    case 4:
                        i15 = i24;
                        list11 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i15, interfaceC56343dArr[i24], list11);
                        i19 |= 16;
                        i18 = i15;
                        i16 = 7;
                    case 5:
                        list10 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], list10);
                        i19 |= 32;
                        i18 = i24;
                    case 6:
                        list9 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i17, interfaceC56343dArr[i17], list9);
                        i19 |= 64;
                        i18 = i24;
                    case 7:
                        list8 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i16, interfaceC56343dArr[i16], list8);
                        i19 |= 128;
                        i18 = i24;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i19;
            list = list8;
            list2 = list9;
            list3 = list10;
            list4 = list11;
            str = strMo196948s;
            str2 = str7;
            str3 = str8;
            str4 = strMo196948s4;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new AdditionalInformation(i14, str, str2, str3, str4, list4, list3, list2, list, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull AdditionalInformation value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        AdditionalInformation.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
