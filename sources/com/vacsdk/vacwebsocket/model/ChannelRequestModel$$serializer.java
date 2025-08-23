package com.vacsdk.vacwebsocket.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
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
import rw3.C66228i;
import rw3.C66231i2;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.InterfaceC66254n0;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"com/vacsdk/vacwebsocket/model/ChannelRequestModel.$serializer", "Lrw3/n0;", "Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "<init>", "()V", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;)V", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "descriptor", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes11.dex */
public final class ChannelRequestModel$$serializer implements InterfaceC66254n0<ChannelRequestModel> {

    @NotNull
    public static final ChannelRequestModel$$serializer INSTANCE;
    private static final /* synthetic */ C66231i2 descriptor;

    static {
        ChannelRequestModel$$serializer channelRequestModel$$serializer = new ChannelRequestModel$$serializer();
        INSTANCE = channelRequestModel$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.vacsdk.vacwebsocket.model.ChannelRequestModel", channelRequestModel$$serializer, 4);
        c66231i2.m207728p("channelId", false);
        c66231i2.m207728p(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, false);
        c66231i2.m207728p("channelFilters", true);
        c66231i2.m207728p("sendMessageReceipt", true);
        descriptor = c66231i2;
    }

    private ChannelRequestModel$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d[] interfaceC56343dArr = ChannelRequestModel.$childSerializers;
        C66228i c66228i = C66228i.f265743a;
        return new InterfaceC56343d[]{C66302x2.f265857a, c66228i, C58471a.m182808u(interfaceC56343dArr[2]), C58471a.m182808u(c66228i)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public ChannelRequestModel deserialize(@NotNull InterfaceC63335e decoder) {
        int i14;
        boolean zMo196951v;
        String str;
        Object objMo196952w;
        Object objMo196952w2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(descriptor2);
        InterfaceC56343d[] interfaceC56343dArr = ChannelRequestModel.$childSerializers;
        if (interfaceC63333cMo196933c.mo196938i()) {
            String strMo196948s = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
            zMo196951v = interfaceC63333cMo196933c.mo196951v(descriptor2, 1);
            objMo196952w = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, interfaceC56343dArr[2], null);
            objMo196952w2 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, C66228i.f265743a, null);
            str = strMo196948s;
            i14 = 15;
        } else {
            boolean z14 = true;
            i14 = 0;
            String strMo196948s2 = null;
            Object objMo196952w3 = null;
            Object objMo196952w4 = null;
            boolean zMo196951v2 = false;
            while (z14) {
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(descriptor2);
                if (iMo196988E == -1) {
                    z14 = false;
                } else if (iMo196988E == 0) {
                    strMo196948s2 = interfaceC63333cMo196933c.mo196948s(descriptor2, 0);
                    i14 |= 1;
                } else if (iMo196988E == 1) {
                    zMo196951v2 = interfaceC63333cMo196933c.mo196951v(descriptor2, 1);
                    i14 |= 2;
                } else if (iMo196988E == 2) {
                    objMo196952w3 = interfaceC63333cMo196933c.mo196952w(descriptor2, 2, interfaceC56343dArr[2], objMo196952w3);
                    i14 |= 4;
                } else {
                    if (iMo196988E != 3) {
                        throw new UnknownFieldException(iMo196988E);
                    }
                    objMo196952w4 = interfaceC63333cMo196933c.mo196952w(descriptor2, 3, C66228i.f265743a, objMo196952w4);
                    i14 |= 8;
                }
            }
            zMo196951v = zMo196951v2;
            str = strMo196948s2;
            objMo196952w = objMo196952w3;
            objMo196952w2 = objMo196952w4;
        }
        interfaceC63333cMo196933c.mo196932b(descriptor2);
        return new ChannelRequestModel(i14, str, zMo196951v, (ArrayList) objMo196952w, (Boolean) objMo196952w2, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public void serialize(@NotNull InterfaceC63336f encoder, @NotNull ChannelRequestModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f descriptor2 = getDescriptor();
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(descriptor2);
        ChannelRequestModel.write$Self(value, interfaceC63334dMo196965c, descriptor2);
        interfaceC63334dMo196965c.mo196964b(descriptor2);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
