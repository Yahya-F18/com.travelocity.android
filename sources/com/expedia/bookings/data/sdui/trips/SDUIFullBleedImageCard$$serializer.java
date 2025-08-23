package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUILayoutTheme;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import okio.Segment;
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

/* compiled from: SDUIFullBleedImageCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUIFullBleedImageCard;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIFullBleedImageCard$$serializer implements InterfaceC66254n0<SDUIFullBleedImageCard> {

    @NotNull
    public static final SDUIFullBleedImageCard$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIFullBleedImageCard$$serializer sDUIFullBleedImageCard$$serializer = new SDUIFullBleedImageCard$$serializer();
        INSTANCE = sDUIFullBleedImageCard$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUIFullBleedImageCard", sDUIFullBleedImageCard$$serializer, 14);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p("background", false);
        c66231i2.m207728p("icons", false);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p("secondaries", false);
        c66231i2.m207728p("impressionAnalytics", false);
        c66231i2.m207728p("contentDescription", false);
        c66231i2.m207728p("badgeList", false);
        c66231i2.m207728p("tripsViewContentItemPrimary", false);
        c66231i2.m207728p("timerIcon", false);
        c66231i2.m207728p("inviteButton", false);
        c66231i2.m207728p("enrichedSecondaries", false);
        c66231i2.m207728p("layoutTheme", false);
        c66231i2.m207728p("containerTheme", false);
        descriptor = c66231i2;
    }

    private SDUIFullBleedImageCard$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUIFullBleedImageCard.$childSerializers;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(interfaceC56343dArr[0]);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(SDUIImage$$serializer.INSTANCE);
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[2];
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, interfaceC56343dM182808u2, interfaceC56343d, C58471a.m182808u(c66302x2), interfaceC56343dArr[4], C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE), C58471a.m182808u(c66302x2), C58471a.m182808u(interfaceC56343dArr[7]), C58471a.m182808u(c66302x2), C58471a.m182808u(SDUIIcon$$serializer.INSTANCE), C58471a.m182808u(SDUIButton$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[11]), C58471a.m182808u(interfaceC56343dArr[12]), C58471a.m182808u(interfaceC56343dArr[13])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIFullBleedImageCard deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUILayoutTheme sDUILayoutTheme;
        SDUITripsAction sDUITripsAction;
        SDUIImage sDUIImage;
        List list;
        String str;
        List list2;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        SDUIButton sDUIButton;
        String str2;
        SDUIIcon sDUIIcon;
        String str3;
        List list3;
        List list4;
        SDUILayoutTheme sDUILayoutTheme2;
        List list5;
        SDUILayoutTheme sDUILayoutTheme3;
        SDUITripsAction sDUITripsAction2;
        SDUILayoutTheme sDUILayoutTheme4;
        SDUIImage sDUIImage2;
        SDUIImage sDUIImage3;
        SDUIImage sDUIImage4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIFullBleedImageCard.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUITripsAction sDUITripsAction3 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            SDUIImage sDUIImage5 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUIImage$$serializer.INSTANCE, null);
            List list6 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66302x2, null);
            List list7 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            SDUIImpressionAnalytics sDUIImpressionAnalytics2 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            String str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, c66302x2, null);
            List list8 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, interfaceC56343dArr[7], null);
            String str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, c66302x2, null);
            SDUIIcon sDUIIcon2 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, SDUIIcon$$serializer.INSTANCE, null);
            SDUIButton sDUIButton2 = (SDUIButton) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 10, SDUIButton$$serializer.INSTANCE, null);
            List list9 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 11, interfaceC56343dArr[11], null);
            i14 = 16383;
            list4 = list6;
            sDUILayoutTheme2 = (SDUILayoutTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 12, interfaceC56343dArr[12], null);
            sDUITripsAction = sDUITripsAction3;
            list3 = list7;
            sDUIIcon = sDUIIcon2;
            str3 = str5;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
            str2 = str4;
            str = str6;
            sDUIImage = sDUIImage5;
            sDUILayoutTheme = (SDUILayoutTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 13, interfaceC56343dArr[13], null);
            list2 = list8;
            sDUIButton = sDUIButton2;
            list = list9;
        } else {
            int i15 = 13;
            boolean z14 = true;
            SDUILayoutTheme sDUILayoutTheme5 = null;
            SDUIImage sDUIImage6 = null;
            List list10 = null;
            String str7 = null;
            List list11 = null;
            SDUIImpressionAnalytics sDUIImpressionAnalytics3 = null;
            SDUIButton sDUIButton3 = null;
            String str8 = null;
            SDUILayoutTheme sDUILayoutTheme6 = null;
            SDUITripsAction sDUITripsAction4 = null;
            int i16 = 7;
            int i17 = 4;
            int i18 = 2;
            i14 = 0;
            List list12 = null;
            SDUIIcon sDUIIcon3 = null;
            String str9 = null;
            List list13 = null;
            while (z14) {
                int i19 = i15;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        list5 = list12;
                        sDUILayoutTheme3 = sDUILayoutTheme5;
                        sDUITripsAction2 = sDUITripsAction4;
                        z14 = false;
                        i15 = 13;
                        i18 = 2;
                        i17 = 4;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme3;
                        sDUITripsAction4 = sDUITripsAction2;
                        list12 = list5;
                    case 0:
                        list5 = list12;
                        sDUILayoutTheme3 = sDUILayoutTheme5;
                        sDUITripsAction2 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], sDUITripsAction4);
                        i14 |= 1;
                        sDUILayoutTheme6 = sDUILayoutTheme6;
                        i15 = 13;
                        i18 = 2;
                        i17 = 4;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme3;
                        sDUITripsAction4 = sDUITripsAction2;
                        list12 = list5;
                    case 1:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage6 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUIImage$$serializer.INSTANCE, sDUIImage6);
                        i14 |= 2;
                        list12 = list12;
                        i15 = 13;
                        i18 = 2;
                        i17 = 4;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 2:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage2 = sDUIImage6;
                        list12 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i18, interfaceC56343dArr[i18], list12);
                        i14 |= 4;
                        sDUIImage6 = sDUIImage2;
                        i15 = 13;
                        i17 = 4;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 3:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage2 = sDUIImage6;
                        str8 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, str8);
                        i14 |= 8;
                        sDUIImage6 = sDUIImage2;
                        i15 = 13;
                        i17 = 4;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 4:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage3 = sDUIImage6;
                        list13 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i17, interfaceC56343dArr[i17], list13);
                        i14 |= 16;
                        sDUIImage6 = sDUIImage3;
                        i15 = 13;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 5:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage3 = sDUIImage6;
                        sDUIImpressionAnalytics3 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIImpressionAnalytics$$serializer.INSTANCE, sDUIImpressionAnalytics3);
                        i14 |= 32;
                        sDUIImage6 = sDUIImage3;
                        i15 = 13;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 6:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage3 = sDUIImage6;
                        str9 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, C66302x2.f265857a, str9);
                        i14 |= 64;
                        sDUIImage6 = sDUIImage3;
                        i15 = 13;
                        i16 = 7;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 7:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage4 = sDUIImage6;
                        list11 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i16, interfaceC56343dArr[i16], list11);
                        i14 |= 128;
                        sDUIImage6 = sDUIImage4;
                        i15 = 13;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 8:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage4 = sDUIImage6;
                        str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, C66302x2.f265857a, str7);
                        i14 |= 256;
                        sDUIImage6 = sDUIImage4;
                        i15 = 13;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 9:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage4 = sDUIImage6;
                        sDUIIcon3 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, SDUIIcon$$serializer.INSTANCE, sDUIIcon3);
                        i14 |= 512;
                        sDUIImage6 = sDUIImage4;
                        i15 = 13;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 10:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage4 = sDUIImage6;
                        sDUIButton3 = (SDUIButton) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 10, SDUIButton$$serializer.INSTANCE, sDUIButton3);
                        i14 |= 1024;
                        sDUIImage6 = sDUIImage4;
                        i15 = 13;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 11:
                        sDUILayoutTheme4 = sDUILayoutTheme5;
                        sDUIImage4 = sDUIImage6;
                        list10 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 11, interfaceC56343dArr[11], list10);
                        i14 |= 2048;
                        sDUIImage6 = sDUIImage4;
                        i15 = 13;
                        sDUILayoutTheme5 = sDUILayoutTheme4;
                    case 12:
                        sDUILayoutTheme6 = (SDUILayoutTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 12, interfaceC56343dArr[12], sDUILayoutTheme6);
                        i14 |= 4096;
                        sDUILayoutTheme5 = sDUILayoutTheme5;
                        sDUIImage6 = sDUIImage6;
                        i15 = 13;
                    case 13:
                        sDUILayoutTheme5 = (SDUILayoutTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i19, interfaceC56343dArr[i19], sDUILayoutTheme5);
                        i14 |= Segment.SIZE;
                        i15 = i19;
                        sDUIImage6 = sDUIImage6;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            sDUILayoutTheme = sDUILayoutTheme5;
            sDUITripsAction = sDUITripsAction4;
            sDUIImage = sDUIImage6;
            list = list10;
            str = str7;
            list2 = list11;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics3;
            sDUIButton = sDUIButton3;
            str2 = str8;
            sDUIIcon = sDUIIcon3;
            str3 = str9;
            list3 = list13;
            list4 = list12;
            sDUILayoutTheme2 = sDUILayoutTheme6;
        }
        int i24 = i14;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIFullBleedImageCard(i24, sDUITripsAction, sDUIImage, list4, str2, list3, sDUIImpressionAnalytics, str3, list2, str, sDUIIcon, sDUIButton, list, sDUILayoutTheme2, sDUILayoutTheme, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIFullBleedImageCard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIFullBleedImageCard.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
