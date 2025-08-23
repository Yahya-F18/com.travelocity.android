package com.vacsdk.vacwebsocket.model;

import com.appsflyer.AppsFlyerProperties;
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
import rw3.InterfaceC66254n0;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class ParticipantJoinedEventContent$$serializer implements InterfaceC66254n0<ParticipantJoinedEventContent> {

    @NotNull
    public static final ParticipantJoinedEventContent$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        ParticipantJoinedEventContent$$serializer participantJoinedEventContent$$serializer = new ParticipantJoinedEventContent$$serializer();
        INSTANCE = participantJoinedEventContent$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.ParticipantJoinedEventContent", participantJoinedEventContent$$serializer, 2);
        c66231i2.m207728p(AppsFlyerProperties.CHANNEL, false);
        c66231i2.m207728p("initiator", false);
        descriptor = c66231i2;
    }

    private ParticipantJoinedEventContent$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        return new InterfaceC56343d[]{ChannelRequestModel$$serializer.INSTANCE, C66228i.f265743a};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public ParticipantJoinedEventContent deserialize(@NotNull InterfaceC63335e decoder) {
        Object objMo196946q;
        boolean zMo196951v;
        int i14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        if (interfaceC63333cMo196933c.mo196938i()) {
            objMo196946q = interfaceC63333cMo196933c.mo196946q(descriptor2, 0, ChannelRequestModel$$serializer.INSTANCE, null);
            zMo196951v = interfaceC63333cMo196933c.mo196951v(descriptor2, 1);
            i14 = 3;
        } else {
            boolean z14 = true;
            boolean zMo196951v2 = false;
            int i15 = 0;
            objMo196946q = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    objMo196946q = interfaceC63333cMo196933c.mo196946q(descriptor2, 0, ChannelRequestModel$$serializer.INSTANCE, objMo196946q);
                    i15 |= 1;
                } else {
                    if (iMo196988E != 1) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    zMo196951v2 = interfaceC63333cMo196933c.mo196951v(descriptor2, 1);
                    i15 |= 2;
                }
            }
            zMo196951v = zMo196951v2;
            i14 = i15;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new ParticipantJoinedEventContent(i14, (ChannelRequestModel) objMo196946q, zMo196951v, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull ParticipantJoinedEventContent value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        ParticipantJoinedEventContent.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
