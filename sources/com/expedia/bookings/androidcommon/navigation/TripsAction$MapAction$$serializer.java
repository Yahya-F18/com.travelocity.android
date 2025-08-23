package com.expedia.bookings.androidcommon.navigation;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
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
import rw3.C66249m0;
import rw3.C66296w0;
import rw3.InterfaceC66254n0;

/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/androidcommon/navigation/TripsAction.MapAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$MapAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/androidcommon/navigation/TripsAction$MapAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/androidcommon/navigation/TripsAction$MapAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class TripsAction$MapAction$$serializer implements InterfaceC66254n0<TripsAction.MapAction> {
    public static final int $stable;

    @NotNull
    public static final TripsAction$MapAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        TripsAction$MapAction$$serializer tripsAction$MapAction$$serializer = new TripsAction$MapAction$$serializer();
        INSTANCE = tripsAction$MapAction$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.androidcommon.navigation.TripsAction.MapAction", tripsAction$MapAction$$serializer, 3);
        c66231i2.m207728p(C20311h.a.f69492b, false);
        c66231i2.m207728p(C20311h.a.f69493c, false);
        c66231i2.m207728p("zoom", false);
        descriptor = c66231i2;
    }

    private TripsAction$MapAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66249m0 c66249m0 = C66249m0.f265788a;
        return new InterfaceC56343d[]{c66249m0, c66249m0, C66296w0.f265848a};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final TripsAction.MapAction deserialize(@NotNull InterfaceC63335e decoder) {
        float fMo196954z;
        int iMo196924B;
        float f14;
        int i14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        if (interfaceC63333cMo196933c.mo196938i()) {
            fMo196954z = interfaceC63333cMo196933c.mo196954z(interfaceC61517f, 0);
            float fMo196954z2 = interfaceC63333cMo196933c.mo196954z(interfaceC61517f, 1);
            iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
            f14 = fMo196954z2;
            i14 = 7;
        } else {
            fMo196954z = 0.0f;
            float fMo196954z3 = 0.0f;
            boolean z14 = true;
            int iMo196924B2 = 0;
            int i15 = 0;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    fMo196954z = interfaceC63333cMo196933c.mo196954z(interfaceC61517f, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    fMo196954z3 = interfaceC63333cMo196933c.mo196954z(interfaceC61517f, 1);
                    i15 |= 2;
                } else {
                    if (iMo196988E != 2) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    iMo196924B2 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 2);
                    i15 |= 4;
                }
            }
            iMo196924B = iMo196924B2;
            f14 = fMo196954z3;
            i14 = i15;
        }
        float f15 = fMo196954z;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new TripsAction.MapAction(i14, f15, f14, iMo196924B, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull TripsAction.MapAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        TripsAction.MapAction.write$Self$AndroidCommon_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
