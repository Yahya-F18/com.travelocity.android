package com.expedia.bookings.egtnl;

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
import rw3.C66296w0;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: ExperimentMetadata.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/egtnl/ExperimentMetadata.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/egtnl/ExperimentMetadata;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/egtnl/ExperimentMetadata;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/egtnl/ExperimentMetadata;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class ExperimentMetadata$$serializer implements InterfaceC66254n0<ExperimentMetadata> {
    public static final int $stable;

    @NotNull
    public static final ExperimentMetadata$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        ExperimentMetadata$$serializer experimentMetadata$$serializer = new ExperimentMetadata$$serializer();
        INSTANCE = experimentMetadata$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.egtnl.ExperimentMetadata", experimentMetadata$$serializer, 7);
        c66231i2.m207728p("id", false);
        c66231i2.m207728p("multiExperimentId", false);
        c66231i2.m207728p("friendlyName", false);
        c66231i2.m207728p("organization", false);
        c66231i2.m207728p("team", false);
        c66231i2.m207728p("instance", false);
        c66231i2.m207728p("isActive", false);
        descriptor = c66231i2;
    }

    private ExperimentMetadata$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        C66296w0 c66296w0 = C66296w0.f265848a;
        return new InterfaceC56343d[]{c66296w0, C58471a.m182808u(c66296w0), C58471a.m182808u(C66302x2.f265857a), C58471a.m182808u(Organization$$serializer.INSTANCE), C58471a.m182808u(Team$$serializer.INSTANCE), C58471a.m182808u(Instance$$serializer.INSTANCE), C66228i.f265743a};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final ExperimentMetadata deserialize(@NotNull InterfaceC63335e decoder) {
        int iMo196924B;
        Instance instance;
        boolean zMo196951v;
        int i14;
        Integer num;
        String str;
        Organization organization;
        Team team;
        boolean z14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        int i15 = 6;
        if (interfaceC63333cMo196933c.mo196938i()) {
            iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 0);
            Integer num2 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66296w0.f265848a, null);
            String str2 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, null);
            Organization organization2 = (Organization) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, Organization$$serializer.INSTANCE, null);
            Team team2 = (Team) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, Team$$serializer.INSTANCE, null);
            Instance instance2 = (Instance) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, Instance$$serializer.INSTANCE, null);
            zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 6);
            instance = instance2;
            organization = organization2;
            team = team2;
            str = str2;
            num = num2;
            i14 = 127;
        } else {
            boolean z15 = true;
            iMo196924B = 0;
            int i16 = 0;
            Integer num3 = null;
            String str3 = null;
            Organization organization3 = null;
            Team team3 = null;
            boolean zMo196951v2 = false;
            Instance instance3 = null;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                    case 0:
                        z14 = true;
                        iMo196924B = interfaceC63333cMo196933c.mo196924B(interfaceC61517f, 0);
                        i16 |= 1;
                        i15 = 6;
                    case 1:
                        z14 = true;
                        num3 = (Integer) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, C66296w0.f265848a, num3);
                        i16 |= 2;
                        i15 = 6;
                    case 2:
                        str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str3);
                        i16 |= 4;
                    case 3:
                        organization3 = (Organization) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, Organization$$serializer.INSTANCE, organization3);
                        i16 |= 8;
                    case 4:
                        team3 = (Team) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, Team$$serializer.INSTANCE, team3);
                        i16 |= 16;
                    case 5:
                        instance3 = (Instance) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, Instance$$serializer.INSTANCE, instance3);
                        i16 |= 32;
                    case 6:
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, i15);
                        i16 |= 64;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            instance = instance3;
            zMo196951v = zMo196951v2;
            i14 = i16;
            num = num3;
            str = str3;
            organization = organization3;
            team = team3;
        }
        int i17 = iMo196924B;
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new ExperimentMetadata(i14, i17, num, str, organization, team, instance, zMo196951v, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull ExperimentMetadata value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        ExperimentMetadata.write$Self$project_travelocityRelease(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
