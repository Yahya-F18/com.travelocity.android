package com.vacsdk.vacwebsocket.model;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Map;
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
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/Message.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/Message;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/Message;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/Message;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class Message$$serializer implements InterfaceC66254n0<Message> {

    @NotNull
    public static final Message$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        Message$$serializer message$$serializer = new Message$$serializer();
        INSTANCE = message$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.Message", message$$serializer, 12);
        c66231i2.m207728p("messageId", false);
        c66231i2.m207728p(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, false);
        c66231i2.m207728p("author", false);
        c66231i2.m207728p("authorChannel", false);
        c66231i2.m207728p("partnerId", false);
        c66231i2.m207728p("data", false);
        c66231i2.m207728p("meta", false);
        c66231i2.m207728p("mentionedParticipants", true);
        c66231i2.m207728p("destination", true);
        c66231i2.m207728p(C20314k.a.f69536h, true);
        c66231i2.m207728p("referenceMessageId", true);
        c66231i2.m207728p("originalAuthor", true);
        descriptor = c66231i2;
    }

    private Message$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = Message.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, c66302x2, c66302x2, c66302x2, MessageData$$serializer.INSTANCE, MessageMeta$$serializer.INSTANCE, C58471a.m182808u(interfaceC56343dArr[7]), C58471a.m182808u(MessageDestination$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[9]), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public Message deserialize(@NotNull InterfaceC63335e decoder) {
        Object objMo196952w;
        Object objMo196946q;
        String str;
        Object objMo196952w2;
        Object objMo196952w3;
        Object objMo196952w4;
        int i14;
        Object objMo196946q2;
        String strMo196948s;
        String strMo196948s2;
        String strMo196948s3;
        Object objMo196952w5;
        String strMo196948s4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        InterfaceC56343d[] interfaceC56343dArr = Message.$childSerializers;
        String strMo196948s5 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s6 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
            strMo196948s4 = interfaceC63333cMo196933c.mo196948s(descriptor2, 2);
            strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
            strMo196948s3 = interfaceC63333cMo196933c.mo196948s(descriptor2, 4);
            Object objMo196946q3 = interfaceC63333cMo196933c.mo196946q(descriptor2, 5, MessageData$$serializer.INSTANCE, null);
            objMo196946q2 = interfaceC63333cMo196933c.mo196946q(descriptor2, 6, MessageMeta$$serializer.INSTANCE, null);
            objMo196952w5 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, interfaceC56343dArr[7], null);
            objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 8, MessageDestination$$serializer.INSTANCE, null);
            objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, interfaceC56343dArr[9], null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            Object objMo196952w6 = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, c66302x2, null);
            objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 11, c66302x2, null);
            i14 = 4095;
            objMo196946q = objMo196946q3;
            objMo196952w = objMo196952w6;
            str = strMo196948s6;
        } else {
            int i15 = 11;
            Object objMo196952w7 = null;
            objMo196952w = null;
            Object objMo196952w8 = null;
            Object objMo196952w9 = null;
            Object objMo196952w10 = null;
            String strMo196948s7 = null;
            String strMo196948s8 = null;
            String strMo196948s9 = null;
            String strMo196948s10 = null;
            int i16 = 7;
            boolean z14 = true;
            int i17 = 0;
            Object objMo196946q4 = null;
            objMo196946q = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                switch (iMo196988E) {
                    case -1:
                        z14 = false;
                        i16 = 7;
                    case 0:
                        i17 |= 1;
                        strMo196948s5 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                        i15 = 11;
                        i16 = 7;
                    case 1:
                        strMo196948s7 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
                        i17 |= 2;
                        i15 = 11;
                        i16 = 7;
                    case 2:
                        strMo196948s8 = interfaceC63333cMo196933c.mo196948s(descriptor2, 2);
                        i17 |= 4;
                        i15 = 11;
                        i16 = 7;
                    case 3:
                        strMo196948s9 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
                        i17 |= 8;
                        i15 = 11;
                        i16 = 7;
                    case 4:
                        strMo196948s10 = interfaceC63333cMo196933c.mo196948s(descriptor2, 4);
                        i17 |= 16;
                        i15 = 11;
                        i16 = 7;
                    case 5:
                        objMo196946q = interfaceC63333cMo196933c.mo196946q(descriptor2, 5, MessageData$$serializer.INSTANCE, objMo196946q);
                        i17 |= 32;
                        i15 = 11;
                        i16 = 7;
                    case 6:
                        objMo196946q4 = interfaceC63333cMo196933c.mo196946q(descriptor2, 6, MessageMeta$$serializer.INSTANCE, objMo196946q4);
                        i17 |= 64;
                        i15 = 11;
                        i16 = 7;
                    case 7:
                        objMo196952w10 = interfaceC63333cMo196933c.mo196952w(descriptor2, i16, interfaceC56343dArr[i16], objMo196952w10);
                        i17 |= 128;
                        i15 = 11;
                    case 8:
                        objMo196952w8 = interfaceC63333cMo196933c.mo196952w(descriptor2, 8, MessageDestination$$serializer.INSTANCE, objMo196952w8);
                        i17 |= 256;
                        i15 = 11;
                    case 9:
                        objMo196952w9 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, interfaceC56343dArr[9], objMo196952w9);
                        i17 |= 512;
                    case 10:
                        objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, C66302x2.f265857a, objMo196952w);
                        i17 |= 1024;
                    case 11:
                        objMo196952w7 = interfaceC63333cMo196933c.mo196952w(descriptor2, i15, C66302x2.f265857a, objMo196952w7);
                        i17 |= 2048;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            str = strMo196948s5;
            objMo196952w2 = objMo196952w7;
            objMo196952w3 = objMo196952w8;
            objMo196952w4 = objMo196952w9;
            i14 = i17;
            objMo196946q2 = objMo196946q4;
            strMo196948s = strMo196948s7;
            strMo196948s2 = strMo196948s9;
            strMo196948s3 = strMo196948s10;
            objMo196952w5 = objMo196952w10;
            strMo196948s4 = strMo196948s8;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new Message(i14, str, strMo196948s, strMo196948s4, strMo196948s2, strMo196948s3, (MessageData) objMo196946q, (MessageMeta) objMo196946q2, (ArrayList) objMo196952w5, (MessageDestination) objMo196952w3, (Map) objMo196952w4, (String) objMo196952w, (String) objMo196952w2, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull Message value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        Message.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
