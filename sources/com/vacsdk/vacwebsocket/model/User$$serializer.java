package com.vacsdk.vacwebsocket.model;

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
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/User.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/User;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/User;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/User;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class User$$serializer implements InterfaceC66254n0<User> {

    @NotNull
    public static final User$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        User$$serializer user$$serializer = new User$$serializer();
        INSTANCE = user$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.User", user$$serializer, 11);
        c66231i2.m207728p("emailAddress", true);
        c66231i2.m207728p("phoneNumber", true);
        c66231i2.m207728p("userName", true);
        c66231i2.m207728p("firstName", true);
        c66231i2.m207728p("lastName", true);
        c66231i2.m207728p("preferredName", true);
        c66231i2.m207728p("avatarUrl", true);
        c66231i2.m207728p("role", true);
        c66231i2.m207728p("userIds", true);
        c66231i2.m207728p(C20314k.a.f69536h, true);
        c66231i2.m207728p("supportedChannels", true);
        descriptor = c66231i2;
    }

    private User$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = User.$childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C58471a.m182808u(interfaceC56343dArr[8]), C58471a.m182808u(interfaceC56343dArr[9]), C58471a.m182808u(interfaceC56343dArr[10])};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public User deserialize(@NotNull InterfaceC63335e decoder) {
        Object objMo196952w;
        Object objMo196952w2;
        Object objMo196952w3;
        int i14;
        Object objMo196952w4;
        Object objMo196952w5;
        Object objMo196952w6;
        Object objMo196952w7;
        Object objMo196952w8;
        Object objMo196952w9;
        Object objMo196952w10;
        Object objMo196952w11;
        InterfaceC56343d[] interfaceC56343dArr;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        InterfaceC56343d[] interfaceC56343dArr2 = User.$childSerializers;
        int i15 = 10;
        Object objMo196952w12 = null;
        if (interfaceC63333cMo196933c.mo196938i()) {
            C66302x2 c66302x2 = C66302x2.f265857a;
            objMo196952w11 = interfaceC63333cMo196933c.mo196952w(descriptor2, 0, c66302x2, null);
            objMo196952w10 = interfaceC63333cMo196933c.mo196952w(descriptor2, 1, c66302x2, null);
            objMo196952w9 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, c66302x2, null);
            objMo196952w8 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, c66302x2, null);
            objMo196952w7 = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, c66302x2, null);
            objMo196952w6 = interfaceC63333cMo196933c.mo196952w(descriptor2, 5, c66302x2, null);
            objMo196952w5 = interfaceC63333cMo196933c.mo196952w(descriptor2, 6, c66302x2, null);
            objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, c66302x2, null);
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 8, interfaceC56343dArr2[8], null);
            Object objMo196952w13 = interfaceC63333cMo196933c.mo196952w(descriptor2, 9, interfaceC56343dArr2[9], null);
            objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 10, interfaceC56343dArr2[10], null);
            objMo196952w2 = objMo196952w13;
            i14 = 2047;
        } else {
            int i16 = 9;
            int i17 = 8;
            boolean z14 = true;
            int i18 = 0;
            objMo196952w = null;
            Object objMo196952w14 = null;
            Object objMo196952w15 = null;
            Object objMo196952w16 = null;
            Object objMo196952w17 = null;
            Object objMo196952w18 = null;
            Object objMo196952w19 = null;
            objMo196952w2 = null;
            Object objMo196952w20 = null;
            Object objMo196952w21 = null;
            while (z14) {
                int i19 = i15;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                switch (iMo196988E) {
                    case -1:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        z14 = false;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 0:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w12 = interfaceC63333cMo196933c.mo196952w(descriptor2, 0, C66302x2.f265857a, objMo196952w12);
                        i18 |= 1;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 1:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w21 = interfaceC63333cMo196933c.mo196952w(descriptor2, 1, C66302x2.f265857a, objMo196952w21);
                        i18 |= 2;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 2:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w20 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, C66302x2.f265857a, objMo196952w20);
                        i18 |= 4;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 3:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w18 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, C66302x2.f265857a, objMo196952w18);
                        i18 |= 8;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 4:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w16 = interfaceC63333cMo196933c.mo196952w(descriptor2, 4, C66302x2.f265857a, objMo196952w16);
                        i18 |= 16;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 5:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w17 = interfaceC63333cMo196933c.mo196952w(descriptor2, 5, C66302x2.f265857a, objMo196952w17);
                        i18 |= 32;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 6:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w15 = interfaceC63333cMo196933c.mo196952w(descriptor2, 6, C66302x2.f265857a, objMo196952w15);
                        i18 |= 64;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 7:
                        interfaceC56343dArr = interfaceC56343dArr2;
                        objMo196952w14 = interfaceC63333cMo196933c.mo196952w(descriptor2, 7, C66302x2.f265857a, objMo196952w14);
                        i18 |= 128;
                        interfaceC56343dArr2 = interfaceC56343dArr;
                        i15 = 10;
                        i17 = 8;
                        i16 = 9;
                    case 8:
                        InterfaceC56343d[] interfaceC56343dArr3 = interfaceC56343dArr2;
                        objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, i17, interfaceC56343dArr3[i17], objMo196952w);
                        i18 |= 256;
                        interfaceC56343dArr2 = interfaceC56343dArr3;
                        i15 = 10;
                        i16 = 9;
                    case 9:
                        InterfaceC56343d[] interfaceC56343dArr4 = interfaceC56343dArr2;
                        objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, i16, interfaceC56343dArr4[i16], objMo196952w2);
                        i18 |= 512;
                        interfaceC56343dArr2 = interfaceC56343dArr4;
                        i15 = 10;
                    case 10:
                        objMo196952w19 = interfaceC63333cMo196933c.mo196952w(descriptor2, i19, interfaceC56343dArr2[i19], objMo196952w19);
                        i18 |= 1024;
                        i15 = i19;
                        interfaceC56343dArr2 = interfaceC56343dArr2;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            objMo196952w3 = objMo196952w19;
            i14 = i18;
            objMo196952w4 = objMo196952w14;
            objMo196952w5 = objMo196952w15;
            objMo196952w6 = objMo196952w17;
            objMo196952w7 = objMo196952w16;
            objMo196952w8 = objMo196952w18;
            objMo196952w9 = objMo196952w20;
            objMo196952w10 = objMo196952w21;
            objMo196952w11 = objMo196952w12;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new User(i14, (String) objMo196952w11, (String) objMo196952w10, (String) objMo196952w9, (String) objMo196952w8, (String) objMo196952w7, (String) objMo196952w6, (String) objMo196952w5, (String) objMo196952w4, (Map) objMo196952w, (Map) objMo196952w2, (ArrayList) objMo196952w3, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull User value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        User.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
