package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.SDUIViewWidth;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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

/* compiled from: SDUITripsDialogButton.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsDialogButton.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsDialogButton$$serializer implements InterfaceC66254n0<SDUITripsDialogButton> {

    @NotNull
    public static final SDUITripsDialogButton$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsDialogButton$$serializer sDUITripsDialogButton$$serializer = new SDUITripsDialogButton$$serializer();
        INSTANCE = sDUITripsDialogButton$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsDialogButton", sDUITripsDialogButton$$serializer, 6);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p("enabled", false);
        c66231i2.m207728p(IconElement.JSON_PROPERTY_ICON, false);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p(OTUXParamsKeys.OT_UX_WIDTH, false);
        c66231i2.m207728p("type", false);
        descriptor = c66231i2;
    }

    private SDUITripsDialogButton$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsDialogButton.$childSerializers;
        return new InterfaceC56343d[]{C58471a.m182808u(interfaceC56343dArr[0]), C66228i.f265743a, C58471a.m182808u(SDUIIcon$$serializer.INSTANCE), C58471a.m182808u(C66302x2.f265857a), interfaceC56343dArr[4], interfaceC56343dArr[5]};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsDialogButton deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        boolean z14;
        SDUITripsDialogButtonAction sDUITripsDialogButtonAction;
        SDUIIcon sDUIIcon;
        String str;
        SDUIViewWidth sDUIViewWidth;
        SDUIButtonType sDUIButtonType;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsDialogButton.$childSerializers;
        int i15 = 3;
        int i16 = 0;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUITripsDialogButtonAction sDUITripsDialogButtonAction2 = (SDUITripsDialogButtonAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
            SDUIIcon sDUIIcon2 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIIcon$$serializer.INSTANCE, null);
            String str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, null);
            SDUIViewWidth sDUIViewWidth2 = (SDUIViewWidth) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            sDUIButtonType = (SDUIButtonType) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            sDUITripsDialogButtonAction = sDUITripsDialogButtonAction2;
            str = str2;
            sDUIIcon = sDUIIcon2;
            i14 = 63;
            sDUIViewWidth = sDUIViewWidth2;
            z14 = zMo196951v;
        } else {
            int i17 = 1;
            int i18 = 0;
            SDUITripsDialogButtonAction sDUITripsDialogButtonAction3 = null;
            SDUIIcon sDUIIcon3 = null;
            String str3 = null;
            SDUIViewWidth sDUIViewWidth3 = null;
            SDUIButtonType sDUIButtonType2 = null;
            boolean zMo196951v2 = false;
            while (i17 != 0) {
                int i19 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        i16 = i19;
                        i17 = i16;
                        i15 = 3;
                    case 0:
                        sDUITripsDialogButtonAction3 = (SDUITripsDialogButtonAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i19, interfaceC56343dArr[i19], sDUITripsDialogButtonAction3);
                        i18 |= 1;
                        i16 = i19;
                        i15 = 3;
                    case 1:
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 1);
                        i18 |= 2;
                        i16 = i19;
                    case 2:
                        sDUIIcon3 = (SDUIIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIIcon$$serializer.INSTANCE, sDUIIcon3);
                        i18 |= 4;
                        i16 = i19;
                    case 3:
                        str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66302x2.f265857a, str3);
                        i18 |= 8;
                        i16 = i19;
                    case 4:
                        sDUIViewWidth3 = (SDUIViewWidth) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], sDUIViewWidth3);
                        i18 |= 16;
                        i16 = i19;
                    case 5:
                        sDUIButtonType2 = (SDUIButtonType) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 5, interfaceC56343dArr[5], sDUIButtonType2);
                        i18 |= 32;
                        i16 = i19;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i18;
            z14 = zMo196951v2;
            sDUITripsDialogButtonAction = sDUITripsDialogButtonAction3;
            sDUIIcon = sDUIIcon3;
            str = str3;
            sDUIViewWidth = sDUIViewWidth3;
            sDUIButtonType = sDUIButtonType2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsDialogButton(i14, sDUITripsDialogButtonAction, z14, sDUIIcon, str, sDUIViewWidth, sDUIButtonType, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsDialogButton value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsDialogButton.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
