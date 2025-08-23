package com.vacsdk.vacwebsocket.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import okio.Segment;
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
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/CPCEEvent.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class CPCEEvent$$serializer implements InterfaceC66254n0<CPCEEvent> {

    @NotNull
    public static final CPCEEvent$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        CPCEEvent$$serializer cPCEEvent$$serializer = new CPCEEvent$$serializer();
        INSTANCE = cPCEEvent$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.CPCEEvent", cPCEEvent$$serializer, 14);
        c66231i2.m207728p(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, false);
        c66231i2.m207728p("eventId", false);
        c66231i2.m207728p("ssoLogin", true);
        c66231i2.m207728p("trigger", true);
        c66231i2.m207728p("triggerTime", false);
        c66231i2.m207728p("clientSessionId", false);
        c66231i2.m207728p("recipient", false);
        c66231i2.m207728p("haystackHeaders", true);
        c66231i2.m207728p("participant", true);
        c66231i2.m207728p("typingIndicator", true);
        c66231i2.m207728p(GrowthMobileProviderImpl.MESSAGE, true);
        c66231i2.m207728p(C20312i.f69494e, true);
        c66231i2.m207728p("event", true);
        c66231i2.m207728p("conversation", true);
        descriptor = c66231i2;
    }

    private CPCEEvent$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = CPCEEvent.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), c66302x2, C58471a.m182808u(c66302x2), Recipient$$serializer.INSTANCE, C58471a.m182808u(HaystackHeaders$$serializer.INSTANCE), C58471a.m182808u(Participant$$serializer.INSTANCE), C58471a.m182808u(TypingIndicator$$serializer.INSTANCE), C58471a.m182808u(Message$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[11]), C58471a.m182808u(Event$$serializer.INSTANCE), C58471a.m182808u(Conversation$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public CPCEEvent deserialize(@NotNull InterfaceC63335e decoder) {
        Object objMo196952w;
        Object objMo196952w2;
        Object objMo196952w3;
        Object objMo196952w4;
        Object objMo196952w5;
        int i14;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        String str2;
        Object obj5;
        Object obj6;
        String str3;
        InterfaceC56343d[] interfaceC56343dArr;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        InterfaceC56343d[] interfaceC56343dArr2 = CPCEEvent.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
            C66302x2 c66302x2 = C66302x2.f265857a;
            Object objMo196952w6 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, c66302x2, null);
            Object objMo196952w7 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, c66302x2, null);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(descriptor2, 4);
            Object objMo196952w8 = interfaceC63333cMo196933c.mo196952w(descriptor2, 5, c66302x2, null);
            Object objMo196946q = interfaceC63333cMo196933c.mo196946q(descriptor2, 6, Recipient$$serializer.INSTANCE, null);
            Object objMo196952w9 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, HaystackHeaders$$serializer.INSTANCE, null);
            Object objMo196952w10 = interfaceC63333cMo196933c.mo196952w(descriptor2, 8, Participant$$serializer.INSTANCE, null);
            Object objMo196952w11 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, TypingIndicator$$serializer.INSTANCE, null);
            Object objMo196952w12 = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, Message$$serializer.INSTANCE, null);
            Object objMo196952w13 = interfaceC63333cMo196933c.mo196952w(descriptor2, 11, interfaceC56343dArr2[11], null);
            i14 = 16383;
            obj5 = objMo196952w7;
            str = strMo196948s2;
            obj6 = objMo196952w10;
            str3 = strMo196948s;
            obj2 = objMo196946q;
            objMo196952w4 = objMo196952w11;
            objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 12, Event$$serializer.INSTANCE, null);
            obj3 = objMo196952w13;
            obj = objMo196952w6;
            str2 = strMo196948s3;
            objMo196952w5 = objMo196952w9;
            objMo196952w3 = objMo196952w12;
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 13, Conversation$$serializer.INSTANCE, null);
            obj4 = objMo196952w8;
        } else {
            boolean z14 = true;
            Object objMo196952w14 = null;
            objMo196952w = null;
            objMo196952w2 = null;
            objMo196952w3 = null;
            objMo196952w4 = null;
            Object objMo196952w15 = null;
            Object objMo196946q2 = null;
            Object objMo196952w16 = null;
            objMo196952w5 = null;
            Object objMo196952w17 = null;
            String strMo196948s4 = null;
            String strMo196948s5 = null;
            String strMo196948s6 = null;
            i14 = 0;
            Object objMo196952w18 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                switch (iMo196988E) {
                    case -1:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        z14 = false;
                        break;
                    case 0:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        strMo196948s4 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                        i14 |= 1;
                        break;
                    case 1:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        strMo196948s5 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
                        i14 |= 2;
                        break;
                    case 2:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w18 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, C66302x2.f265857a, objMo196952w18);
                        i14 |= 4;
                        break;
                    case 3:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w14 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, C66302x2.f265857a, objMo196952w14);
                        i14 |= 8;
                        break;
                    case 4:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        strMo196948s6 = interfaceC63333cMo196933c.mo196948s(descriptor2, 4);
                        i14 |= 16;
                        break;
                    case 5:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w17 = interfaceC63333cMo196933c.mo196952w(descriptor2, 5, C66302x2.f265857a, objMo196952w17);
                        i14 |= 32;
                        break;
                    case 6:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196946q2 = interfaceC63333cMo196933c.mo196946q(descriptor2, 6, Recipient$$serializer.INSTANCE, objMo196946q2);
                        i14 |= 64;
                        break;
                    case 7:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w5 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, HaystackHeaders$$serializer.INSTANCE, objMo196952w5);
                        i14 |= 128;
                        break;
                    case 8:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w15 = interfaceC63333cMo196933c.mo196952w(descriptor2, 8, Participant$$serializer.INSTANCE, objMo196952w15);
                        i14 |= 256;
                        break;
                    case 9:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, TypingIndicator$$serializer.INSTANCE, objMo196952w4);
                        i14 |= 512;
                        break;
                    case 10:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, Message$$serializer.INSTANCE, objMo196952w3);
                        i14 |= 1024;
                        break;
                    case 11:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w16 = interfaceC63333cMo196933c.mo196952w(descriptor2, 11, interfaceC56343dArr[11], objMo196952w16);
                        i14 |= 2048;
                        break;
                    case 12:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 12, Event$$serializer.INSTANCE, objMo196952w2);
                        i14 |= 4096;
                        break;
                    case 13:
                        objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 13, Conversation$$serializer.INSTANCE, objMo196952w);
                        i14 |= Segment.SIZE;
                        interfaceC56343dArr2 = interfaceC56343dArr2;
                        continue;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
                interfaceC56343dArr2 = interfaceC56343dArr;
            }
            obj = objMo196952w18;
            obj2 = objMo196946q2;
            obj3 = objMo196952w16;
            obj4 = objMo196952w17;
            str = strMo196948s5;
            str2 = strMo196948s6;
            obj5 = objMo196952w14;
            obj6 = objMo196952w15;
            str3 = strMo196948s4;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new CPCEEvent(i14, str3, str, (String) obj, (String) obj5, str2, (String) obj4, (Recipient) obj2, (HaystackHeaders) objMo196952w5, (Participant) obj6, (TypingIndicator) objMo196952w4, (Message) objMo196952w3, (ArrayList) obj3, (Event) objMo196952w2, (Conversation) objMo196952w, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull CPCEEvent value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        CPCEEvent.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
