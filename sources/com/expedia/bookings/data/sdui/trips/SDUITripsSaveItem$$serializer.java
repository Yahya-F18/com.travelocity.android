package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIPageLocation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsSaveItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsSaveItem.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsSaveItem$$serializer implements InterfaceC66254n0<SDUITripsSaveItem> {

    @NotNull
    public static final SDUITripsSaveItem$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsSaveItem$$serializer sDUITripsSaveItem$$serializer = new SDUITripsSaveItem$$serializer();
        INSTANCE = sDUITripsSaveItem$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsSaveItem", sDUITripsSaveItem$$serializer, 7);
        c66231i2.m207728p(C20314k.a.f69536h, false);
        c66231i2.m207728p("initialChecked", false);
        c66231i2.m207728p("itemId", false);
        c66231i2.m207728p("remove", false);
        c66231i2.m207728p("save", false);
        c66231i2.m207728p("source", false);
        c66231i2.m207728p("coachMark", true);
        descriptor = c66231i2;
    }

    private SDUITripsSaveItem$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsSaveItem.$childSerializers;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(interfaceC56343dArr[0]);
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[5];
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(SDUITripsCoachMark$$serializer.INSTANCE);
        SDUITripsSaveItemProperties$$serializer sDUITripsSaveItemProperties$$serializer = SDUITripsSaveItemProperties$$serializer.INSTANCE;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, C66228i.f265743a, C66302x2.f265857a, sDUITripsSaveItemProperties$$serializer, sDUITripsSaveItemProperties$$serializer, interfaceC56343d, interfaceC56343dM182808u2};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsSaveItem deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUITripsCoachMark sDUITripsCoachMark;
        SDUIPageLocation sDUIPageLocation;
        boolean z14;
        SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes;
        String str;
        SDUITripsSaveItemProperties sDUITripsSaveItemProperties;
        SDUITripsSaveItemProperties sDUITripsSaveItemProperties2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsSaveItem.$childSerializers;
        int i15 = 6;
        int i16 = 3;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes2 = (SDUITripsSaveItemAttributes) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
            String strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 2);
            SDUITripsSaveItemProperties$$serializer sDUITripsSaveItemProperties$$serializer = SDUITripsSaveItemProperties$$serializer.INSTANCE;
            SDUITripsSaveItemProperties sDUITripsSaveItemProperties3 = (SDUITripsSaveItemProperties) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, sDUITripsSaveItemProperties$$serializer, null);
            SDUITripsSaveItemProperties sDUITripsSaveItemProperties4 = (SDUITripsSaveItemProperties) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, sDUITripsSaveItemProperties$$serializer, null);
            sDUIPageLocation = (SDUIPageLocation) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            sDUITripsSaveItemAttributes = sDUITripsSaveItemAttributes2;
            sDUITripsCoachMark = (SDUITripsCoachMark) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, SDUITripsCoachMark$$serializer.INSTANCE, null);
            sDUITripsSaveItemProperties = sDUITripsSaveItemProperties3;
            sDUITripsSaveItemProperties2 = sDUITripsSaveItemProperties4;
            str = strMo196948s;
            i14 = 127;
            z14 = zMo196951v;
        } else {
            boolean z15 = true;
            int i17 = 0;
            SDUITripsCoachMark sDUITripsCoachMark2 = null;
            SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes3 = null;
            String strMo196948s2 = null;
            SDUITripsSaveItemProperties sDUITripsSaveItemProperties5 = null;
            SDUITripsSaveItemProperties sDUITripsSaveItemProperties6 = null;
            boolean zMo196951v2 = false;
            SDUIPageLocation sDUIPageLocation2 = null;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                        i16 = 3;
                    case 0:
                        sDUITripsSaveItemAttributes3 = (SDUITripsSaveItemAttributes) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], sDUITripsSaveItemAttributes3);
                        i17 |= 1;
                        i15 = 6;
                        i16 = 3;
                    case 1:
                        i17 |= 2;
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
                    case 2:
                        strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 2);
                        i17 |= 4;
                    case 3:
                        sDUITripsSaveItemProperties5 = (SDUITripsSaveItemProperties) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i16, SDUITripsSaveItemProperties$$serializer.INSTANCE, sDUITripsSaveItemProperties5);
                        i17 |= 8;
                    case 4:
                        sDUITripsSaveItemProperties6 = (SDUITripsSaveItemProperties) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, SDUITripsSaveItemProperties$$serializer.INSTANCE, sDUITripsSaveItemProperties6);
                        i17 |= 16;
                    case 5:
                        sDUIPageLocation2 = (SDUIPageLocation) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 5, interfaceC56343dArr[5], sDUIPageLocation2);
                        i17 |= 32;
                    case 6:
                        sDUITripsCoachMark2 = (SDUITripsCoachMark) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, SDUITripsCoachMark$$serializer.INSTANCE, sDUITripsCoachMark2);
                        i17 |= 64;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i17;
            sDUITripsCoachMark = sDUITripsCoachMark2;
            sDUIPageLocation = sDUIPageLocation2;
            z14 = zMo196951v2;
            sDUITripsSaveItemAttributes = sDUITripsSaveItemAttributes3;
            str = strMo196948s2;
            sDUITripsSaveItemProperties = sDUITripsSaveItemProperties5;
            sDUITripsSaveItemProperties2 = sDUITripsSaveItemProperties6;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsSaveItem(i14, sDUITripsSaveItemAttributes, z14, str, sDUITripsSaveItemProperties, sDUITripsSaveItemProperties2, sDUIPageLocation, sDUITripsCoachMark, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsSaveItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsSaveItem.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
