package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams;
import com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams$$serializer;
import com.expedia.bookings.data.sdui.SDUIPageInfo;
import com.expedia.bookings.data.sdui.SDUIPageInfo$$serializer;
import com.expedia.cars.utils.Navigation;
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
import rw3.C66225h1;
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.InterfaceC66254n0;

/* compiled from: SDUITripsView.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/trips/SDUITripsView.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUITripsView$$serializer implements InterfaceC66254n0<SDUITripsView> {

    @NotNull
    public static final SDUITripsView$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUITripsView$$serializer sDUITripsView$$serializer = new SDUITripsView$$serializer();
        INSTANCE = sDUITripsView$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.trips.SDUITripsView", sDUITripsView$$serializer, 9);
        c66231i2.m207728p("elements", false);
        c66231i2.m207728p("header", false);
        c66231i2.m207728p("fab", false);
        c66231i2.m207728p(Navigation.CAR_SEARCH_PARAMS, false);
        c66231i2.m207728p("rafBanner", false);
        c66231i2.m207728p("prefetchOperations", false);
        c66231i2.m207728p("status", false);
        c66231i2.m207728p("surveyInputInfo", true);
        c66231i2.m207728p("creationTimestamp", true);
        descriptor = c66231i2;
    }

    private SDUITripsView$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUITripsView.$childSerializers;
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[0];
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(SDUITripsViewHeader$$serializer.INSTANCE);
        InterfaceC56343d<?> interfaceC56343dM182808u2 = C58471a.m182808u(interfaceC56343dArr[2]);
        SDUIInlineNotificationQueryParams$$serializer sDUIInlineNotificationQueryParams$$serializer = SDUIInlineNotificationQueryParams$$serializer.INSTANCE;
        return new InterfaceC56343d[]{interfaceC56343d, interfaceC56343dM182808u, interfaceC56343dM182808u2, C58471a.m182808u(sDUIInlineNotificationQueryParams$$serializer), C58471a.m182808u(sDUIInlineNotificationQueryParams$$serializer), C58471a.m182808u(interfaceC56343dArr[5]), C58471a.m182808u(interfaceC56343dArr[6]), C58471a.m182808u(SDUIPageInfo$$serializer.INSTANCE), C58471a.m182808u(C66225h1.f265738a)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUITripsView deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        SDUITripsResponseStatus sDUITripsResponseStatus;
        SDUIPageInfo sDUIPageInfo;
        Long l14;
        List list;
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams;
        SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams2;
        List list2;
        SDUITripsViewHeader sDUITripsViewHeader;
        List list3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUITripsView.$childSerializers;
        int i15 = 7;
        int i16 = 6;
        List list4 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            List list5 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            SDUITripsViewHeader sDUITripsViewHeader2 = (SDUITripsViewHeader) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUITripsViewHeader$$serializer.INSTANCE, null);
            List list6 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            SDUIInlineNotificationQueryParams$$serializer sDUIInlineNotificationQueryParams$$serializer = SDUIInlineNotificationQueryParams$$serializer.INSTANCE;
            SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams3 = (SDUIInlineNotificationQueryParams) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, sDUIInlineNotificationQueryParams$$serializer, null);
            SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams4 = (SDUIInlineNotificationQueryParams) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, sDUIInlineNotificationQueryParams$$serializer, null);
            List list7 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, interfaceC56343dArr[5], null);
            sDUITripsResponseStatus = (SDUITripsResponseStatus) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, interfaceC56343dArr[6], null);
            list2 = list5;
            sDUIPageInfo = (SDUIPageInfo) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 7, SDUIPageInfo$$serializer.INSTANCE, null);
            sDUIInlineNotificationQueryParams2 = sDUIInlineNotificationQueryParams3;
            l14 = (Long) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, C66225h1.f265738a, null);
            sDUIInlineNotificationQueryParams = sDUIInlineNotificationQueryParams4;
            i14 = 511;
            list = list7;
            list3 = list6;
            sDUITripsViewHeader = sDUITripsViewHeader2;
        } else {
            int i17 = 5;
            int i18 = 2;
            boolean z14 = true;
            int i19 = 0;
            SDUITripsResponseStatus sDUITripsResponseStatus2 = null;
            SDUIPageInfo sDUIPageInfo2 = null;
            Long l15 = null;
            List list8 = null;
            SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams5 = null;
            SDUIInlineNotificationQueryParams sDUIInlineNotificationQueryParams6 = null;
            SDUITripsViewHeader sDUITripsViewHeader3 = null;
            List list9 = null;
            while (z14) {
                int i24 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i15 = 7;
                        i16 = 6;
                        i18 = 2;
                        i17 = 5;
                    case 0:
                        list4 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], list4);
                        i19 |= 1;
                        i15 = 7;
                        i16 = 6;
                        i18 = 2;
                        i17 = 5;
                    case 1:
                        sDUITripsViewHeader3 = (SDUITripsViewHeader) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, SDUITripsViewHeader$$serializer.INSTANCE, sDUITripsViewHeader3);
                        i19 |= 2;
                        i15 = 7;
                        i16 = 6;
                        i18 = 2;
                        i17 = 5;
                    case 2:
                        list9 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i18, interfaceC56343dArr[i18], list9);
                        i19 |= 4;
                        i15 = 7;
                        i16 = 6;
                        i17 = 5;
                    case 3:
                        sDUIInlineNotificationQueryParams6 = (SDUIInlineNotificationQueryParams) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUIInlineNotificationQueryParams$$serializer.INSTANCE, sDUIInlineNotificationQueryParams6);
                        i19 |= 8;
                        i15 = 7;
                        i16 = 6;
                        i17 = 5;
                    case 4:
                        sDUIInlineNotificationQueryParams5 = (SDUIInlineNotificationQueryParams) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, SDUIInlineNotificationQueryParams$$serializer.INSTANCE, sDUIInlineNotificationQueryParams5);
                        i19 |= 16;
                        i15 = 7;
                        i16 = 6;
                        i17 = 5;
                    case 5:
                        list8 = (List) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i17, interfaceC56343dArr[i17], list8);
                        i19 |= 32;
                        i15 = 7;
                        i16 = 6;
                    case 6:
                        sDUITripsResponseStatus2 = (SDUITripsResponseStatus) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i24, interfaceC56343dArr[i24], sDUITripsResponseStatus2);
                        i19 |= 64;
                        i16 = i24;
                        i15 = 7;
                    case 7:
                        sDUIPageInfo2 = (SDUIPageInfo) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, SDUIPageInfo$$serializer.INSTANCE, sDUIPageInfo2);
                        i19 |= 128;
                        i16 = i24;
                    case 8:
                        l15 = (Long) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 8, C66225h1.f265738a, l15);
                        i19 |= 256;
                        i16 = i24;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i19;
            sDUITripsResponseStatus = sDUITripsResponseStatus2;
            sDUIPageInfo = sDUIPageInfo2;
            l14 = l15;
            list = list8;
            sDUIInlineNotificationQueryParams = sDUIInlineNotificationQueryParams5;
            sDUIInlineNotificationQueryParams2 = sDUIInlineNotificationQueryParams6;
            list2 = list4;
            sDUITripsViewHeader = sDUITripsViewHeader3;
            list3 = list9;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUITripsView(i14, list2, sDUITripsViewHeader, list3, sDUIInlineNotificationQueryParams2, sDUIInlineNotificationQueryParams, list, sDUITripsResponseStatus, sDUIPageInfo, l14, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUITripsView value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUITripsView.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
