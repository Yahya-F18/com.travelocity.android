package com.expedia.trips.local.itinbuilder;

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
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: TripItinBuilderPreferencesEntity.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity.$serializer", "Lrw3/n0;", "Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/trips/local/itinbuilder/TripItinBuilderPreferencesEntity;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes6.dex */
public /* synthetic */ class TripItinBuilderPreferencesEntity$$serializer implements InterfaceC66254n0<TripItinBuilderPreferencesEntity> {
    public static final int $stable;

    @NotNull
    public static final TripItinBuilderPreferencesEntity$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        TripItinBuilderPreferencesEntity$$serializer tripItinBuilderPreferencesEntity$$serializer = new TripItinBuilderPreferencesEntity$$serializer();
        INSTANCE = tripItinBuilderPreferencesEntity$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.trips.local.itinbuilder.TripItinBuilderPreferencesEntity", tripItinBuilderPreferencesEntity$$serializer, 3);
        c66231i2.m207728p("userId", false);
        c66231i2.m207728p("tripId", false);
        c66231i2.m207728p("preferences", false);
        descriptor = c66231i2;
    }

    private TripItinBuilderPreferencesEntity$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, TripItinBuilderPreferences$$serializer.INSTANCE};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final TripItinBuilderPreferencesEntity deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        String str2;
        TripItinBuilderPreferences tripItinBuilderPreferences;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
            str = strMo196948s2;
            tripItinBuilderPreferences = (TripItinBuilderPreferences) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, TripItinBuilderPreferences$$serializer.INSTANCE, null);
            str2 = strMo196948s3;
            i14 = 7;
        } else {
            boolean z14 = true;
            int i15 = 0;
            String strMo196948s4 = null;
            TripItinBuilderPreferences tripItinBuilderPreferences2 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    strMo196948s = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    strMo196948s4 = interfaceC63333cMo196933c.mo196948s(interfaceC61517f, 1);
                    i15 |= 2;
                } else {
                    if (iMo196988E != 2) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    tripItinBuilderPreferences2 = (TripItinBuilderPreferences) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 2, TripItinBuilderPreferences$$serializer.INSTANCE, tripItinBuilderPreferences2);
                    i15 |= 4;
                }
            }
            i14 = i15;
            str = strMo196948s;
            str2 = strMo196948s4;
            tripItinBuilderPreferences = tripItinBuilderPreferences2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new TripItinBuilderPreferencesEntity(i14, str, str2, tripItinBuilderPreferences, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull TripItinBuilderPreferencesEntity value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        TripItinBuilderPreferencesEntity.write$Self$trips_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
