package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImage;
import com.expedia.bookings.data.sdui.SDUIImage$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics$$serializer;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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

/* compiled from: SDUIImageTopCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUIImageTopCard.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUIImageTopCard;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIImageTopCard$$serializer implements InterfaceC66254n0<SDUIImageTopCard> {

    @NotNull
    public static final SDUIImageTopCard$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIImageTopCard$$serializer sDUIImageTopCard$$serializer = new SDUIImageTopCard$$serializer();
        INSTANCE = sDUIImageTopCard$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUIImageTopCard", sDUIImageTopCard$$serializer, 6);
        c66231i2.m207728p(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, false);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p("secondaries", false);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p("impressionAnalytics", false);
        c66231i2.m207728p("contentDescription", false);
        descriptor = c66231i2;
    }

    private SDUIImageTopCard$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUIImageTopCard.$childSerializers;
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(SDUIImage$$serializer.INSTANCE);
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{interfaceC56343dM182808u, C58471a.m182808u(c66302x2), interfaceC56343dArr[2], C58471a.m182808u(interfaceC56343dArr[3]), C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE), C58471a.m182808u(c66302x2)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIImageTopCard deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUIImage sDUIImage;
        String str;
        List list;
        SDUITripsAction sDUITripsAction;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIImageTopCard.$childSerializers;
        int i15 = 5;
        SDUIImage sDUIImage2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIImage sDUIImage3 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIImage$$serializer.INSTANCE, null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, c66302x2, null);
            List list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            SDUITripsAction sDUITripsAction2 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            SDUIImpressionAnalytics sDUIImpressionAnalytics2 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            sDUITripsAction = sDUITripsAction2;
            sDUIImage = sDUIImage3;
            str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, c66302x2, null);
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
            i14 = 63;
            list = list2;
            str = str3;
        } else {
            boolean z14 = true;
            int i16 = 0;
            String str4 = null;
            List list3 = null;
            SDUITripsAction sDUITripsAction3 = null;
            SDUIImpressionAnalytics sDUIImpressionAnalytics3 = null;
            String str5 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i15 = 5;
                    case 0:
                        sDUIImage2 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, SDUIImage$$serializer.INSTANCE, sDUIImage2);
                        i16 |= 1;
                        i15 = 5;
                    case 1:
                        str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66302x2.f265857a, str4);
                        i16 |= 2;
                    case 2:
                        list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], list3);
                        i16 |= 4;
                    case 3:
                        sDUITripsAction3 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], sDUITripsAction3);
                        i16 |= 8;
                    case 4:
                        sDUIImpressionAnalytics3 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIImpressionAnalytics$$serializer.INSTANCE, sDUIImpressionAnalytics3);
                        i16 |= 16;
                    case 5:
                        str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66302x2.f265857a, str5);
                        i16 |= 32;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i16;
            sDUIImage = sDUIImage2;
            str = str4;
            list = list3;
            sDUITripsAction = sDUITripsAction3;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics3;
            str2 = str5;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIImageTopCard(i14, sDUIImage, str, list, sDUITripsAction, sDUIImpressionAnalytics, str2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIImageTopCard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIImageTopCard.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
