package com.expedia.bookings.egtnl;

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
import rw3.C66228i;
import rw3.C66231i2;
import rw3.C66296w0;
import rw3.InterfaceC66254n0;

/* compiled from: ExperimentMetadata.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/egtnl/Instance.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/egtnl/Instance;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/egtnl/Instance;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/egtnl/Instance;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class Instance$$serializer implements InterfaceC66254n0<Instance> {
    public static final int $stable;

    @NotNull
    public static final Instance$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        Instance$$serializer instance$$serializer = new Instance$$serializer();
        INSTANCE = instance$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.egtnl.Instance", instance$$serializer, 5);
        c66231i2.m207728p("instanceId", false);
        c66231i2.m207728p("runTypeId", false);
        c66231i2.m207728p("pause", false);
        c66231i2.m207728p("aborted", false);
        c66231i2.m207728p("treatments", false);
        descriptor = c66231i2;
    }

    private Instance$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?> interfaceC56343d = Instance.$childSerializers[4];
        C66296w0 c66296w0 = C66296w0.f265848a;
        C66228i c66228i = C66228i.f265743a;
        return new InterfaceC56343d[]{c66296w0, c66296w0, c66228i, c66228i, interfaceC56343d};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final Instance deserialize(@NotNull InterfaceC63335e decoder) {
        int iMo196924B;
        boolean z14;
        boolean z15;
        int i14;
        int i15;
        List list;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = Instance.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 0);
            int iMo196924B2 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 1);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
            boolean zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 3);
            list = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], null);
            z14 = zMo196951v2;
            z15 = zMo196951v;
            i14 = 31;
            i15 = iMo196924B2;
        } else {
            boolean z16 = true;
            iMo196924B = 0;
            boolean zMo196951v3 = false;
            int i16 = 0;
            int iMo196924B3 = 0;
            List list2 = null;
            boolean zMo196951v4 = false;
            while (z16) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z16 = false;
                } else if (iMo196988E == 0) {
                    iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 0);
                    i16 |= 1;
                } else if (iMo196988E == 1) {
                    iMo196924B3 = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 1);
                    i16 |= 2;
                } else if (iMo196988E == 2) {
                    zMo196951v3 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
                    i16 |= 4;
                } else if (iMo196988E == 3) {
                    zMo196951v4 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 3);
                    i16 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 4, interfaceC56343dArr[4], list2);
                    i16 |= 16;
                }
            }
            z14 = zMo196951v4;
            z15 = zMo196951v3;
            i14 = i16;
            i15 = iMo196924B3;
            list = list2;
        }
        int i17 = iMo196924B;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new Instance(i14, i17, i15, z15, z14, list, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull Instance value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        Instance.write$Self$project_travelocityRelease(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
