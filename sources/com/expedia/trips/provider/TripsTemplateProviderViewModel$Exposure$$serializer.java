package com.expedia.trips.provider;

import com.expedia.trips.provider.TripsTemplateProviderViewModel;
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
import rw3.C66225h1;
import rw3.C66228i;
import rw3.C66231i2;
import rw3.InterfaceC66254n0;

/* compiled from: TripsTemplateProviderViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/trips/provider/TripsTemplateProviderViewModel.Exposure.$serializer", "Lrw3/n0;", "Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/trips/provider/TripsTemplateProviderViewModel$Exposure;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes6.dex */
public /* synthetic */ class TripsTemplateProviderViewModel$Exposure$$serializer implements InterfaceC66254n0<TripsTemplateProviderViewModel.Exposure> {
    public static final int $stable;

    @NotNull
    public static final TripsTemplateProviderViewModel$Exposure$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        TripsTemplateProviderViewModel$Exposure$$serializer tripsTemplateProviderViewModel$Exposure$$serializer = new TripsTemplateProviderViewModel$Exposure$$serializer();
        INSTANCE = tripsTemplateProviderViewModel$Exposure$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.trips.provider.TripsTemplateProviderViewModel.Exposure", tripsTemplateProviderViewModel$Exposure$$serializer, 3);
        c66231i2.m207728p("id", false);
        c66231i2.m207728p("bucket", false);
        c66231i2.m207728p("shouldLogExposure", false);
        descriptor = c66231i2;
    }

    private TripsTemplateProviderViewModel$Exposure$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66225h1 c66225h1 = C66225h1.f265738a;
        return new InterfaceC56343d[]{c66225h1, c66225h1, C66228i.f265743a};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final TripsTemplateProviderViewModel.Exposure deserialize(@NotNull InterfaceC63335e decoder) {
        boolean zMo196951v;
        int i14;
        long j14;
        long j15;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        if (interfaceC63333cMo196933c.mo196938i()) {
            long jMo196940k = interfaceC63333cMo196933c.mo196940k(interfaceC61517f, 0);
            long jMo196940k2 = interfaceC63333cMo196933c.mo196940k(interfaceC61517f, 1);
            zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
            i14 = 7;
            j14 = jMo196940k;
            j15 = jMo196940k2;
        } else {
            boolean z14 = true;
            zMo196951v = false;
            long jMo196940k3 = 0;
            int i15 = 0;
            long jMo196940k4 = 0;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    jMo196940k4 = interfaceC63333cMo196933c.mo196940k(interfaceC61517f, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    jMo196940k3 = interfaceC63333cMo196933c.mo196940k(interfaceC61517f, 1);
                    i15 |= 2;
                } else {
                    if (iMo196988E != 2) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
                    i15 |= 4;
                }
            }
            i14 = i15;
            j14 = jMo196940k4;
            j15 = jMo196940k3;
        }
        boolean z15 = zMo196951v;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new TripsTemplateProviderViewModel.Exposure(i14, j14, j15, z15, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull TripsTemplateProviderViewModel.Exposure value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        TripsTemplateProviderViewModel.Exposure.write$Self$trips_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
