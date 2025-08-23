package com.expedia.trips.legacy;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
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
import rw3.C66228i;
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: TripTemplateBlockState.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/trips/legacy/TripTemplateBlockState.$serializer", "Lrw3/n0;", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/trips/legacy/TripTemplateBlockState;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/trips/legacy/TripTemplateBlockState;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes6.dex */
public /* synthetic */ class TripTemplateBlockState$$serializer implements InterfaceC66254n0<TripTemplateBlockState> {
    public static final int $stable;

    @NotNull
    public static final TripTemplateBlockState$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        TripTemplateBlockState$$serializer tripTemplateBlockState$$serializer = new TripTemplateBlockState$$serializer();
        INSTANCE = tripTemplateBlockState$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.trips.legacy.TripTemplateBlockState", tripTemplateBlockState$$serializer, 7);
        c66231i2.m207728p("tripsViewArgs", false);
        c66231i2.m207728p("deeplinkStack", true);
        c66231i2.m207728p("required", true);
        c66231i2.m207728p("refreshing", true);
        c66231i2.m207728p(IdentifiersLandingPage.TEST_TAG_LOADING, true);
        c66231i2.m207728p("isInModalActivity", true);
        c66231i2.m207728p("batchKey", true);
        descriptor = c66231i2;
    }

    private TripTemplateBlockState$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = TripTemplateBlockState.$childSerializers;
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[0];
        InterfaceC56343d<?> interfaceC56343d2 = interfaceC56343dArr[1];
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(C66302x2.f265857a);
        C66228i c66228i = C66228i.f265743a;
        return new InterfaceC56343d[]{interfaceC56343d, interfaceC56343d2, c66228i, c66228i, c66228i, c66228i, interfaceC56343dM182808u};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final TripTemplateBlockState deserialize(@NotNull InterfaceC63335e decoder) {
        boolean z14;
        String str;
        List list;
        boolean z15;
        boolean z16;
        boolean z17;
        int i14;
        TripsViewArgs tripsViewArgs;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = TripTemplateBlockState.$childSerializers;
        int i15 = 6;
        int i16 = 5;
        if (interfaceC63333cMo196933c.mo196938i()) {
            TripsViewArgs tripsViewArgs2 = (TripsViewArgs) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            List list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
            boolean zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 3);
            boolean zMo196951v3 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 4);
            boolean zMo196951v4 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 5);
            list = list2;
            tripsViewArgs = tripsViewArgs2;
            str = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 6, C66302x2.f265857a, null);
            z14 = zMo196951v4;
            z15 = zMo196951v2;
            z16 = zMo196951v3;
            z17 = zMo196951v;
            i14 = 127;
        } else {
            int i17 = 1;
            boolean z18 = true;
            boolean zMo196951v5 = false;
            boolean zMo196951v6 = false;
            boolean zMo196951v7 = false;
            int i18 = 0;
            String str2 = null;
            TripsViewArgs tripsViewArgs3 = null;
            boolean zMo196951v8 = false;
            List list3 = null;
            while (z18) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z18 = false;
                        i17 = 1;
                        i16 = 5;
                    case 0:
                        tripsViewArgs3 = (TripsViewArgs) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], tripsViewArgs3);
                        i18 |= 1;
                        i17 = 1;
                        i15 = 6;
                        i16 = 5;
                    case 1:
                        list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i17, interfaceC56343dArr[i17], list3);
                        i18 |= 2;
                        i15 = 6;
                        i16 = 5;
                    case 2:
                        zMo196951v7 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
                        i18 |= 4;
                    case 3:
                        zMo196951v8 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 3);
                        i18 |= 8;
                    case 4:
                        zMo196951v6 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 4);
                        i18 |= 16;
                    case 5:
                        zMo196951v5 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, i16);
                        i18 |= 32;
                    case 6:
                        str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, C66302x2.f265857a, str2);
                        i18 |= 64;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            z14 = zMo196951v5;
            str = str2;
            list = list3;
            z15 = zMo196951v8;
            z16 = zMo196951v6;
            z17 = zMo196951v7;
            i14 = i18;
            tripsViewArgs = tripsViewArgs3;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new TripTemplateBlockState(i14, tripsViewArgs, list, z17, z15, z16, z14, str, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull TripTemplateBlockState value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        TripTemplateBlockState.write$Self$trips_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
