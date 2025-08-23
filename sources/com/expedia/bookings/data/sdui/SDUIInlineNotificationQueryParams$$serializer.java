package com.expedia.bookings.data.sdui;

import com.expedia.cars.utils.CarConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import md0.af2;
import md0.xx1;
import md0.zl2;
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

/* compiled from: SDUIInlineNotificationQueryParams.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/SDUIInlineNotificationQueryParams;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIInlineNotificationQueryParams$$serializer implements InterfaceC66254n0<SDUIInlineNotificationQueryParams> {

    @NotNull
    public static final SDUIInlineNotificationQueryParams$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIInlineNotificationQueryParams$$serializer sDUIInlineNotificationQueryParams$$serializer = new SDUIInlineNotificationQueryParams$$serializer();
        INSTANCE = sDUIInlineNotificationQueryParams$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.SDUIInlineNotificationQueryParams", sDUIInlineNotificationQueryParams$$serializer, 5);
        c66231i2.m207728p(CarConstants.KEY_FUNNEL_LOCATION, false);
        c66231i2.m207728p("lob", false);
        c66231i2.m207728p("notificationLocation", false);
        c66231i2.m207728p("context", false);
        c66231i2.m207728p("optionalPageId", false);
        descriptor = c66231i2;
    }

    private SDUIInlineNotificationQueryParams$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUIInlineNotificationQueryParams.$childSerializers;
        return new InterfaceC56343d[]{interfaceC56343dArr[0], interfaceC56343dArr[1], interfaceC56343dArr[2], C58471a.m182808u(SDUICustomerNotificationContext$$serializer.INSTANCE), C58471a.m182808u(C66302x2.f265857a)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIInlineNotificationQueryParams deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        zl2 zl2Var;
        xx1 xx1Var;
        af2 af2Var;
        SDUICustomerNotificationContext sDUICustomerNotificationContext;
        String str;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIInlineNotificationQueryParams.$childSerializers;
        int i15 = 0;
        zl2 zl2Var2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            zl2 zl2Var3 = (zl2) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            xx1 xx1Var2 = (xx1) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            af2Var = (af2) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], null);
            zl2Var = zl2Var3;
            sDUICustomerNotificationContext = (SDUICustomerNotificationContext) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUICustomerNotificationContext$$serializer.INSTANCE, null);
            str = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66302x2.f265857a, null);
            i14 = 31;
            xx1Var = xx1Var2;
        } else {
            int i16 = 1;
            int i17 = 0;
            xx1 xx1Var3 = null;
            af2 af2Var2 = null;
            SDUICustomerNotificationContext sDUICustomerNotificationContext2 = null;
            String str2 = null;
            while (i16 != 0) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                int i18 = i15;
                if (iMo196988E == -1) {
                    i15 = i18;
                    i16 = i15;
                } else if (iMo196988E != 0) {
                    if (iMo196988E == 1) {
                        xx1Var3 = (xx1) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], xx1Var3);
                        i17 |= 2;
                    } else if (iMo196988E == 2) {
                        af2Var2 = (af2) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, interfaceC56343dArr[2], af2Var2);
                        i17 |= 4;
                    } else if (iMo196988E == 3) {
                        sDUICustomerNotificationContext2 = (SDUICustomerNotificationContext) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, SDUICustomerNotificationContext$$serializer.INSTANCE, sDUICustomerNotificationContext2);
                        i17 |= 8;
                    } else {
                        if (iMo196988E != 4) {
                            throw new UnknownFieldException(iMo196988E);
                        }
                        str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, C66302x2.f265857a, str2);
                        i17 |= 16;
                    }
                    i15 = i18;
                } else {
                    zl2Var2 = (zl2) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i18, interfaceC56343dArr[i18], zl2Var2);
                    i17 |= 1;
                    i15 = i18;
                }
            }
            i14 = i17;
            zl2Var = zl2Var2;
            xx1Var = xx1Var3;
            af2Var = af2Var2;
            sDUICustomerNotificationContext = sDUICustomerNotificationContext2;
            str = str2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIInlineNotificationQueryParams(i14, zl2Var, xx1Var, af2Var, sDUICustomerNotificationContext, str, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIInlineNotificationQueryParams value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIInlineNotificationQueryParams.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
