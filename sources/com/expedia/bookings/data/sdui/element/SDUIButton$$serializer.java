package com.expedia.bookings.data.sdui.element;

import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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

/* compiled from: SDUIButton.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"com/expedia/bookings/data/sdui/element/SDUIButton.$serializer", "Lrw3/n0;", "Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "<init>", "()V", "Lqw3/f;", "encoder", "value", "", "serialize", "(Lqw3/f;Lcom/expedia/bookings/data/sdui/element/SDUIButton;)V", "Lqw3/e;", "decoder", "deserialize", "(Lqw3/e;)Lcom/expedia/bookings/data/sdui/element/SDUIButton;", "", "Lnw3/d;", "childSerializers", "()[Lnw3/d;", "Lpw3/f;", "descriptor", "Lpw3/f;", "getDescriptor", "()Lpw3/f;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@Deprecated
/* loaded from: classes4.dex */
public /* synthetic */ class SDUIButton$$serializer implements InterfaceC66254n0<SDUIButton> {

    @NotNull
    public static final SDUIButton$$serializer INSTANCE;

    @NotNull
    private static final InterfaceC61517f descriptor;

    static {
        SDUIButton$$serializer sDUIButton$$serializer = new SDUIButton$$serializer();
        INSTANCE = sDUIButton$$serializer;
        C66231i2 c66231i2 = new C66231i2("com.expedia.bookings.data.sdui.element.SDUIButton", sDUIButton$$serializer, 6);
        c66231i2.m207728p("type", false);
        c66231i2.m207728p("action", false);
        c66231i2.m207728p("primaryText", false);
        c66231i2.m207728p("contentDescription", false);
        c66231i2.m207728p("disabled", false);
        c66231i2.m207728p(C20314k.a.f69536h, true);
        descriptor = c66231i2;
    }

    private SDUIButton$$serializer() {
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public final InterfaceC56343d<?>[] childSerializers() {
        InterfaceC56343d<?>[] interfaceC56343dArr = SDUIButton.$childSerializers;
        InterfaceC56343d<?> interfaceC56343d = interfaceC56343dArr[0];
        InterfaceC56343d<?> interfaceC56343dM182808u = C58471a.m182808u(interfaceC56343dArr[1]);
        C66302x2 c66302x2 = C66302x2.f265857a;
        return new InterfaceC56343d[]{interfaceC56343d, interfaceC56343dM182808u, C58471a.m182808u(c66302x2), C58471a.m182808u(c66302x2), C66228i.f265743a, C58471a.m182808u(SDUIButtonAttributes$$serializer.INSTANCE)};
    }

    @Override // nw3.InterfaceC56341c
    @NotNull
    public final SDUIButton deserialize(@NotNull InterfaceC63335e decoder) {
        boolean z14;
        int i14;
        SDUIButtonType sDUIButtonType;
        SDUIAction sDUIAction;
        String str;
        String str2;
        SDUIButtonAttributes sDUIButtonAttributes;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63333c interfaceC63333cMo196933c = decoder.mo196933c(interfaceC61517f);
        InterfaceC56343d[] interfaceC56343dArr = SDUIButton.$childSerializers;
        int i15 = 5;
        int i16 = 0;
        if (interfaceC63333cMo196933c.mo196938i()) {
            SDUIButtonType sDUIButtonType2 = (SDUIButtonType) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, 0, interfaceC56343dArr[0], null);
            SDUIAction sDUIAction2 = (SDUIAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], null);
            C66302x2 c66302x2 = C66302x2.f265857a;
            String str3 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, c66302x2, null);
            String str4 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, c66302x2, null);
            boolean zMo196951v = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 4);
            sDUIAction = sDUIAction2;
            sDUIButtonType = sDUIButtonType2;
            sDUIButtonAttributes = (SDUIButtonAttributes) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 5, SDUIButtonAttributes$$serializer.INSTANCE, null);
            str2 = str4;
            z14 = zMo196951v;
            str = str3;
            i14 = 63;
        } else {
            int i17 = 1;
            boolean zMo196951v2 = false;
            SDUIButtonType sDUIButtonType3 = null;
            SDUIAction sDUIAction3 = null;
            String str5 = null;
            String str6 = null;
            SDUIButtonAttributes sDUIButtonAttributes2 = null;
            int i18 = 0;
            while (i17 != 0) {
                int i19 = i16;
                int iMo196988E = interfaceC63333cMo196933c.mo196988E(interfaceC61517f);
                switch (iMo196988E) {
                    case -1:
                        i16 = i19;
                        i17 = i16;
                        i15 = 5;
                    case 0:
                        sDUIButtonType3 = (SDUIButtonType) interfaceC63333cMo196933c.mo196946q(interfaceC61517f, i19, interfaceC56343dArr[i19], sDUIButtonType3);
                        i18 |= 1;
                        i16 = i19;
                        i15 = 5;
                    case 1:
                        sDUIAction3 = (SDUIAction) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 1, interfaceC56343dArr[1], sDUIAction3);
                        i18 |= 2;
                        i16 = i19;
                    case 2:
                        str5 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 2, C66302x2.f265857a, str5);
                        i18 |= 4;
                        i16 = i19;
                    case 3:
                        str6 = (String) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, 3, C66302x2.f265857a, str6);
                        i18 |= 8;
                        i16 = i19;
                    case 4:
                        zMo196951v2 = interfaceC63333cMo196933c.mo196951v(interfaceC61517f, 4);
                        i18 |= 16;
                        i16 = i19;
                    case 5:
                        sDUIButtonAttributes2 = (SDUIButtonAttributes) interfaceC63333cMo196933c.mo196952w(interfaceC61517f, i15, SDUIButtonAttributes$$serializer.INSTANCE, sDUIButtonAttributes2);
                        i18 |= 32;
                        i16 = i19;
                    default:
                        throw new UnknownFieldException(iMo196988E);
                }
            }
            z14 = zMo196951v2;
            i14 = i18;
            sDUIButtonType = sDUIButtonType3;
            sDUIAction = sDUIAction3;
            str = str5;
            str2 = str6;
            sDUIButtonAttributes = sDUIButtonAttributes2;
        }
        interfaceC63333cMo196933c.mo196932b(interfaceC61517f);
        return new SDUIButton(i14, sDUIButtonType, sDUIAction, str, str2, z14, sDUIButtonAttributes, (C66281s2) null);
    }

    @Override // nw3.InterfaceC56343d, nw3.InterfaceC56356q, nw3.InterfaceC56341c
    @NotNull
    public final InterfaceC61517f getDescriptor() {
        return descriptor;
    }

    @Override // nw3.InterfaceC56356q
    public final void serialize(@NotNull InterfaceC63336f encoder, @NotNull SDUIButton value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC61517f interfaceC61517f = descriptor;
        InterfaceC63334d interfaceC63334dMo196965c = encoder.mo196965c(interfaceC61517f);
        SDUIButton.write$Self$ExpediaBookings_release(value, interfaceC63334dMo196965c, interfaceC61517f);
        interfaceC63334dMo196965c.mo196964b(interfaceC61517f);
    }

    @Override // rw3.InterfaceC66254n0
    @NotNull
    public InterfaceC56343d<?>[] typeParametersSerializers() {
        return InterfaceC66254n0.a.m207785a(this);
    }
}
