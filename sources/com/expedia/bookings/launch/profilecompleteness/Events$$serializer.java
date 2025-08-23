package com.expedia.bookings.launch.profilecompleteness;

import kotlin.Deprecated;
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
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.InterfaceC66254n0;

/* compiled from: ProfileCompletenessPayloadData.kt */
@kotlin.Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/launch/profilecompleteness/Events.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/launch/profilecompleteness/Events;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/launch/profilecompleteness/Events;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/launch/profilecompleteness/Events;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class Events$$serializer implements InterfaceC66254n0<Events> {
    public static final int $stable;

    @NotNull
    public static final Events$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        Events$$serializer events$$serializer = new Events$$serializer();
        INSTANCE = events$$serializer;
        $stable = 8;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.launch.profilecompleteness.Events", events$$serializer, 6);
        c66231i2.m207728p("user_account_communications.presented", true);
        c66231i2.m207728p("user_account_communications.selected", true);
        c66231i2.m207728p("user_account_communications.closed", true);
        c66231i2.m207728p("user_account_communications_module.closed", true);
        c66231i2.m207728p("user_account_communications.succeeded", true);
        c66231i2.m207728p("user_account_communications.failed", true);
        descriptor = c66231i2;
    }

    private Events$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        UserAccountCommunicationModuleData$$serializer userAccountCommunicationModuleData$$serializer = UserAccountCommunicationModuleData$$serializer.INSTANCE;
        return new InterfaceC56343d[]{C58471a.m182808u(userAccountCommunicationModuleData$$serializer), C58471a.m182808u(userAccountCommunicationModuleData$$serializer), C58471a.m182808u(userAccountCommunicationModuleData$$serializer), C58471a.m182808u(userAccountCommunicationModuleData$$serializer), C58471a.m182808u(userAccountCommunicationModuleData$$serializer), C58471a.m182808u(userAccountCommunicationModuleData$$serializer)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final Events deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData2;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData3;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData4;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData5;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData6;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        int i15 = 5;
        UserAccountCommunicationModuleData userAccountCommunicationModuleData7 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            UserAccountCommunicationModuleData$$serializer userAccountCommunicationModuleData$$serializer = UserAccountCommunicationModuleData$$serializer.INSTANCE;
            UserAccountCommunicationModuleData userAccountCommunicationModuleData8 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, userAccountCommunicationModuleData$$serializer, null);
            UserAccountCommunicationModuleData userAccountCommunicationModuleData9 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, userAccountCommunicationModuleData$$serializer, null);
            UserAccountCommunicationModuleData userAccountCommunicationModuleData10 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, userAccountCommunicationModuleData$$serializer, null);
            UserAccountCommunicationModuleData userAccountCommunicationModuleData11 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, userAccountCommunicationModuleData$$serializer, null);
            UserAccountCommunicationModuleData userAccountCommunicationModuleData12 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, userAccountCommunicationModuleData$$serializer, null);
            userAccountCommunicationModuleData6 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, userAccountCommunicationModuleData$$serializer, null);
            i14 = 63;
            userAccountCommunicationModuleData4 = userAccountCommunicationModuleData11;
            userAccountCommunicationModuleData5 = userAccountCommunicationModuleData12;
            userAccountCommunicationModuleData3 = userAccountCommunicationModuleData10;
            userAccountCommunicationModuleData2 = userAccountCommunicationModuleData9;
            userAccountCommunicationModuleData = userAccountCommunicationModuleData8;
        } else {
            boolean z14 = true;
            int i16 = 0;
            UserAccountCommunicationModuleData userAccountCommunicationModuleData13 = null;
            UserAccountCommunicationModuleData userAccountCommunicationModuleData14 = null;
            UserAccountCommunicationModuleData userAccountCommunicationModuleData15 = null;
            UserAccountCommunicationModuleData userAccountCommunicationModuleData16 = null;
            UserAccountCommunicationModuleData userAccountCommunicationModuleData17 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i15 = 5;
                    case 0:
                        userAccountCommunicationModuleData7 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 0, UserAccountCommunicationModuleData$$serializer.INSTANCE, userAccountCommunicationModuleData7);
                        i16 |= 1;
                        i15 = 5;
                    case 1:
                        userAccountCommunicationModuleData13 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, UserAccountCommunicationModuleData$$serializer.INSTANCE, userAccountCommunicationModuleData13);
                        i16 |= 2;
                    case 2:
                        userAccountCommunicationModuleData14 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, UserAccountCommunicationModuleData$$serializer.INSTANCE, userAccountCommunicationModuleData14);
                        i16 |= 4;
                    case 3:
                        userAccountCommunicationModuleData15 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, UserAccountCommunicationModuleData$$serializer.INSTANCE, userAccountCommunicationModuleData15);
                        i16 |= 8;
                    case 4:
                        userAccountCommunicationModuleData16 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 4, UserAccountCommunicationModuleData$$serializer.INSTANCE, userAccountCommunicationModuleData16);
                        i16 |= 16;
                    case 5:
                        userAccountCommunicationModuleData17 = (UserAccountCommunicationModuleData) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, UserAccountCommunicationModuleData$$serializer.INSTANCE, userAccountCommunicationModuleData17);
                        i16 |= 32;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i16;
            userAccountCommunicationModuleData = userAccountCommunicationModuleData7;
            userAccountCommunicationModuleData2 = userAccountCommunicationModuleData13;
            userAccountCommunicationModuleData3 = userAccountCommunicationModuleData14;
            userAccountCommunicationModuleData4 = userAccountCommunicationModuleData15;
            userAccountCommunicationModuleData5 = userAccountCommunicationModuleData16;
            userAccountCommunicationModuleData6 = userAccountCommunicationModuleData17;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new Events(i14, userAccountCommunicationModuleData, userAccountCommunicationModuleData2, userAccountCommunicationModuleData3, userAccountCommunicationModuleData4, userAccountCommunicationModuleData5, userAccountCommunicationModuleData6, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull Events value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        Events.write$Self$project_travelocityRelease(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
