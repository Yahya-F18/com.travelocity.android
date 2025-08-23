package com.vacsdk.vacwebsocket.model;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import nw3.InterfaceC56343d;
import okhttp3.internal.http2.Http2;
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
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/MessageData.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/MessageData;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/MessageData;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/MessageData;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class MessageData$$serializer implements InterfaceC66254n0<MessageData> {

    @NotNull
    public static final MessageData$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        MessageData$$serializer messageData$$serializer = new MessageData$$serializer();
        INSTANCE = messageData$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.MessageData", messageData$$serializer, 16);
        c66231i2.m207728p("messageType", false);
        c66231i2.m207728p(TextNodeElement.JSON_PROPERTY_TEXT, false);
        c66231i2.m207728p("actions", true);
        c66231i2.m207728p("attachments", true);
        c66231i2.m207728p("items", true);
        c66231i2.m207728p("mediaType", true);
        c66231i2.m207728p("payload", true);
        c66231i2.m207728p("email", true);
        c66231i2.m207728p("richCard", true);
        c66231i2.m207728p("voice", true);
        c66231i2.m207728p(CancelUrlParams.intent, true);
        c66231i2.m207728p("layout", true);
        c66231i2.m207728p(Navigation.CAR_SEARCH_PARAMS, true);
        c66231i2.m207728p("cards", true);
        c66231i2.m207728p("version", true);
        c66231i2.m207728p("flags", false);
        descriptor = c66231i2;
    }

    private MessageData$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = MessageData.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, C58471a.m182808u(interfaceC56343dArr[2]), C58471a.m182808u(interfaceC56343dArr[3]), C58471a.m182808u(interfaceC56343dArr[4]), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(MessageEmail$$serializer.INSTANCE), C58471a.m182808u(interfaceC56343dArr[8]), C58471a.m182808u(MessageVoice$$serializer.INSTANCE), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(interfaceC56343dArr[12]), C58471a.m182808u(interfaceC56343dArr[13]), C58471a.m182808u(c66302x2), MessageFlags$$serializer.INSTANCE};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public MessageData deserialize(@NotNull InterfaceC63335e decoder) {
        Object obj;
        Object obj2;
        int i14;
        Object objMo196952w;
        Object objMo196952w2;
        Object objMo196952w3;
        Object obj3;
        Object obj4;
        String str;
        Object objMo196946q;
        String str2;
        Object objMo196952w4;
        Object objMo196952w5;
        Object objMo196952w6;
        Object objMo196952w7;
        Object objMo196952w8;
        Object objMo196952w9;
        String str3;
        int i15;
        Object obj5;
        Object obj6;
        Object obj7;
        int i16;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        InterfaceC56343d[] interfaceC56343dArr = MessageData.$childSerializers;
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
            objMo196952w7 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, interfaceC56343dArr[2], null);
            Object objMo196952w10 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, interfaceC56343dArr[3], null);
            objMo196952w9 = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, interfaceC56343dArr[4], null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            objMo196952w6 = interfaceC63333cMo196933c.mo196952w(descriptor2, 5, c66302x2, null);
            objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 6, c66302x2, null);
            objMo196952w8 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, MessageEmail$$serializer.INSTANCE, null);
            objMo196952w5 = interfaceC63333cMo196933c.mo196952w(descriptor2, 8, interfaceC56343dArr[8], null);
            objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, MessageVoice$$serializer.INSTANCE, null);
            objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, c66302x2, null);
            Object objMo196952w11 = interfaceC63333cMo196933c.mo196952w(descriptor2, 11, c66302x2, null);
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 12, interfaceC56343dArr[12], null);
            Object objMo196952w12 = interfaceC63333cMo196933c.mo196952w(descriptor2, 13, interfaceC56343dArr[13], null);
            Object objMo196952w13 = interfaceC63333cMo196933c.mo196952w(descriptor2, 14, c66302x2, null);
            objMo196946q = interfaceC63333cMo196933c.mo196946q(descriptor2, 15, MessageFlags$$serializer.INSTANCE, null);
            obj = objMo196952w13;
            str = strMo196948s3;
            str2 = strMo196948s2;
            obj2 = objMo196952w12;
            i14 = 65535;
            obj3 = objMo196952w11;
            obj4 = objMo196952w10;
        } else {
            int i17 = 0;
            int i18 = 4;
            int i19 = 2;
            Object objMo196952w14 = null;
            Object objMo196946q2 = null;
            Object objMo196952w15 = null;
            Object objMo196952w16 = null;
            Object objMo196952w17 = null;
            Object objMo196952w18 = null;
            Object objMo196952w19 = null;
            Object objMo196952w20 = null;
            Object objMo196952w21 = null;
            Object objMo196952w22 = null;
            Object obj12 = null;
            String strMo196948s4 = null;
            boolean z14 = true;
            int i24 = 3;
            int i25 = 8;
            Object objMo196952w23 = null;
            Object objMo196952w24 = null;
            Object objMo196952w25 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                switch (iMo196988E) {
                    case -1:
                        str3 = strMo196948s;
                        i15 = i17;
                        z14 = false;
                        objMo196952w14 = objMo196952w14;
                        objMo196946q2 = objMo196946q2;
                        i19 = 2;
                        i24 = 3;
                        i18 = 4;
                        i25 = 8;
                        i17 = i15;
                        strMo196948s = str3;
                    case 0:
                        obj5 = obj12;
                        objMo196952w14 = objMo196952w14;
                        objMo196946q2 = objMo196946q2;
                        i19 = 2;
                        i24 = 3;
                        i18 = 4;
                        i25 = 8;
                        i17 |= 1;
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                        obj12 = obj5;
                    case 1:
                        str3 = strMo196948s;
                        int i26 = i17;
                        obj6 = objMo196946q2;
                        strMo196948s4 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
                        i15 = i26 | 2;
                        i19 = i19;
                        objMo196952w14 = objMo196952w14;
                        objMo196946q2 = obj6;
                        i24 = 3;
                        i18 = 4;
                        i25 = 8;
                        i17 = i15;
                        strMo196948s = str3;
                    case 2:
                        str3 = strMo196948s;
                        Object obj13 = obj12;
                        int i27 = i17;
                        obj6 = objMo196946q2;
                        Object obj14 = objMo196952w17;
                        int i28 = i19;
                        objMo196952w17 = interfaceC63333cMo196933c.mo196952w(descriptor2, i28, interfaceC56343dArr[i19], obj14);
                        i15 = i27 | 4;
                        i19 = i28;
                        objMo196952w14 = objMo196952w14;
                        obj12 = obj13;
                        objMo196946q2 = obj6;
                        i24 = 3;
                        i18 = 4;
                        i25 = 8;
                        i17 = i15;
                        strMo196948s = str3;
                    case 3:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        objMo196952w14 = interfaceC63333cMo196933c.mo196952w(descriptor2, i24, interfaceC56343dArr[i24], objMo196952w14);
                        i16 = i17 | 8;
                        objMo196952w17 = objMo196952w17;
                        objMo196946q2 = objMo196946q2;
                        i18 = 4;
                        i25 = 8;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 4:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i29 = i17;
                        obj8 = objMo196946q2;
                        obj9 = objMo196952w17;
                        objMo196952w23 = interfaceC63333cMo196933c.mo196952w(descriptor2, i18, interfaceC56343dArr[i18], objMo196952w23);
                        i16 = i29 | 16;
                        objMo196952w17 = obj9;
                        objMo196946q2 = obj8;
                        i25 = 8;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 5:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i34 = i17;
                        obj8 = objMo196946q2;
                        obj9 = objMo196952w17;
                        objMo196952w16 = interfaceC63333cMo196933c.mo196952w(descriptor2, 5, C66302x2.f265857a, objMo196952w16);
                        i16 = i34 | 32;
                        objMo196952w17 = obj9;
                        objMo196946q2 = obj8;
                        i25 = 8;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 6:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i35 = i17;
                        obj8 = objMo196946q2;
                        obj9 = objMo196952w17;
                        objMo196952w24 = interfaceC63333cMo196933c.mo196952w(descriptor2, 6, C66302x2.f265857a, objMo196952w24);
                        i16 = i35 | 64;
                        objMo196952w17 = obj9;
                        objMo196946q2 = obj8;
                        i25 = 8;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 7:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i36 = i17;
                        obj8 = objMo196946q2;
                        obj9 = objMo196952w17;
                        objMo196952w15 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, MessageEmail$$serializer.INSTANCE, objMo196952w15);
                        i16 = i36 | 128;
                        objMo196952w17 = obj9;
                        objMo196946q2 = obj8;
                        i25 = 8;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 8:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i37 = i17;
                        obj10 = objMo196946q2;
                        obj11 = objMo196952w17;
                        objMo196952w21 = interfaceC63333cMo196933c.mo196952w(descriptor2, i25, interfaceC56343dArr[i25], objMo196952w21);
                        i16 = i37 | 256;
                        objMo196952w17 = obj11;
                        objMo196946q2 = obj10;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 9:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i38 = i17;
                        obj10 = objMo196946q2;
                        obj11 = objMo196952w17;
                        objMo196952w20 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, MessageVoice$$serializer.INSTANCE, objMo196952w20);
                        i16 = i38 | 512;
                        objMo196952w17 = obj11;
                        objMo196946q2 = obj10;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 10:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i39 = i17;
                        obj10 = objMo196946q2;
                        obj11 = objMo196952w17;
                        objMo196952w19 = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, C66302x2.f265857a, objMo196952w19);
                        i16 = i39 | 1024;
                        objMo196952w17 = obj11;
                        objMo196946q2 = obj10;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 11:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i44 = i17;
                        obj10 = objMo196946q2;
                        obj11 = objMo196952w17;
                        objMo196952w25 = interfaceC63333cMo196933c.mo196952w(descriptor2, 11, C66302x2.f265857a, objMo196952w25);
                        i16 = i44 | 2048;
                        objMo196952w17 = obj11;
                        objMo196946q2 = obj10;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 12:
                        str3 = strMo196948s;
                        obj7 = obj12;
                        int i45 = i17;
                        obj10 = objMo196946q2;
                        obj11 = objMo196952w17;
                        objMo196952w18 = interfaceC63333cMo196933c.mo196952w(descriptor2, 12, interfaceC56343dArr[12], objMo196952w18);
                        i16 = i45 | 4096;
                        objMo196952w17 = obj11;
                        objMo196946q2 = obj10;
                        i17 = i16;
                        obj12 = obj7;
                        strMo196948s = str3;
                    case 13:
                        String str4 = strMo196948s;
                        int i46 = i17;
                        Object obj15 = objMo196946q2;
                        obj5 = obj12;
                        objMo196952w22 = interfaceC63333cMo196933c.mo196952w(descriptor2, 13, interfaceC56343dArr[13], objMo196952w22);
                        i17 = i46 | Segment.SIZE;
                        objMo196946q2 = obj15;
                        objMo196952w17 = objMo196952w17;
                        strMo196948s = str4;
                        obj12 = obj5;
                    case 14:
                        str3 = strMo196948s;
                        int i47 = i17;
                        Object obj16 = objMo196946q2;
                        Object objMo196952w26 = interfaceC63333cMo196933c.mo196952w(descriptor2, 14, C66302x2.f265857a, obj12);
                        i15 = i47 | Http2.INITIAL_MAX_FRAME_SIZE;
                        objMo196952w17 = objMo196952w17;
                        obj12 = objMo196952w26;
                        objMo196946q2 = obj16;
                        i17 = i15;
                        strMo196948s = str3;
                    case 15:
                        objMo196946q2 = interfaceC63333cMo196933c.mo196946q(descriptor2, 15, MessageFlags$$serializer.INSTANCE, objMo196946q2);
                        i17 |= 32768;
                        strMo196948s = strMo196948s;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            Object obj17 = objMo196952w14;
            String str5 = strMo196948s;
            obj = obj12;
            int i48 = i17;
            Object obj18 = objMo196946q2;
            obj2 = objMo196952w22;
            i14 = i48;
            objMo196952w = objMo196952w18;
            objMo196952w2 = objMo196952w20;
            objMo196952w3 = objMo196952w24;
            obj3 = objMo196952w25;
            obj4 = obj17;
            str = strMo196948s4;
            objMo196946q = obj18;
            str2 = str5;
            objMo196952w4 = objMo196952w19;
            objMo196952w5 = objMo196952w21;
            objMo196952w6 = objMo196952w16;
            objMo196952w7 = objMo196952w17;
            objMo196952w8 = objMo196952w15;
            objMo196952w9 = objMo196952w23;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new MessageData(i14, str2, str, (ArrayList) objMo196952w7, (ArrayList) obj4, (ArrayList) objMo196952w9, (String) objMo196952w6, (String) objMo196952w3, (MessageEmail) objMo196952w8, (ArrayList) objMo196952w5, (MessageVoice) objMo196952w2, (String) objMo196952w4, (String) obj3, (Map) objMo196952w, (ArrayList) obj2, (String) obj, (MessageFlags) objMo196946q, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull MessageData value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        MessageData.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
