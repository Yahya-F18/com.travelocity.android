package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.text.SDUIPlainText;
import com.expedia.bookings.data.sdui.text.SDUIPlainText$$serializer;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import rw3.C66231i2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsOpenDrawerAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsOpenDrawerAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsOpenDrawerAction$$serializer implements InterfaceC66254n0<SDUITripsOpenDrawerAction> {

    @NotNull
    public static final SDUITripsOpenDrawerAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsOpenDrawerAction$$serializer sDUITripsOpenDrawerAction$$serializer = new SDUITripsOpenDrawerAction$$serializer();
        INSTANCE = sDUITripsOpenDrawerAction$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsOpenDrawerAction", sDUITripsOpenDrawerAction$$serializer, 6);
        c66231i2.m207728p("heading", false);
        c66231i2.m207728p(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, false);
        c66231i2.m207728p("primaryText", false);
        c66231i2.m207728p("secondaryText", false);
        c66231i2.m207728p(OTUXParamsKeys.OT_UX_BUTTONS, false);
        c66231i2.m207728p("toolbar", false);
        descriptor = c66231i2;
    }

    private SDUITripsOpenDrawerAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(C66302x2.f265857a);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(SDUIImage$$serializer.INSTANCE);
        SDUIPlainText$$serializer sDUIPlainText$$serializer = SDUIPlainText$$serializer.INSTANCE;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, interfaceC56343dM182808u2, C58471a.m182808u(sDUIPlainText$$serializer), C58471a.m182808u(sDUIPlainText$$serializer), C58471a.m182808u(SDUITripsButton$$serializer.INSTANCE), C58471a.m182808u(SDUITripsToolbar$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsOpenDrawerAction deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        SDUIImage sDUIImage;
        SDUIPlainText sDUIPlainText;
        SDUIPlainText sDUIPlainText2;
        SDUITripsButton sDUITripsButton;
        SDUITripsToolbar sDUITripsToolbar;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        int i15 = 5;
        String str2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66302x2.f265857a, null);
            SDUIImage sDUIImage2 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUIImage$$serializer.INSTANCE, null);
            SDUIPlainText$$serializer sDUIPlainText$$serializer = SDUIPlainText$$serializer.INSTANCE;
            SDUIPlainText sDUIPlainText3 = (SDUIPlainText) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, sDUIPlainText$$serializer, null);
            SDUIPlainText sDUIPlainText4 = (SDUIPlainText) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, sDUIPlainText$$serializer, null);
            SDUITripsButton sDUITripsButton2 = (SDUITripsButton) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUITripsButton$$serializer.INSTANCE, null);
            str = str3;
            sDUITripsToolbar = (SDUITripsToolbar) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUITripsToolbar$$serializer.INSTANCE, null);
            sDUIPlainText2 = sDUIPlainText4;
            sDUITripsButton = sDUITripsButton2;
            sDUIPlainText = sDUIPlainText3;
            sDUIImage = sDUIImage2;
            i14 = 63;
        } else {
            boolean z14 = true;
            int i16 = 0;
            SDUIImage sDUIImage3 = null;
            SDUIPlainText sDUIPlainText5 = null;
            SDUIPlainText sDUIPlainText6 = null;
            SDUITripsButton sDUITripsButton3 = null;
            SDUITripsToolbar sDUITripsToolbar2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i15 = 5;
                    case 0:
                        str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66302x2.f265857a, str2);
                        i16 |= 1;
                        i15 = 5;
                    case 1:
                        sDUIImage3 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUIImage$$serializer.INSTANCE, sDUIImage3);
                        i16 |= 2;
                    case 2:
                        sDUIPlainText5 = (SDUIPlainText) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, SDUIPlainText$$serializer.INSTANCE, sDUIPlainText5);
                        i16 |= 4;
                    case 3:
                        sDUIPlainText6 = (SDUIPlainText) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIPlainText$$serializer.INSTANCE, sDUIPlainText6);
                        i16 |= 8;
                    case 4:
                        sDUITripsButton3 = (SDUITripsButton) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUITripsButton$$serializer.INSTANCE, sDUITripsButton3);
                        i16 |= 16;
                    case 5:
                        sDUITripsToolbar2 = (SDUITripsToolbar) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, SDUITripsToolbar$$serializer.INSTANCE, sDUITripsToolbar2);
                        i16 |= 32;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i16;
            str = str2;
            sDUIImage = sDUIImage3;
            sDUIPlainText = sDUIPlainText5;
            sDUIPlainText2 = sDUIPlainText6;
            sDUITripsButton = sDUITripsButton3;
            sDUITripsToolbar = sDUITripsToolbar2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsOpenDrawerAction(i14, str, sDUIImage, sDUIPlainText, sDUIPlainText2, sDUITripsButton, sDUITripsToolbar, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsOpenDrawerAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsOpenDrawerAction.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
