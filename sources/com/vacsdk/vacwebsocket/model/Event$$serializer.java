package com.vacsdk.vacwebsocket.model;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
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
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/Event.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/Event;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/Event;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/Event;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class Event$$serializer implements InterfaceC66254n0<Event> {

    @NotNull
    public static final Event$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        Event$$serializer event$$serializer = new Event$$serializer();
        INSTANCE = event$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.Event", event$$serializer, 4);
        c66231i2.m207728p(ProductTemplateFailureEventKeys.EVENT_TYPE, false);
        c66231i2.m207728p("messageReceived", true);
        c66231i2.m207728p("conversationRead", true);
        c66231i2.m207728p("messageTracking", true);
        descriptor = c66231i2;
    }

    private Event$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        return new InterfaceC56343d[]{C66302x2.f265857a, C58471a.m182808u(MessageReceived$$serializer.INSTANCE), C58471a.m182808u(ConversationRead$$serializer.INSTANCE), C58471a.m182808u(MessageTracking$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public Event deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        String str;
        Object objMo196952w;
        Object objMo196952w2;
        Object objMo196952w3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        String strMo196948s = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 1, MessageReceived$$serializer.INSTANCE, null);
            objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, ConversationRead$$serializer.INSTANCE, null);
            objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, MessageTracking$$serializer.INSTANCE, null);
            str = strMo196948s2;
            i14 = 15;
        } else {
            boolean z14 = true;
            int i15 = 0;
            Object objMo196952w4 = null;
            Object objMo196952w5 = null;
            Object objMo196952w6 = null;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                    i15 |= 1;
                } else if (iMo196988E == 1) {
                    objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 1, MessageReceived$$serializer.INSTANCE, objMo196952w4);
                    i15 |= 2;
                } else if (iMo196988E == 2) {
                    objMo196952w5 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, ConversationRead$$serializer.INSTANCE, objMo196952w5);
                    i15 |= 4;
                } else {
                    if (iMo196988E != 3) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    objMo196952w6 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, MessageTracking$$serializer.INSTANCE, objMo196952w6);
                    i15 |= 8;
                }
            }
            i14 = i15;
            str = strMo196948s;
            objMo196952w = objMo196952w4;
            objMo196952w2 = objMo196952w5;
            objMo196952w3 = objMo196952w6;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new Event(i14, str, (MessageReceived) objMo196952w, (ConversationRead) objMo196952w2, (MessageTracking) objMo196952w3, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull Event value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        Event.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
