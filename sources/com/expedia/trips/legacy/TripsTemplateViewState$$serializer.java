package com.expedia.trips.legacy;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.Constants;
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
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: TripsTemplateViewState.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/trips/legacy/TripsTemplateViewState.$serializer", "Lrw3/n0;", "Lcom/expedia/trips/legacy/TripsTemplateViewState;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/trips/legacy/TripsTemplateViewState;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/trips/legacy/TripsTemplateViewState;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes6.dex */
public /* synthetic */ class TripsTemplateViewState$$serializer implements InterfaceC66254n0<TripsTemplateViewState> {
    public static final int $stable;

    @NotNull
    public static final TripsTemplateViewState$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        TripsTemplateViewState$$serializer tripsTemplateViewState$$serializer = new TripsTemplateViewState$$serializer();
        INSTANCE = tripsTemplateViewState$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.trips.legacy.TripsTemplateViewState", tripsTemplateViewState$$serializer, 6);
        c66231i2.m207728p("tripsViewArgs", false);
        c66231i2.m207728p("deeplinkStack", true);
        c66231i2.m207728p("isInModalActivity", true);
        c66231i2.m207728p("refreshing", true);
        c66231i2.m207728p(IdentifiersLandingPage.TEST_TAG_LOADING, true);
        c66231i2.m207728p(Constants.APP_VERSION_COOKIE, true);
        descriptor = c66231i2;
    }

    private TripsTemplateViewState$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = TripsTemplateViewState.$childSerializers;
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[0];
        InterfaceC56343d<?> interfaceC56343d2 = interfaceC56343dArr[1];
        C66228i c66228i = C66228i.f265743a;
        return new InterfaceC56343d[]{interfaceC56343d, interfaceC56343d2, c66228i, c66228i, c66228i, C66302x2.f265857a};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final TripsTemplateViewState deserialize(@NotNull InterfaceC63335e decoder) {
        boolean z14;
        boolean z15;
        boolean z16;
        int i14;
        TripsViewArgs tripsViewArgs;
        List list;
        String strMo196948s;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = TripsTemplateViewState.$childSerializers;
        int i15 = 5;
        int i16 = 0;
        if (interfaceC63333cMo196933c.mo196938i()) {
            TripsViewArgs tripsViewArgs2 = (TripsViewArgs) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            List list2 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
            boolean zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 3);
            boolean zMo196951v3 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 4);
            list = list2;
            tripsViewArgs = tripsViewArgs2;
            strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 5);
            z14 = zMo196951v2;
            z15 = zMo196951v3;
            z16 = zMo196951v;
            i14 = 63;
        } else {
            int i17 = 1;
            boolean zMo196951v4 = false;
            boolean zMo196951v5 = false;
            int i18 = 0;
            TripsViewArgs tripsViewArgs3 = null;
            List list3 = null;
            String strMo196948s2 = null;
            boolean zMo196951v6 = false;
            while (i17 != 0) {
                int i19 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        i16 = i19;
                        i17 = i16;
                        i15 = 5;
                    case 0:
                        tripsViewArgs3 = (TripsViewArgs) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i19, interfaceC56343dArr[i19], tripsViewArgs3);
                        i18 |= 1;
                        i16 = i19;
                        i15 = 5;
                    case 1:
                        list3 = (List) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 1, interfaceC56343dArr[1], list3);
                        i18 |= 2;
                        i16 = i19;
                    case 2:
                        zMo196951v5 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 2);
                        i18 |= 4;
                        i16 = i19;
                    case 3:
                        zMo196951v4 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 3);
                        i18 |= 8;
                        i16 = i19;
                    case 4:
                        zMo196951v6 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 4);
                        i18 |= 16;
                        i16 = i19;
                    case 5:
                        strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, i15);
                        i18 |= 32;
                        i16 = i19;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            z14 = zMo196951v4;
            z15 = zMo196951v6;
            z16 = zMo196951v5;
            i14 = i18;
            tripsViewArgs = tripsViewArgs3;
            list = list3;
            strMo196948s = strMo196948s2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new TripsTemplateViewState(i14, tripsViewArgs, list, z16, z14, z15, strMo196948s, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull TripsTemplateViewState value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        TripsTemplateViewState.write$Self$trips_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
