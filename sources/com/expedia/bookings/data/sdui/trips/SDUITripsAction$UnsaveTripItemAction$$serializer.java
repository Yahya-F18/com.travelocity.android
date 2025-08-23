package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUILineOfBusinessDomain;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.cars.utils.CarConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import md0.cr3;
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

/* compiled from: SDUITripsAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsAction.UnsaveTripItemAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$UnsaveTripItemAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$UnsaveTripItemAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$UnsaveTripItemAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsAction$UnsaveTripItemAction$$serializer implements InterfaceC66254n0<SDUITripsAction.UnsaveTripItemAction> {

    @NotNull
    public static final SDUITripsAction$UnsaveTripItemAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsAction$UnsaveTripItemAction$$serializer sDUITripsAction$UnsaveTripItemAction$$serializer = new SDUITripsAction$UnsaveTripItemAction$$serializer();
        INSTANCE = sDUITripsAction$UnsaveTripItemAction$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsAction.UnsaveTripItemAction", sDUITripsAction$UnsaveTripItemAction$$serializer, 7);
        c66231i2.m207728p("analytics", false);
        c66231i2.m207728p("enabledForOfflineView", false);
        c66231i2.m207728p(CarConstants.KEY_LINE_OF_BUSINESS, false);
        c66231i2.m207728p("tripItemId", false);
        c66231i2.m207728p("tripViewId", false);
        c66231i2.m207728p("filter", false);
        c66231i2.m207728p("tripEntity", false);
        descriptor = c66231i2;
    }

    private SDUITripsAction$UnsaveTripItemAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsAction.UnsaveTripItemAction.$childSerializers;
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[2];
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{SDUIAnalytics$$serializer.INSTANCE, C66228i.f265743a, interfaceC56343d, C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), interfaceC56343dArr[6]};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsAction.UnsaveTripItemAction deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        cr3 cr3Var;
        String str;
        boolean z14;
        SDUIAnalytics sDUIAnalytics;
        SDUILineOfBusinessDomain sDUILineOfBusinessDomain;
        String str2;
        String str3;
        int i15;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsAction.UnsaveTripItemAction.$childSerializers;
        int i16 = 5;
        int i17 = 3;
        int i18 = 2;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIAnalytics sDUIAnalytics2 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
            SDUILineOfBusinessDomain sDUILineOfBusinessDomain2 = (SDUILineOfBusinessDomain) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66302x2, null);
            String str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, c66302x2, null);
            String str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, c66302x2, null);
            cr3Var = (cr3) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 6, interfaceC56343dArr[6], null);
            sDUIAnalytics = sDUIAnalytics2;
            str = str6;
            str2 = str4;
            str3 = str5;
            i14 = 127;
            sDUILineOfBusinessDomain = sDUILineOfBusinessDomain2;
            z14 = zMo196951v;
        } else {
            boolean z15 = true;
            int i19 = 0;
            cr3 cr3Var2 = null;
            SDUIAnalytics sDUIAnalytics3 = null;
            SDUILineOfBusinessDomain sDUILineOfBusinessDomain3 = null;
            String str7 = null;
            String str8 = null;
            boolean zMo196951v2 = false;
            String str9 = null;
            while (z15) {
                int i24 = i18;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                        i17 = 3;
                        i18 = 2;
                    case 0:
                        sDUIAnalytics3 = (SDUIAnalytics) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, SDUIAnalytics$$serializer.INSTANCE, sDUIAnalytics3);
                        i19 |= 1;
                        i16 = 5;
                        i17 = 3;
                        i18 = 2;
                    case 1:
                        i15 = i24;
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
                        i19 |= 2;
                        i18 = i15;
                        i16 = 5;
                    case 2:
                        i15 = i24;
                        sDUILineOfBusinessDomain3 = (SDUILineOfBusinessDomain) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i15, interfaceC56343dArr[i24], sDUILineOfBusinessDomain3);
                        i19 |= 4;
                        i18 = i15;
                        i16 = 5;
                    case 3:
                        str7 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i17, C66302x2.f265857a, str7);
                        i19 |= 8;
                        i18 = i24;
                    case 4:
                        str8 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66302x2.f265857a, str8);
                        i19 |= 16;
                        i18 = i24;
                    case 5:
                        str9 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i16, C66302x2.f265857a, str9);
                        i19 |= 32;
                        i18 = i24;
                    case 6:
                        cr3Var2 = (cr3) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 6, interfaceC56343dArr[6], cr3Var2);
                        i19 |= 64;
                        i18 = i24;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i19;
            cr3Var = cr3Var2;
            str = str9;
            z14 = zMo196951v2;
            sDUIAnalytics = sDUIAnalytics3;
            sDUILineOfBusinessDomain = sDUILineOfBusinessDomain3;
            str2 = str7;
            str3 = str8;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsAction.UnsaveTripItemAction(i14, sDUIAnalytics, z14, sDUILineOfBusinessDomain, str2, str3, str, cr3Var, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsAction.UnsaveTripItemAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsAction.UnsaveTripItemAction.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
