package com.vacsdk.vacwebsocket.model;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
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
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/TypingIndicator.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/TypingIndicator;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class TypingIndicator$$serializer implements InterfaceC66254n0<TypingIndicator> {

    @NotNull
    public static final TypingIndicator$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        TypingIndicator$$serializer typingIndicator$$serializer = new TypingIndicator$$serializer();
        INSTANCE = typingIndicator$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.TypingIndicator", typingIndicator$$serializer, 7);
        c66231i2.m207728p(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, false);
        c66231i2.m207728p("eventId", false);
        c66231i2.m207728p("author", false);
        c66231i2.m207728p("authorChannel", false);
        c66231i2.m207728p("sentDateTime", false);
        c66231i2.m207728p("start", false);
        c66231i2.m207728p("partnerId", false);
        descriptor = c66231i2;
    }

    private TypingIndicator$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{c66302x2, c66302x2, c66302x2, c66302x2, c66302x2, C66228i.f265743a, c66302x2};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public TypingIndicator deserialize(@NotNull InterfaceC63335e decoder) {
        String strMo196948s;
        String strMo196948s2;
        boolean z14;
        String str;
        String str2;
        String str3;
        String str4;
        int i14;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        if (interfaceC63333cMo196933c.mo196938i()) {
            strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            String strMo196948s3 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
            String strMo196948s4 = interfaceC63333cMo196933c.mo196948s(descriptor2, 2);
            String strMo196948s5 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
            String strMo196948s6 = interfaceC63333cMo196933c.mo196948s(descriptor2, 4);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(descriptor2, 5);
            strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 6);
            z14 = zMo196951v;
            str = strMo196948s5;
            str2 = strMo196948s6;
            str3 = strMo196948s4;
            str4 = strMo196948s3;
            i14 = 127;
        } else {
            strMo196948s = null;
            String strMo196948s7 = null;
            String strMo196948s8 = null;
            String strMo196948s9 = null;
            String strMo196948s10 = null;
            String strMo196948s11 = null;
            boolean z15 = true;
            boolean zMo196951v2 = false;
            int i15 = 0;
            while (z15) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                switch (iMo196988E) {
                    case -1:
                        z15 = false;
                        continue;
                    case 0:
                        strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                        i15 |= 1;
                        continue;
                    case 1:
                        strMo196948s11 = interfaceC63333cMo196933c.mo196948s(descriptor2, 1);
                        i15 |= 2;
                        break;
                    case 2:
                        strMo196948s10 = interfaceC63333cMo196933c.mo196948s(descriptor2, 2);
                        i15 |= 4;
                        break;
                    case 3:
                        strMo196948s8 = interfaceC63333cMo196933c.mo196948s(descriptor2, 3);
                        i15 |= 8;
                        break;
                    case 4:
                        strMo196948s9 = interfaceC63333cMo196933c.mo196948s(descriptor2, 4);
                        i15 |= 16;
                        break;
                    case 5:
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(descriptor2, 5);
                        i15 |= 32;
                        break;
                    case 6:
                        strMo196948s7 = interfaceC63333cMo196933c.mo196948s(descriptor2, 6);
                        i15 |= 64;
                        break;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            strMo196948s2 = strMo196948s7;
            z14 = zMo196951v2;
            str = strMo196948s8;
            str2 = strMo196948s9;
            str3 = strMo196948s10;
            str4 = strMo196948s11;
            i14 = i15;
        }
        String str5 = strMo196948s;
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new TypingIndicator(i14, str5, str4, str3, str, str2, z14, strMo196948s2, null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull TypingIndicator value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        TypingIndicator.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
