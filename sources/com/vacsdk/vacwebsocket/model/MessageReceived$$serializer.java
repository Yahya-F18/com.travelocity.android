package com.vacsdk.vacwebsocket.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/MessageReceived.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/MessageReceived;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class MessageReceived$$serializer implements InterfaceC66254n0<MessageReceived> {

    @NotNull
    public static final MessageReceived$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        MessageReceived$$serializer messageReceived$$serializer = new MessageReceived$$serializer();
        INSTANCE = messageReceived$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.MessageReceived", messageReceived$$serializer, 7);
        c66231i2.m207728p("messageId", true);
        c66231i2.m207728p(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, false);
        c66231i2.m207728p("partnerId", false);
        c66231i2.m207728p("messageAuthor", false);
        c66231i2.m207728p("messageAuthorChannel", true);
        c66231i2.m207728p("timeStamp", false);
        c66231i2.m207728p(GrowthMobileProviderImpl.MESSAGE, false);
        descriptor = c66231i2;
    }

    private MessageReceived$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{C58471a.m182808u(c66302x2), c66302x2, c66302x2, c66302x2, C58471a.m182808u(c66302x2), c66302x2, Message$$serializer.INSTANCE};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public MessageReceived deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        Object objMo196946q;
        String str;
        String str2;
        String str3;
        Object objMo196952w;
        String str4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        int i15 = 6;
        int i16 = 5;
        Object objMo196952w2 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            C66302x2 c66302x2 = C66302x2.f265857a;
            Object objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 0, c66302x2, null);
            String strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 2);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, c66302x2, null);
            String strMo196948s4 = interfaceC63333cMo196933c.mo196948s(descriptor2, 5);
            objMo196946q = interfaceC63333cMo196933c.mo196946q(descriptor2, 6, Message$$serializer.INSTANCE, null);
            str2 = strMo196948s2;
            str = strMo196948s;
            str4 = strMo196948s4;
            objMo196952w2 = objMo196952w3;
            str3 = strMo196948s3;
            i14 = 127;
        } else {
            boolean z14 = true;
            int i17 = 0;
            Object objMo196946q2 = null;
            String strMo196948s5 = null;
            String strMo196948s6 = null;
            String strMo196948s7 = null;
            Object objMo196952w4 = null;
            String strMo196948s8 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i16 = 5;
                    case 0:
                        objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 0, C66302x2.f265857a, objMo196952w2);
                        i17 |= 1;
                        i15 = 6;
                        i16 = 5;
                    case 1:
                        strMo196948s5 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
                        i17 |= 2;
                    case 2:
                        strMo196948s6 = interfaceC63333cMo196933c.mo196948s(descriptor2, 2);
                        i17 |= 4;
                    case 3:
                        strMo196948s7 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
                        i17 |= 8;
                    case 4:
                        objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, C66302x2.f265857a, objMo196952w4);
                        i17 |= 16;
                    case 5:
                        strMo196948s8 = interfaceC63333cMo196933c.mo196948s(descriptor2, i16);
                        i17 |= 32;
                    case 6:
                        objMo196946q2 = interfaceC63333cMo196933c.mo196946q(descriptor2, i15, Message$$serializer.INSTANCE, objMo196946q2);
                        i17 |= 64;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            i14 = i17;
            objMo196946q = objMo196946q2;
            str = strMo196948s5;
            str2 = strMo196948s6;
            str3 = strMo196948s7;
            objMo196952w = objMo196952w4;
            str4 = strMo196948s8;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new MessageReceived(i14, (String) objMo196952w2, str, str2, str3, (String) objMo196952w, str4, (Message) objMo196946q, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull MessageReceived value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        MessageReceived.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
