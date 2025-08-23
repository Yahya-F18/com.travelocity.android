package com.expedia.bookings.data.sdui.trips;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63333c;
import qw3.InterfaceC63334d;
import qw3.InterfaceC63335e;
import qw3.InterfaceC63336f;
import rw3.C66231i2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsFlexContainer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsFlexContainer.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainer;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainer;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainer;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsFlexContainer$$serializer implements InterfaceC66254n0<SDUITripsFlexContainer> {

    @NotNull
    public static final SDUITripsFlexContainer$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsFlexContainer$$serializer sDUITripsFlexContainer$$serializer = new SDUITripsFlexContainer$$serializer();
        INSTANCE = sDUITripsFlexContainer$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainer", sDUITripsFlexContainer$$serializer, 5);
        c66231i2.m207728p(LayoutFlexElement.JSON_PROPERTY_ALIGN_ITEMS, false);
        c66231i2.m207728p(LayoutFlexElement.JSON_PROPERTY_DIRECTION, false);
        c66231i2.m207728p("elements", false);
        c66231i2.m207728p(LayoutFlexElement.JSON_PROPERTY_JUSTIFY_CONTENT, false);
        c66231i2.m207728p(LayoutFlexElement.JSON_PROPERTY_WRAP, false);
        descriptor = c66231i2;
    }

    private SDUITripsFlexContainer$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsFlexContainer.$childSerializers;
        return new InterfaceC56343d[]{interfaceC56343dArr[0], interfaceC56343dArr[1], interfaceC56343dArr[2], interfaceC56343dArr[3], interfaceC56343dArr[4]};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsFlexContainer deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUIFlexAlignItems sDUIFlexAlignItems;
        SDUIFlexDirection sDUIFlexDirection;
        List list;
        SDUIFlexJustifyContent sDUIFlexJustifyContent;
        SDUIFlexWrap sDUIFlexWrap;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsFlexContainer.$childSerializers;
        int i15 = 0;
        SDUIFlexAlignItems sDUIFlexAlignItems2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIFlexAlignItems sDUIFlexAlignItems3 = (SDUIFlexAlignItems) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            SDUIFlexDirection sDUIFlexDirection2 = (SDUIFlexDirection) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            List list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            SDUIFlexJustifyContent sDUIFlexJustifyContent2 = (SDUIFlexJustifyContent) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            sDUIFlexWrap = (SDUIFlexWrap) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            sDUIFlexAlignItems = sDUIFlexAlignItems3;
            sDUIFlexJustifyContent = sDUIFlexJustifyContent2;
            i14 = 31;
            list = list2;
            sDUIFlexDirection = sDUIFlexDirection2;
        } else {
            int i16 = 1;
            int i17 = 0;
            SDUIFlexDirection sDUIFlexDirection3 = null;
            List list3 = null;
            SDUIFlexJustifyContent sDUIFlexJustifyContent3 = null;
            SDUIFlexWrap sDUIFlexWrap2 = null;
            while (i16 != 0) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                int i18 = i15;
                if (iMo196988E == -1) {
                    i15 = i18;
                    i16 = i15;
                } else if (iMo196988E != 0) {
                    if (iMo196988E == 1) {
                        sDUIFlexDirection3 = (SDUIFlexDirection) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], sDUIFlexDirection3);
                        i17 |= 2;
                    } else if (iMo196988E == 2) {
                        list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], list3);
                        i17 |= 4;
                    } else if (iMo196988E == 3) {
                        sDUIFlexJustifyContent3 = (SDUIFlexJustifyContent) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 3, interfaceC56343dArr[3], sDUIFlexJustifyContent3);
                        i17 |= 8;
                    } else {
                        if (iMo196988E != 4) {
                            throw new UnknownFieldException(iMo196988E);
                        }
                        sDUIFlexWrap2 = (SDUIFlexWrap) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], sDUIFlexWrap2);
                        i17 |= 16;
                    }
                    i15 = i18;
                } else {
                    sDUIFlexAlignItems2 = (SDUIFlexAlignItems) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i18, interfaceC56343dArr[i18], sDUIFlexAlignItems2);
                    i17 |= 1;
                    i15 = i18;
                }
            }
            i14 = i17;
            sDUIFlexAlignItems = sDUIFlexAlignItems2;
            sDUIFlexDirection = sDUIFlexDirection3;
            list = list3;
            sDUIFlexJustifyContent = sDUIFlexJustifyContent3;
            sDUIFlexWrap = sDUIFlexWrap2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsFlexContainer(i14, sDUIFlexAlignItems, sDUIFlexDirection, list, sDUIFlexJustifyContent, sDUIFlexWrap, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsFlexContainer value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsFlexContainer.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
