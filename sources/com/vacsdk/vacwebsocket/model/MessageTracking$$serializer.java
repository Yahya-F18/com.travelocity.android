package com.vacsdk.vacwebsocket.model;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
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
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.C66296w0;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/MessageTracking.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/MessageTracking;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class MessageTracking$$serializer implements InterfaceC66254n0<MessageTracking> {

    @NotNull
    public static final MessageTracking$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        MessageTracking$$serializer messageTracking$$serializer = new MessageTracking$$serializer();
        INSTANCE = messageTracking$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.MessageTracking", messageTracking$$serializer, 5);
        c66231i2.m207728p("id", false);
        c66231i2.m207728p(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, false);
        c66231i2.m207728p("partnerId", true);
        c66231i2.m207728p("participantId", false);
        c66231i2.m207728p("unreadMessageCount", true);
        descriptor = c66231i2;
    }

    private MessageTracking$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, C58471a.m182808u(c66302x2), c66302x2, C58471a.m182808u(C66296w0.f265848a)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public MessageTracking deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        String str2;
        Object objMo196952w;
        String str3;
        Object objMo196952w2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, C66302x2.f265857a, null);
            String strMo196948s4 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
            objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, C66296w0.f265848a, null);
            str = strMo196948s2;
            str3 = strMo196948s4;
            str2 = strMo196948s3;
            i14 = 31;
        } else {
            boolean z14 = true;
            int i15 = 0;
            String strMo196948s5 = null;
            Object objMo196952w3 = null;
            String strMo196948s6 = null;
            Object objMo196952w4 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    strMo196948s5 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, C66302x2.f265857a, objMo196952w3);
                    i15 |= 4;
                } else if (iMo196988E == 3) {
                    strMo196948s6 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
                    i15 |= 8;
                } else {
                    if (iMo196988E != 4) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, C66296w0.f265848a, objMo196952w4);
                    i15 |= 16;
                }
            }
            i14 = i15;
            str = strMo196948s;
            str2 = strMo196948s5;
            objMo196952w = objMo196952w3;
            str3 = strMo196948s6;
            objMo196952w2 = objMo196952w4;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new MessageTracking(i14, str, str2, (String) objMo196952w, str3, (Integer) objMo196952w2, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull MessageTracking value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        MessageTracking.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
