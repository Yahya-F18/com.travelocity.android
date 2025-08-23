package com.expedia.bookings.data.packages;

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
import rw3.C66296w0;
import rw3.InterfaceC66254n0;

/* compiled from: MultiItemSearchContext.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/packages/CarRentalDateTime.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/packages/CarRentalDateTime;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/packages/CarRentalDateTime;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class CarRentalDateTime$$serializer implements InterfaceC66254n0<CarRentalDateTime> {

    @NotNull
    public static final CarRentalDateTime$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        CarRentalDateTime$$serializer carRentalDateTime$$serializer = new CarRentalDateTime$$serializer();
        INSTANCE = carRentalDateTime$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.packages.CarRentalDateTime", carRentalDateTime$$serializer, 6);
        c66231i2.m207728p("year", false);
        c66231i2.m207728p("month", false);
        c66231i2.m207728p("day", false);
        c66231i2.m207728p("hour", false);
        c66231i2.m207728p("minute", false);
        c66231i2.m207728p("second", false);
        descriptor = c66231i2;
    }

    private CarRentalDateTime$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66296w0 c66296w0 = C66296w0.f265848a;
        return new InterfaceC56343d[]{c66296w0, c66296w0, c66296w0, c66296w0, c66296w0, c66296w0};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final CarRentalDateTime deserialize(@NotNull InterfaceC63335e decoder) {
        int iMo196924B;
        int iMo196924B2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        if (interfaceC63333cMo196933c.mo196938i()) {
            iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 0);
            int iMo196924B3 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 1);
            int iMo196924B4 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
            int iMo196924B5 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 3);
            int iMo196924B6 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 4);
            iMo196924B2 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 5);
            i14 = iMo196924B5;
            i15 = iMo196924B6;
            i16 = iMo196924B4;
            i17 = iMo196924B3;
            i18 = 63;
        } else {
            boolean z14 = true;
            iMo196924B = 0;
            int iMo196924B7 = 0;
            int iMo196924B8 = 0;
            int iMo196924B9 = 0;
            int iMo196924B10 = 0;
            int iMo196924B11 = 0;
            int i19 = 0;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        continue;
                    case 0:
                        iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 0);
                        i19 |= 1;
                        continue;
                    case 1:
                        iMo196924B11 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 1);
                        i19 |= 2;
                        break;
                    case 2:
                        iMo196924B10 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
                        i19 |= 4;
                        break;
                    case 3:
                        iMo196924B8 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 3);
                        i19 |= 8;
                        break;
                    case 4:
                        iMo196924B9 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 4);
                        i19 |= 16;
                        break;
                    case 5:
                        iMo196924B7 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 5);
                        i19 |= 32;
                        break;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            iMo196924B2 = iMo196924B7;
            i14 = iMo196924B8;
            i15 = iMo196924B9;
            i16 = iMo196924B10;
            i17 = iMo196924B11;
            i18 = i19;
        }
        int i24 = iMo196924B;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new CarRentalDateTime(i18, i24, i17, i16, i14, i15, iMo196924B2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull CarRentalDateTime value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        CarRentalDateTime.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
