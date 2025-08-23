package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.trips.SDUITripsMenuItem;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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

/* compiled from: SDUITripsMenuItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsMenuItem.TripsMenuListItem.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsMenuItem$TripsMenuListItem;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsMenuItem$TripsMenuListItem$$serializer implements InterfaceC66254n0<SDUITripsMenuItem.TripsMenuListItem> {

    @NotNull
    public static final SDUITripsMenuItem$TripsMenuListItem$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsMenuItem$TripsMenuListItem$$serializer sDUITripsMenuItem$TripsMenuListItem$$serializer = new SDUITripsMenuItem$TripsMenuListItem$$serializer();
        INSTANCE = sDUITripsMenuItem$TripsMenuListItem$$serializer;
        C66231i2 c66231i2 = new C66231i2("TripsMenuListItem", sDUITripsMenuItem$TripsMenuListItem$$serializer, 4);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p(IconElement.JSON_PROPERTY_ICON, false);
        c66231i2.m207728p(Constants.HOTEL_FILTER_ACCESSIBILITY, false);
        descriptor = c66231i2;
    }

    private SDUITripsMenuItem$TripsMenuListItem$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsMenuItem.TripsMenuListItem.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, interfaceC56343dArr[1], C58471a.m182808u(SDUIIcon$$serializer.INSTANCE), C58471a.m182808u(c66302x2)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsMenuItem.TripsMenuListItem deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        SDUITripsAction sDUITripsAction;
        SDUIIcon sDUIIcon;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsMenuItem.TripsMenuListItem.$childSerializers;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            SDUITripsAction sDUITripsAction2 = (SDUITripsAction) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            SDUIIcon sDUIIcon2 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIIcon$$serializer.INSTANCE, null);
            sDUITripsAction = sDUITripsAction2;
            str = strMo196948s2;
            str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, null);
            sDUIIcon = sDUIIcon2;
            i14 = 15;
        } else {
            boolean z14 = true;
            int i15 = 0;
            SDUITripsAction sDUITripsAction3 = null;
            SDUIIcon sDUIIcon3 = null;
            String str3 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    sDUITripsAction3 = (SDUITripsAction) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], sDUITripsAction3);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    sDUIIcon3 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIIcon$$serializer.INSTANCE, sDUIIcon3);
                    i15 |= 4;
                } else {
                    if (iMo196988E != 3) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, str3);
                    i15 |= 8;
                }
            }
            i14 = i15;
            str = strMo196948s;
            sDUITripsAction = sDUITripsAction3;
            sDUIIcon = sDUIIcon3;
            str2 = str3;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsMenuItem.TripsMenuListItem(i14, str, sDUITripsAction, sDUIIcon, str2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsMenuItem.TripsMenuListItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsMenuItem.TripsMenuListItem.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
