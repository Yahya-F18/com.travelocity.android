package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIGraphic$$serializer;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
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

/* compiled from: SDUISlimCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUISlimCard.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUISlimCard$$serializer implements InterfaceC66254n0<SDUISlimCard> {

    @NotNull
    public static final SDUISlimCard$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUISlimCard$$serializer sDUISlimCard$$serializer = new SDUISlimCard$$serializer();
        INSTANCE = sDUISlimCard$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUISlimCard", sDUISlimCard$$serializer, 10);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p("secondaries", false);
        c66231i2.m207728p("subtexts", false);
        c66231i2.m207728p("graphic", false);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p("contentDescription", false);
        c66231i2.m207728p("deleteIcon", false);
        c66231i2.m207728p("recentSearchId", false);
        c66231i2.m207728p("deleteIconClickAnalytics", false);
        c66231i2.m207728p("impressionAnalytics", false);
        descriptor = c66231i2;
    }

    private SDUISlimCard$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUISlimCard.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, interfaceC56343dArr[1], interfaceC56343dArr[2], C58471a.m182808u(SDUIGraphic$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[4]), C58471a.m182808u(c66302x2), C58471a.m182808u(SDUIIcon$$serializer.INSTANCE), C58471a.m182808u(c66302x2), C58471a.m182808u(SDUIAnalytics$$serializer.INSTANCE), C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUISlimCard deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        SDUIAnalytics sDUIAnalytics;
        String str;
        String str2;
        SDUIIcon sDUIIcon;
        SDUITripsAction sDUITripsAction;
        SDUIGraphic sDUIGraphic;
        List list;
        String str3;
        List list2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUISlimCard.$childSerializers;
        int i15 = 9;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            List list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            List list4 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            SDUIGraphic sDUIGraphic2 = (SDUIGraphic) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIGraphic$$serializer.INSTANCE, null);
            SDUITripsAction sDUITripsAction2 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, c66302x2, null);
            SDUIIcon sDUIIcon2 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, SDUIIcon$$serializer.INSTANCE, null);
            String str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, c66302x2, null);
            SDUIAnalytics sDUIAnalytics2 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, SDUIAnalytics$$serializer.INSTANCE, null);
            sDUITripsAction = sDUITripsAction2;
            str3 = strMo196948s2;
            sDUIImpressionAnalytics = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            str = str5;
            sDUIIcon = sDUIIcon2;
            str2 = str4;
            sDUIGraphic = sDUIGraphic2;
            sDUIAnalytics = sDUIAnalytics2;
            i14 = 1023;
            list = list4;
            list2 = list3;
        } else {
            int i16 = 4;
            int i17 = 2;
            boolean z14 = true;
            int i18 = 0;
            SDUIImpressionAnalytics sDUIImpressionAnalytics2 = null;
            SDUIAnalytics sDUIAnalytics3 = null;
            String str6 = null;
            String str7 = null;
            SDUIIcon sDUIIcon3 = null;
            SDUITripsAction sDUITripsAction3 = null;
            SDUIGraphic sDUIGraphic3 = null;
            List list5 = null;
            List list6 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i17 = 2;
                        i16 = 4;
                    case 0:
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                        i18 |= 1;
                        i15 = 9;
                        i17 = 2;
                        i16 = 4;
                    case 1:
                        list6 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], list6);
                        i18 |= 2;
                        i15 = 9;
                        i17 = 2;
                        i16 = 4;
                    case 2:
                        list5 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i17, interfaceC56343dArr[i17], list5);
                        i18 |= 4;
                        i15 = 9;
                        i16 = 4;
                    case 3:
                        sDUIGraphic3 = (SDUIGraphic) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIGraphic$$serializer.INSTANCE, sDUIGraphic3);
                        i18 |= 8;
                        i15 = 9;
                        i16 = 4;
                    case 4:
                        sDUITripsAction3 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i16, interfaceC56343dArr[i16], sDUITripsAction3);
                        i18 |= 16;
                        i15 = 9;
                    case 5:
                        str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, C66302x2.f265857a, str7);
                        i18 |= 32;
                        i15 = 9;
                    case 6:
                        sDUIIcon3 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, SDUIIcon$$serializer.INSTANCE, sDUIIcon3);
                        i18 |= 64;
                        i15 = 9;
                    case 7:
                        str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, C66302x2.f265857a, str6);
                        i18 |= 128;
                        i15 = 9;
                    case 8:
                        sDUIAnalytics3 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, SDUIAnalytics$$serializer.INSTANCE, sDUIAnalytics3);
                        i18 |= 256;
                        i15 = 9;
                    case 9:
                        sDUIImpressionAnalytics2 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, SDUIImpressionAnalytics$$serializer.INSTANCE, sDUIImpressionAnalytics2);
                        i18 |= 512;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i18;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
            sDUIAnalytics = sDUIAnalytics3;
            str = str6;
            str2 = str7;
            sDUIIcon = sDUIIcon3;
            sDUITripsAction = sDUITripsAction3;
            sDUIGraphic = sDUIGraphic3;
            list = list5;
            str3 = strMo196948s;
            list2 = list6;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUISlimCard(i14, str3, list2, list, sDUIGraphic, sDUITripsAction, str2, sDUIIcon, str, sDUIAnalytics, sDUIImpressionAnalytics, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUISlimCard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUISlimCard.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
