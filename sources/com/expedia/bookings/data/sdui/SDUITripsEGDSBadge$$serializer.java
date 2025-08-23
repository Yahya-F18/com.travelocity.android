package com.expedia.bookings.data.sdui;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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

/* compiled from: SDUITripsEGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/SDUITripsEGDSBadge.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsEGDSBadge$$serializer implements InterfaceC66254n0<SDUITripsEGDSBadge> {

    @NotNull
    public static final SDUITripsEGDSBadge$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsEGDSBadge$$serializer sDUITripsEGDSBadge$$serializer = new SDUITripsEGDSBadge$$serializer();
        INSTANCE = sDUITripsEGDSBadge$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.SDUITripsEGDSBadge", sDUITripsEGDSBadge$$serializer, 5);
        c66231i2.m207728p(Constants.HOTEL_FILTER_ACCESSIBILITY, false);
        c66231i2.m207728p(TextNodeElement.JSON_PROPERTY_TEXT, false);
        c66231i2.m207728p("theme", false);
        c66231i2.m207728p(IconElement.JSON_PROPERTY_ICON, false);
        c66231i2.m207728p("size", false);
        descriptor = c66231i2;
    }

    private SDUITripsEGDSBadge$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsEGDSBadge.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(interfaceC56343dArr[2]), C58471a.m182808u(SDUIIcon$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[4])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsEGDSBadge deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        String str2;
        SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme;
        SDUIIcon sDUIIcon;
        SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsEGDSBadge.$childSerializers;
        String str3 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, c66302x2, null);
            String str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66302x2, null);
            SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme2 = (SDUITripsEGDSBadgeTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            SDUIIcon sDUIIcon2 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIIcon$$serializer.INSTANCE, null);
            sDUITripsEGDSBadgeSize = (SDUITripsEGDSBadgeSize) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            str2 = str5;
            sDUIIcon = sDUIIcon2;
            i14 = 31;
            sDUITripsEGDSBadgeTheme = sDUITripsEGDSBadgeTheme2;
            str = str4;
        } else {
            boolean z14 = true;
            int i15 = 0;
            String str6 = null;
            SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme3 = null;
            SDUIIcon sDUIIcon3 = null;
            SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66302x2.f265857a, str3);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str6);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    sDUITripsEGDSBadgeTheme3 = (SDUITripsEGDSBadgeTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], sDUITripsEGDSBadgeTheme3);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    sDUIIcon3 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIIcon$$serializer.INSTANCE, sDUIIcon3);
                    i15 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    sDUITripsEGDSBadgeSize2 = (SDUITripsEGDSBadgeSize) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], sDUITripsEGDSBadgeSize2);
                    i15 |= 16;
                }
            }
            i14 = i15;
            str = str3;
            str2 = str6;
            sDUITripsEGDSBadgeTheme = sDUITripsEGDSBadgeTheme3;
            sDUIIcon = sDUIIcon3;
            sDUITripsEGDSBadgeSize = sDUITripsEGDSBadgeSize2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsEGDSBadge(i14, str, str2, sDUITripsEGDSBadgeTheme, sDUIIcon, sDUITripsEGDSBadgeSize, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsEGDSBadge value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsEGDSBadge.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
