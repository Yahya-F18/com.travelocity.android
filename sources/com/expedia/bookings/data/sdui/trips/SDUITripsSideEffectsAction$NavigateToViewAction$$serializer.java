package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import md0.vp4;
import md0.yu3;
import md0.zy4;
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
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsSideEffectsAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction.NavigateToViewAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectsAction$NavigateToViewAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsSideEffectsAction$NavigateToViewAction$$serializer implements InterfaceC66254n0<SDUITripsSideEffectsAction.NavigateToViewAction> {

    @NotNull
    public static final SDUITripsSideEffectsAction$NavigateToViewAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsSideEffectsAction$NavigateToViewAction$$serializer sDUITripsSideEffectsAction$NavigateToViewAction$$serializer = new SDUITripsSideEffectsAction$NavigateToViewAction$$serializer();
        INSTANCE = sDUITripsSideEffectsAction$NavigateToViewAction$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsSideEffectsAction.NavigateToViewAction", sDUITripsSideEffectsAction$NavigateToViewAction$$serializer, 11);
        c66231i2.m207728p("analytics", false);
        c66231i2.m207728p("enabledForOfflineView", false);
        c66231i2.m207728p("essentialInfoItemId", false);
        c66231i2.m207728p("inviteId", false);
        c66231i2.m207728p("tripItemId", false);
        c66231i2.m207728p("tripViewId", false);
        c66231i2.m207728p("filter", false);
        c66231i2.m207728p("viewType", false);
        c66231i2.m207728p("historyUpdate", false);
        c66231i2.m207728p("url", true);
        c66231i2.m207728p("displayMode", true);
        descriptor = c66231i2;
    }

    private SDUITripsSideEffectsAction$NavigateToViewAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsSideEffectsAction.NavigateToViewAction.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{SDUIAnalytics$$serializer.INSTANCE, C66228i.f265743a, C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), interfaceC56343dArr[7], C58471a.m182808u(interfaceC56343dArr[8]), C58471a.m182808u(c66302x2), interfaceC56343dArr[10]};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsSideEffectsAction.NavigateToViewAction deserialize(@NotNull InterfaceC63335e decoder) {
        SDUIAnalytics sDUIAnalytics;
        zy4 zy4Var;
        vp4 vp4Var;
        String str;
        String str2;
        String str3;
        int i14;
        String str4;
        yu3 yu3Var;
        String str5;
        String str6;
        boolean z14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsSideEffectsAction.NavigateToViewAction.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIAnalytics sDUIAnalytics2 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66302x2, null);
            String str8 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66302x2, null);
            String str9 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66302x2, null);
            String str10 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, c66302x2, null);
            String str11 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, c66302x2, null);
            vp4 vp4Var2 = (vp4) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 7, interfaceC56343dArr[7], null);
            zy4 zy4Var2 = (zy4) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, interfaceC56343dArr[8], null);
            String str12 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, c66302x2, null);
            yu3Var = (yu3) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 10, interfaceC56343dArr[10], null);
            sDUIAnalytics = sDUIAnalytics2;
            str4 = str12;
            str2 = str11;
            str = str10;
            str5 = str8;
            str3 = str9;
            str6 = str7;
            vp4Var = vp4Var2;
            zy4Var = zy4Var2;
            i14 = 2047;
            z14 = zMo196951v;
        } else {
            int i15 = 10;
            int i16 = 7;
            int i17 = 8;
            boolean z15 = true;
            int i18 = 0;
            zy4 zy4Var3 = null;
            vp4 vp4Var3 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            yu3 yu3Var2 = null;
            String str17 = null;
            SDUIAnalytics sDUIAnalytics3 = null;
            boolean zMo196951v2 = false;
            String str18 = null;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                        i16 = 7;
                        i17 = 8;
                        interfaceC56343dArr = interfaceC56343dArr;
                    case 0:
                        sDUIAnalytics3 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, sDUIAnalytics3);
                        i18 |= 1;
                        i15 = 10;
                        interfaceC56343dArr = interfaceC56343dArr;
                        i16 = 7;
                        i17 = 8;
                    case 1:
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
                        i18 |= 2;
                        i15 = 10;
                        i16 = 7;
                        i17 = 8;
                    case 2:
                        str18 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str18);
                        i18 |= 4;
                        i15 = 10;
                        i16 = 7;
                        i17 = 8;
                    case 3:
                        str17 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, str17);
                        i18 |= 8;
                        i15 = 10;
                        i16 = 7;
                        i17 = 8;
                    case 4:
                        str15 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66302x2.f265857a, str15);
                        i18 |= 16;
                        i15 = 10;
                        i16 = 7;
                        i17 = 8;
                    case 5:
                        str13 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, C66302x2.f265857a, str13);
                        i18 |= 32;
                        i15 = 10;
                        i16 = 7;
                        i17 = 8;
                    case 6:
                        str14 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, C66302x2.f265857a, str14);
                        i18 |= 64;
                        i15 = 10;
                        i16 = 7;
                        i17 = 8;
                    case 7:
                        vp4Var3 = (vp4) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i16, interfaceC56343dArr[i16], vp4Var3);
                        i18 |= 128;
                        i15 = 10;
                        i17 = 8;
                    case 8:
                        zy4Var3 = (zy4) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i17, interfaceC56343dArr[i17], zy4Var3);
                        i18 |= 256;
                        i15 = 10;
                    case 9:
                        str16 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, C66302x2.f265857a, str16);
                        i18 |= 512;
                        i15 = 10;
                    case 10:
                        yu3Var2 = (yu3) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i15, interfaceC56343dArr[i15], yu3Var2);
                        i18 |= 1024;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            sDUIAnalytics = sDUIAnalytics3;
            zy4Var = zy4Var3;
            vp4Var = vp4Var3;
            str = str13;
            str2 = str14;
            str3 = str15;
            i14 = i18;
            str4 = str16;
            yu3Var = yu3Var2;
            str5 = str17;
            str6 = str18;
            z14 = zMo196951v2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsSideEffectsAction.NavigateToViewAction(i14, sDUIAnalytics, z14, str6, str5, str3, str, str2, vp4Var, zy4Var, str4, yu3Var, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsSideEffectsAction.NavigateToViewAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsSideEffectsAction.NavigateToViewAction.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
