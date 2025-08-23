package com.expedia.bookings.data.sdui.trips;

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

/* compiled from: SDUITripsImageSlimCard.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageSlimCard;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsImageSlimCard$$serializer implements InterfaceC66254n0<SDUITripsImageSlimCard> {

    @NotNull
    public static final SDUITripsImageSlimCard$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsImageSlimCard$$serializer sDUITripsImageSlimCard$$serializer = new SDUITripsImageSlimCard$$serializer();
        INSTANCE = sDUITripsImageSlimCard$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsImageSlimCard", sDUITripsImageSlimCard$$serializer, 13);
        c66231i2.m207728p("primary", false);
        c66231i2.m207728p("secondaries", false);
        c66231i2.m207728p("primaryAction", false);
        c66231i2.m207728p("secondaryAction", false);
        c66231i2.m207728p("badgeList", false);
        c66231i2.m207728p("thumbnail", false);
        c66231i2.m207728p("state", false);
        c66231i2.m207728p("cardIcon", false);
        c66231i2.m207728p("signal", false);
        c66231i2.m207728p("priceAlertToggle", false);
        c66231i2.m207728p("itemPricePrimer", false);
        c66231i2.m207728p("impressionAnalytics", false);
        c66231i2.m207728p("containerTheme", false);
        descriptor = c66231i2;
    }

    private SDUITripsImageSlimCard$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsImageSlimCard.$childSerializers;
        return new InterfaceC56343d[]{C58471a.m182808u(C66302x2.f265857a), C58471a.m182808u(interfaceC56343dArr[1]), C58471a.m182808u(interfaceC56343dArr[2]), C58471a.m182808u(interfaceC56343dArr[3]), C58471a.m182808u(interfaceC56343dArr[4]), C58471a.m182808u(SDUIImage$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[6]), C58471a.m182808u(SDUITripsCardIcon$$serializer.INSTANCE), C58471a.m182808u(SDUITripsSignal$$serializer.INSTANCE), C58471a.m182808u(SDUITripsPriceAlertToggle$$serializer.INSTANCE), C58471a.m182808u(SDUISavedItemPricePrimer$$serializer.INSTANCE), C58471a.m182808u(SDUIImpressionAnalytics$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[12])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsImageSlimCard deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        List list;
        String str;
        SDUIImpressionAnalytics sDUIImpressionAnalytics;
        SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle;
        SDUITripsCardIcon sDUITripsCardIcon;
        SDUISavedItemPricePrimer sDUISavedItemPricePrimer;
        SDUITripsSignal sDUITripsSignal;
        SDUIImage sDUIImage;
        SDUITripsCardState sDUITripsCardState;
        List list2;
        SDUITripsAction sDUITripsAction;
        SDUILayoutTheme sDUILayoutTheme;
        SDUITripsAction sDUITripsAction2;
        String str2;
        int i15;
        SDUILayoutTheme sDUILayoutTheme2;
        SDUILayoutTheme sDUILayoutTheme3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsImageSlimCard.$childSerializers;
        String str3 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66302x2.f265857a, null);
            List list3 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            SDUITripsAction sDUITripsAction3 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            SDUITripsAction sDUITripsAction4 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            List list4 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            SDUIImage sDUIImage2 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIImage$$serializer.INSTANCE, null);
            SDUITripsCardState sDUITripsCardState2 = (SDUITripsCardState) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, interfaceC56343dArr[6], null);
            SDUITripsCardIcon sDUITripsCardIcon2 = (SDUITripsCardIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, SDUITripsCardIcon$$serializer.INSTANCE, null);
            SDUITripsSignal sDUITripsSignal2 = (SDUITripsSignal) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, SDUITripsSignal$$serializer.INSTANCE, null);
            SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle2 = (SDUITripsPriceAlertToggle) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, SDUITripsPriceAlertToggle$$serializer.INSTANCE, null);
            SDUISavedItemPricePrimer sDUISavedItemPricePrimer2 = (SDUISavedItemPricePrimer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 10, SDUISavedItemPricePrimer$$serializer.INSTANCE, null);
            i14 = 8191;
            list = list3;
            sDUIImpressionAnalytics = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 11, SDUIImpressionAnalytics$$serializer.INSTANCE, null);
            str = str4;
            sDUILayoutTheme = (SDUILayoutTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 12, interfaceC56343dArr[12], null);
            sDUISavedItemPricePrimer = sDUISavedItemPricePrimer2;
            sDUITripsPriceAlertToggle = sDUITripsPriceAlertToggle2;
            sDUITripsCardIcon = sDUITripsCardIcon2;
            sDUIImage = sDUIImage2;
            sDUITripsSignal = sDUITripsSignal2;
            sDUITripsCardState = sDUITripsCardState2;
            sDUITripsAction = sDUITripsAction4;
            list2 = list4;
            sDUITripsAction2 = sDUITripsAction3;
        } else {
            int i16 = 12;
            int i17 = 0;
            SDUITripsAction sDUITripsAction5 = null;
            List list5 = null;
            SDUILayoutTheme sDUILayoutTheme4 = null;
            SDUIImpressionAnalytics sDUIImpressionAnalytics2 = null;
            SDUITripsPriceAlertToggle sDUITripsPriceAlertToggle3 = null;
            SDUITripsCardIcon sDUITripsCardIcon3 = null;
            SDUISavedItemPricePrimer sDUISavedItemPricePrimer3 = null;
            int i18 = 6;
            int i19 = 3;
            int i24 = 4;
            int i25 = 2;
            int i26 = 1;
            boolean z14 = true;
            SDUITripsSignal sDUITripsSignal3 = null;
            SDUIImage sDUIImage3 = null;
            SDUITripsCardState sDUITripsCardState3 = null;
            List list6 = null;
            SDUITripsAction sDUITripsAction6 = null;
            while (z14) {
                int i27 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        sDUILayoutTheme4 = sDUILayoutTheme4;
                        sDUITripsAction5 = sDUITripsAction5;
                        i26 = 1;
                        i25 = 2;
                        i19 = 3;
                        i24 = 4;
                        i18 = 6;
                        i17 = i17;
                        i16 = 12;
                    case 0:
                        str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, C66302x2.f265857a, str3);
                        i17 |= 1;
                        sDUILayoutTheme4 = sDUILayoutTheme4;
                        sDUITripsAction5 = sDUITripsAction5;
                        i16 = 12;
                        i26 = 1;
                        i25 = 2;
                        i19 = 3;
                        i24 = 4;
                        i18 = 6;
                    case 1:
                        str2 = str3;
                        int i28 = i17;
                        list5 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i26, interfaceC56343dArr[i26], list5);
                        i15 = i28 | 2;
                        sDUILayoutTheme4 = sDUILayoutTheme4;
                        i16 = 12;
                        i25 = 2;
                        i19 = 3;
                        i24 = 4;
                        i18 = 6;
                        i17 = i15;
                        str3 = str2;
                    case 2:
                        str2 = str3;
                        int i29 = i17;
                        sDUITripsAction5 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i25, interfaceC56343dArr[i25], sDUITripsAction5);
                        i15 = i29 | 4;
                        sDUILayoutTheme4 = sDUILayoutTheme4;
                        i16 = 12;
                        i19 = 3;
                        i24 = 4;
                        i18 = 6;
                        i17 = i15;
                        str3 = str2;
                    case 3:
                        str2 = str3;
                        int i34 = i17;
                        sDUITripsAction6 = (SDUITripsAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i19, interfaceC56343dArr[i19], sDUITripsAction6);
                        i15 = i34 | 8;
                        sDUILayoutTheme4 = sDUILayoutTheme4;
                        i16 = 12;
                        i24 = 4;
                        i18 = 6;
                        i17 = i15;
                        str3 = str2;
                    case 4:
                        str2 = str3;
                        int i35 = i17;
                        sDUILayoutTheme2 = sDUILayoutTheme4;
                        list6 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i24, interfaceC56343dArr[i24], list6);
                        i15 = i35 | 16;
                        sDUILayoutTheme4 = sDUILayoutTheme2;
                        i16 = 12;
                        i18 = 6;
                        i17 = i15;
                        str3 = str2;
                    case 5:
                        str2 = str3;
                        int i36 = i17;
                        sDUILayoutTheme2 = sDUILayoutTheme4;
                        sDUIImage3 = (SDUIImage) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIImage$$serializer.INSTANCE, sDUIImage3);
                        i15 = i36 | 32;
                        sDUILayoutTheme4 = sDUILayoutTheme2;
                        i16 = 12;
                        i18 = 6;
                        i17 = i15;
                        str3 = str2;
                    case 6:
                        str2 = str3;
                        int i37 = i17;
                        sDUILayoutTheme3 = sDUILayoutTheme4;
                        sDUITripsCardState3 = (SDUITripsCardState) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i18, interfaceC56343dArr[i18], sDUITripsCardState3);
                        i15 = i37 | 64;
                        sDUILayoutTheme4 = sDUILayoutTheme3;
                        i16 = 12;
                        i17 = i15;
                        str3 = str2;
                    case 7:
                        str2 = str3;
                        int i38 = i17;
                        sDUILayoutTheme3 = sDUILayoutTheme4;
                        sDUITripsCardIcon3 = (SDUITripsCardIcon) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, SDUITripsCardIcon$$serializer.INSTANCE, sDUITripsCardIcon3);
                        i15 = i38 | 128;
                        sDUILayoutTheme4 = sDUILayoutTheme3;
                        i16 = 12;
                        i17 = i15;
                        str3 = str2;
                    case 8:
                        str2 = str3;
                        int i39 = i17;
                        sDUILayoutTheme3 = sDUILayoutTheme4;
                        sDUITripsSignal3 = (SDUITripsSignal) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, SDUITripsSignal$$serializer.INSTANCE, sDUITripsSignal3);
                        i15 = i39 | 256;
                        sDUILayoutTheme4 = sDUILayoutTheme3;
                        i16 = 12;
                        i17 = i15;
                        str3 = str2;
                    case 9:
                        str2 = str3;
                        int i44 = i17;
                        sDUILayoutTheme3 = sDUILayoutTheme4;
                        sDUITripsPriceAlertToggle3 = (SDUITripsPriceAlertToggle) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 9, SDUITripsPriceAlertToggle$$serializer.INSTANCE, sDUITripsPriceAlertToggle3);
                        i15 = i44 | 512;
                        sDUILayoutTheme4 = sDUILayoutTheme3;
                        i16 = 12;
                        i17 = i15;
                        str3 = str2;
                    case 10:
                        str2 = str3;
                        int i45 = i17;
                        sDUILayoutTheme3 = sDUILayoutTheme4;
                        sDUISavedItemPricePrimer3 = (SDUISavedItemPricePrimer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 10, SDUISavedItemPricePrimer$$serializer.INSTANCE, sDUISavedItemPricePrimer3);
                        i15 = i45 | 1024;
                        sDUILayoutTheme4 = sDUILayoutTheme3;
                        i16 = 12;
                        i17 = i15;
                        str3 = str2;
                    case 11:
                        str2 = str3;
                        int i46 = i17;
                        sDUILayoutTheme3 = sDUILayoutTheme4;
                        sDUIImpressionAnalytics2 = (SDUIImpressionAnalytics) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 11, SDUIImpressionAnalytics$$serializer.INSTANCE, sDUIImpressionAnalytics2);
                        i15 = i46 | 2048;
                        sDUILayoutTheme4 = sDUILayoutTheme3;
                        i16 = 12;
                        i17 = i15;
                        str3 = str2;
                    case 12:
                        str2 = str3;
                        sDUILayoutTheme4 = (SDUILayoutTheme) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i27, interfaceC56343dArr[i27], sDUILayoutTheme4);
                        i17 |= 4096;
                        i16 = i27;
                        str3 = str2;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i17;
            list = list5;
            str = str3;
            sDUIImpressionAnalytics = sDUIImpressionAnalytics2;
            sDUITripsPriceAlertToggle = sDUITripsPriceAlertToggle3;
            sDUITripsCardIcon = sDUITripsCardIcon3;
            sDUISavedItemPricePrimer = sDUISavedItemPricePrimer3;
            sDUITripsSignal = sDUITripsSignal3;
            sDUIImage = sDUIImage3;
            sDUITripsCardState = sDUITripsCardState3;
            list2 = list6;
            sDUITripsAction = sDUITripsAction6;
            sDUILayoutTheme = sDUILayoutTheme4;
            sDUITripsAction2 = sDUITripsAction5;
        }
        int i47 = i14;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsImageSlimCard(i47, str, list, sDUITripsAction2, sDUITripsAction, list2, sDUIImage, sDUITripsCardState, sDUITripsCardIcon, sDUITripsSignal, sDUITripsPriceAlertToggle, sDUISavedItemPricePrimer, sDUIImpressionAnalytics, sDUILayoutTheme, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsImageSlimCard value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsImageSlimCard.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
