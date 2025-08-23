package com.expedia.bookings.androidcommon.navigation;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import md0.zy4;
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
import rw3.C66281s2;
import rw3.InterfaceC66254n0;

/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/androidcommon/navigation/TripsAction.TripsViewAction.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes3.dex */
public /* synthetic */ class TripsAction$TripsViewAction$$serializer implements InterfaceC66254n0<TripsAction.TripsViewAction> {
    public static final int $stable;

    @NotNull
    public static final TripsAction$TripsViewAction$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        TripsAction$TripsViewAction$$serializer tripsAction$TripsViewAction$$serializer = new TripsAction$TripsViewAction$$serializer();
        INSTANCE = tripsAction$TripsViewAction$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.androidcommon.navigation.TripsAction.TripsViewAction", tripsAction$TripsViewAction$$serializer, 4);
        c66231i2.m207728p("args", false);
        c66231i2.m207728p("deepLinkStackBuilderArgs", false);
        c66231i2.m207728p("openModalContainer", true);
        c66231i2.m207728p("historyUpdate", true);
        descriptor = c66231i2;
    }

    private TripsAction$TripsViewAction$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = TripsAction.TripsViewAction.$childSerializers;
        return new InterfaceC56343d[]{interfaceC56343dArr[0], interfaceC56343dArr[1], C66228i.f265743a, C58471a.m182808u(interfaceC56343dArr[3])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final TripsAction.TripsViewAction deserialize(@NotNull InterfaceC63335e decoder) {
        boolean z14;
        int i14;
        TripsViewArgs tripsViewArgs;
        List list;
        zy4 zy4Var;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = TripsAction.TripsViewAction.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            TripsViewArgs tripsViewArgs2 = (TripsViewArgs) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            List list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
            zy4Var = (zy4) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], null);
            tripsViewArgs = tripsViewArgs2;
            z14 = zMo196951v;
            i14 = 15;
            list = list2;
        } else {
            boolean z15 = true;
            boolean zMo196951v2 = false;
            TripsViewArgs tripsViewArgs3 = null;
            List list3 = null;
            zy4 zy4Var2 = null;
            int i15 = 0;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z15 = false;
                } else if (iMo196988E == 0) {
                    tripsViewArgs3 = (TripsViewArgs) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], tripsViewArgs3);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], list3);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
                    i15 |= 4;
                } else {
                    if (iMo196988E != 3) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    zy4Var2 = (zy4) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, interfaceC56343dArr[3], zy4Var2);
                    i15 |= 8;
                }
            }
            z14 = zMo196951v2;
            i14 = i15;
            tripsViewArgs = tripsViewArgs3;
            list = list3;
            zy4Var = zy4Var2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new TripsAction.TripsViewAction(i14, tripsViewArgs, list, z14, zy4Var, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull TripsAction.TripsViewAction value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        TripsAction.TripsViewAction.write$Self$AndroidCommon_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
